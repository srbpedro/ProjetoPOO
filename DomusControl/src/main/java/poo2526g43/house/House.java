package poo2526g43.house;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.*;
import java.util.stream.Collectors;

import static java.lang.String.format;

public class House
{
    private static final String DEVICE_INEXISTENT_FORMAT =
            "Device %s not found in house %s.";
    private static final String DEVICE_PREEXISTENT_FORMAT =
            "Device %s already exists in house %s.";
    private static final String LOCATION_INEXISTENT_FORMAT =
            "Location '%s' does not exist in house %s.";
    private static final String LOCATION_PREEXISTENT_FORMAT =
            "Location '%s' already exists in house %s.";

    public static boolean validIdFormat(@NonNull String id)
    {
        return !id.isBlank();
    }

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull @Getter
    private final String id;

    @NonNull @Getter @Setter
    private String address = "";

    /// House location -> set of deviceIds assigned to it.
    @NonNull
    private Map<String, Set<@NonNull UUID>> locationDevices = new HashMap<>();

    /// DeviceId -> House location it's assigned to.
    @NonNull
    private Map<UUID, String> deviceLocation = new HashMap<>();

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public House(@NonNull String id)
    {
        this.id = id;
    }

    public House(@NonNull String id, @NonNull String address)
    {
        this.id = id;
        this.address = address;
    }

    public House(@NonNull House other)
    {
        this.id = other.id;
        this.address = other.address;

        // deep copy because value is a set
        this.locationDevices = other.locationDevices
                .entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey, e -> new HashSet<>(e.getValue())
                ));
        this.deviceLocation = new HashMap<>(other.deviceLocation);
    }

    //_______________________________________________________________________________________________
    // EXCEPTION HELPERS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private void throwIfDeviceMissing(@NonNull UUID deviceId)
            throws InexistentResourceException
    {
        if (!hasDevice(deviceId))
        {
            throw new InexistentResourceException(format(DEVICE_INEXISTENT_FORMAT, deviceId, id));
        }
    }

    private void throwIfDeviceExists(@NonNull UUID deviceId)
            throws PreexistentResourceException
    {
        if (hasDevice(deviceId))
        {
            throw new PreexistentResourceException(
                    format(DEVICE_PREEXISTENT_FORMAT, deviceId, id)
            );
        }
    }

    private void throwIfLocationMissing(@NonNull String location)
            throws InexistentResourceException
    {
        if (!hasLocation(location))
        {
            throw new InexistentResourceException(
                    format(LOCATION_INEXISTENT_FORMAT, location, id)
            );
        }
    }

    private void throwIfLocationExists(@NonNull String location)
            throws PreexistentResourceException
    {
        if (hasLocation(location))
        {
            throw new PreexistentResourceException(
                    format(LOCATION_PREEXISTENT_FORMAT, location, id)
            );
        }
    }

    //_______________________________________________________________________________________________
    // PROPERTY ACCESS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Set<UUID> getAllDevices()
    {
        var devices = new HashSet<>(deviceLocation.keySet());
        return devices;
    }

    //_______________________________________________________________________________________________
    // BUSINESS LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    /// Inserts a new deviceId into the specified house location.
    /// Fails if given an already existing deviceId or a nonexisting location.
    public void addDevice(@NonNull UUID deviceId, @NonNull String location)
            throws InexistentResourceException, PreexistentResourceException
    {
        throwIfDeviceExists(deviceId);
        throwIfLocationMissing(location);

        locationDevices.get(location).add(deviceId);
        deviceLocation.put(deviceId, location);
    }

    /// Removes an existing deviceId from the house.
    /// Fails if given a nonexisting deviceId.
    public void removeDevice(@NonNull UUID deviceId)
            throws InexistentResourceException
    {
        throwIfDeviceMissing(deviceId);

        String location = deviceLocation.get(deviceId);
        locationDevices.get(location).remove(deviceId);
        deviceLocation.remove(deviceId);
    }

    /// Tests if such deviceId exists in the house.
    public boolean hasDevice(@NonNull UUID deviceId)
    {
        return deviceLocation.containsKey(deviceId);
    }

    /// Returns the location of an existing deviceId.
    /// Fails if given a nonexisting deviceId.
    public @NonNull String locationOfDevice(@NonNull UUID deviceId)
            throws InexistentResourceException
    {
        throwIfDeviceMissing(deviceId);
        return deviceLocation.get(deviceId);
    }

    /// Tests if such location exists in the house.
    public boolean hasLocation(@NonNull String location)
    {
        return locationDevices.containsKey(location);
    }

    /// Inserts a new location into the house.
    /// Fails if given an already existing location.
    public void insertLocation(@NonNull String location)
            throws PreexistentResourceException
    {
        throwIfLocationExists(location);
        locationDevices.put(location, new HashSet<>());
    }

    public List<String> getLocations()
    {
        return locationDevices.keySet().stream().toList();
    }

    /// Removes from the house an existing location along with all devices assigned to it.
    /// Fails if given a nonexisting location.
    public void removeLocation(@NonNull String location)
            throws InexistentResourceException
    {
        throwIfLocationMissing(location);

        locationDevices.remove(location)
                .forEach(deviceLocation::remove);
    }

    /// Returns a set with all devices assigned to an existing location.
    /// Fails if given a nonexisting location.
    public Set<UUID> getLocationDevices(@NonNull String location)
            throws InexistentResourceException
    {
        return new HashSet<>(locationDevices.get(location));
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass())
        {
            return false;
        }
        House house = (House) o;
        return id.equals(house.id);
    }

    @Override
    public String toString()
    {
        return format("%s{id=%s, address=%s}", getClass().getSimpleName(), id, address);
    }
}