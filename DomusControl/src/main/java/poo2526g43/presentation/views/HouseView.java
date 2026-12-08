package poo2526g43.presentation.views;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.menus.Menu;
import poo2526g43.presentation.menus.MenuItem;
import poo2526g43.presentation.menus.Picker;
import poo2526g43.presentation.menus.PickerItem;

import java.util.List;
import java.util.function.Supplier;

import static java.lang.IO.*;
import static java.lang.String.format;

public class HouseView
{
    @NonNull
    private final AppController ctrl;

    @NonNull
    private final String houseId;

    public HouseView(@NonNull AppController ctrl, @NonNull String houseId)
    {
        this.ctrl = ctrl;
        this.houseId = houseId;
    }

    public void start()
    {
        Supplier<List<MenuItem>> locationSupplier = () ->
            {
                try
                {
                    return ctrl
                        .getHouseLocations(houseId)
                        .stream()
                        .map(loc -> new MenuItem(
                            format("\uD83D\uDEAA %s", loc),
                            () -> new LocationView(ctrl, houseId, loc).start()
                        ))
                        .toList()
                    ;
                }
                catch (Exception _) {
                    return List.of();
                }
            }
        ;

        Menu menu = new Menu(locationSupplier);
        menu.addItem(new MenuItem(
            "Create location",
            () -> promptCreateLocation(),
            () -> ctrl.houseAdminIsLoggedIn(houseId)
        ));
        menu.addItem(new MenuItem(
            "Enlist guest",
            () -> promptEnlistGuest(),
            () -> ctrl.houseAdminIsLoggedIn(houseId)
        ));
        menu.addItem(new MenuItem(
            "Delist guest",
            () -> pickDelistGuest(),
            () -> ctrl.houseAdminIsLoggedIn(houseId)
                && ctrl.houseHasGuests(houseId)
        ));
        menu.addItem(new MenuItem(
            "Remove house",
            () ->
                {
                    if (pickConfirmation()) try
                    {
                        ctrl.removeHouse(houseId);
                        menu.setRunning(false);
                    }
                    catch (Exception _)
                    {
                        println("[app] Failed: ");
                    }
                },
            () -> ctrl.houseAdminIsLoggedIn(houseId)
        ));
        menu.start();
    }

    private void promptCreateLocation()
    {
        println(format("[app] Creating new location inside \"%s\"...", houseId));

        String location = "";
        try
        {
            location = readln(">> Name >> ").strip();
            if (location == null || location.isBlank()) throw new Exception();
        }
        catch (Exception _)
        {
            println("Invalid input!");
            return;
        }

        // attempt insertion...
        try
        {
            ctrl.createLocation(houseId, location);
            println(format("[app] Successfully created location \"%s\".", location));
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
        }
    }

    private void promptEnlistGuest()
    {
        println("[app] Enlist who?");

        String accountId = "";
        try
        {
            accountId = readln(">> Id >> ").strip();
            if (accountId == null || accountId.isBlank()) throw new Exception();
        }
        catch (Exception _)
        {
            println("Invalid input!");
            return;
        }

        // attempt insertion...
        try
        {
            ctrl.enlistGuest(houseId, accountId);
            println(format("[app] Welcome, \"%s\"!", accountId));
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
        }
    }

    ///
    /// Auxliary page serving as entry point of the device installation feature.
    /// A menu is shown with the house's locations so that one can be chosen.
    ///
    private void pickDelistGuest()
    {

        final List<String> guestIds;
        try
        {
            guestIds = ctrl.getGuestIds(houseId);
            if (guestIds.isEmpty()) throw new Exception("No guests here!");
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
            return;
        }

        Menu guestIdsMenu = new Menu();
        guestIdsMenu.setHeaderSupplier(() -> "Delist who?");
        for (String guestId : guestIds)
        {
            guestIdsMenu.addItem(new MenuItem(guestId, () ->
                {
                    try
                    {
                        ctrl.delistGuest(houseId, guestId);
                        println(format("[app] Begone, %s!", guestId));
                    }
                    catch (Exception e)
                    {
                        println("[app] Failed: " + e.getMessage());
                    }
                    finally
                    {
                        // stop displaying right on first selection
                        guestIdsMenu.setRunning(false);
                    }
                }
            ));
        }
        guestIdsMenu.start();
    }

    private boolean pickConfirmation()
    {
        var picker = new Picker<Boolean>(() -> List.of(
                new PickerItem<>("Yes, delete", () -> true)
            )
        );
        picker.setHeaderSupplier(() ->
            "Are you sure about this? \n" +
            "Any device installed here will be deleted as well."
        );
        return picker.start() == Boolean.valueOf(true);
    }
}
