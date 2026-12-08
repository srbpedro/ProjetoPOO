package poo2526g43.presentation.controllers;

import lombok.Getter;
import poo2526g43.accounts.*;
import poo2526g43.accounts.exceptions.*;

import lombok.NonNull;
import poo2526g43.devices.*;
import poo2526g43.house.House;
import poo2526g43.house.HouseManager;
import poo2526g43.policy.PolicyManager;
import poo2526g43.presentation.controllers.exceptions.LoggedOutException;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.*;
import java.util.function.Function;

import static java.lang.IO.println;

public class AppController
{
    /// Keeps track of who (if anyone) is logged into the system.
    @Getter
    private static String accountLoggedIn = null;

    /// Collects state of the system's accounts.
    @NonNull
    private AccountManager accountManager = new AccountManager();

    /// Collects state of the system's houses.
    @NonNull
    private HouseManager houseManager = new HouseManager();

    /// Collects state of the system's house policies.
    @NonNull
    private PolicyManager policyManager = new PolicyManager();

    /// Collects state of the system's devices.
    @NonNull
    private DeviceManager deviceManager = new DeviceManager();

    public AppController()
    {
    }

    public void createAccount(@NonNull String accountId, @NonNull String pwd)
            throws PreexistentResourceException,
                   BadPwdFormatAccountException,
                   BadIdFormatAccountException
    {
        accountManager.add(accountId, pwd);
    }

    public boolean logIntoAccount(@NonNull String accountId, @NonNull String pwd)
            throws InexistentResourceException
    {
        boolean success = accountManager.validatePassword(accountId, pwd);
        accountLoggedIn = success ? accountId : null;
        return success;
    }

    public void logOutOfAccount()
    {
        accountLoggedIn = null;
    }

    public boolean isLoggedIn()
    {
        return accountLoggedIn != null;
    }

    public List<String> listAccounts()
    {
        return accountManager.getAll().stream()
            .map(Account::toString)
            .toList()
        ;
    }

    public List<House> listAccessibleHouses()
            throws LoggedOutException
    {
        // edge case
        if (accountLoggedIn == null) throw new LoggedOutException();

        Function<String, Optional<House>> houseGetter = (x) ->
            {
                try
                {
                    return Optional.of(houseManager.get(x));
                }
                catch (InexistentResourceException _)
                {
                    return Optional.empty();
                }
            }
        ;

        return policyManager
            .getAllResources(x -> x.isAccessedBy(accountLoggedIn))
            .stream()
            .flatMap(houseId -> houseGetter.apply(houseId).stream())
            .toList()
        ;
    }

    public void createHouse(@NonNull String houseId, @NonNull String address)
            throws PreexistentResourceException,
                   IllegalArgumentException
    {
        // create new house in housemanager.
        var house = new House(houseId, address);
        houseManager.add(house);

        // add policy to policymanager
        policyManager.add(house.getId(), accountLoggedIn);
    }

    public void removeHouse(@NonNull String houseId)
            throws InexistentResourceException
    {
        // first, remove the devices inside the house
        houseManager.get(houseId).getAllDevices().stream().forEach(x ->
            {
                try
                {
                    deviceManager.remove(x);
                }
                catch (Exception _)
                {
                }
            }
        );
        // then remove the access
        policyManager.remove(houseId);

        // then remove the house itself
        houseManager.remove(houseId);
    }

    public final List<String> getHouseLocations(@NonNull String houseId)
            throws InexistentResourceException
    {
        return houseManager.get(houseId).getLocations();
    }

    public void createLocation(@NonNull String houseId, @NonNull String location)
            throws InexistentResourceException,
                   PreexistentResourceException
    {
        var house = houseManager.get(houseId);
        house.insertLocation(location);
    }

    public boolean houseAdminIsLoggedIn(@NonNull String houseId)
    {
        try
        {
            return policyManager.get(houseId).getAdminId().equals(accountLoggedIn);
        }
        catch (InexistentResourceException e)
        {
            return false;
        }
    }

    public void enlistGuest(@NonNull String houseId, @NonNull String accountId)
            throws InexistentResourceException,
                   PreexistentResourceException,
                   IllegalArgumentException
    {
        if (!accountManager.contains(accountId)) throw new InexistentResourceException(
            "Account not found."
        );
        policyManager.get(houseId).enlistGuest(accountId);
    }

    public void delistGuest(@NonNull String houseId, String accountId)
            throws InexistentResourceException
    {
        if (!accountManager.contains(accountId)) throw new InexistentResourceException(
            "Account not found."
        );
        policyManager.get(houseId).delistGuest(accountId);
    }

    public boolean houseHasGuests(@NonNull String houseId)
    {
        try
        {
            return policyManager.get(houseId).getGuestIds().size() > 0;
        }
        catch (Exception _)
        {
            return false;
        }
    }

    public List<String> getGuestIds(@NonNull String houseId)
            throws InexistentResourceException
    {
        return policyManager.get(houseId).getGuestIds().stream().toList();
    }

    public boolean houseHasLocations(@NonNull String houseId)
    {
        try
        {
            return houseManager.get(houseId).getLocations().size() > 0;
        }
        catch (Exception _)
        {
            return false;
        }
    }

    public void installDevice(@NonNull String houseId,
                              @NonNull String location,
                              @NonNull AbcDevice device)
            throws InexistentResourceException,
                   PreexistentResourceException
    {
        var dev = device.clone();
        var house = houseManager.get(houseId);
        house.addDevice(dev.getId(), location);
        deviceManager.add(dev);
    }

    public final List<AbcDevice> getDevicesInstalled(@NonNull String houseId,
                                                     @NonNull String location)
    {
        Function<UUID, Optional<AbcDevice>> deviceSupplier = (uuid) ->
            {
                try
                {
                    return Optional.of(deviceManager.get(uuid));
                }
                catch (InexistentResourceException _)
                {
                    return Optional.empty();
                }
            }
        ;

        try
        {
            return houseManager
                .get(houseId)
                .getLocationDevices(location)
                .stream()
                .sorted()
                .flatMap(uuid -> deviceSupplier.apply(uuid).stream())
                .toList()
            ;
        }
        catch (Exception _)
        {
            return List.of();
        }
    }

    public @NonNull AbcDevice getDevice(@NonNull UUID deviceId)
            throws InexistentResourceException
    {
        return deviceManager.get(deviceId);
    }

    public void updateDevice(@NonNull AbcDevice device)
            throws InexistentResourceException,
                   IllegalStateException
    {
        deviceManager.update(device);
    }

    public void deleteLocation(@NonNull String houseId, @NonNull String location)
            throws InexistentResourceException
    {
        houseManager.get(houseId).removeLocation(location);
    }

    public boolean locationHasDevices(@NonNull String houseId, @NonNull String location)
    {
        try
        {
            return houseManager.get(houseId).getLocationDevices(location).size() > 0;
        }
        catch (Exception _)
        {
            return false;
        }
    }
}
