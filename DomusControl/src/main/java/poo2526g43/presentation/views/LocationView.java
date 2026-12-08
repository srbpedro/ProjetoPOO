package poo2526g43.presentation.views;

import lombok.NonNull;
import poo2526g43.devices.AbcDevice;
import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.menus.*;

import java.util.List;
import java.util.function.Supplier;

import static java.lang.IO.*;

public class LocationView
{
    @NonNull
    private final AppController ctrl;

    @NonNull
    private final String houseId;

    @NonNull
    private final String location;

    public LocationView(@NonNull AppController ctrl, @NonNull String houseId, @NonNull String location)
    {
        this.ctrl = ctrl;
        this.houseId = houseId;
        this.location = location;
    }

    public void start()
    {
        Supplier<List<MenuItem>> deviceSupplier = () ->
            supplyDevices()
            .stream()
            .map(d ->
                new MenuItem(d.toLabelString(), () ->
                        new DeviceStrategyFactory(d.getType())
                            .getAdjuster()
                            .adjust(ctrl, d.getId()
                    )
                )
            )
            .toList()
        ;

        var menu = new Menu(deviceSupplier);
        menu.addItem(new MenuItem(
            "Install device",
            () -> installDevice(),
            () -> ctrl.houseAdminIsLoggedIn(houseId)
        ));
        menu.addItem(new MenuItem(
            "Uninstall device",
            () -> uninstallDevice(),
            () -> ctrl.houseAdminIsLoggedIn(houseId)
                    && ctrl.locationHasDevices(houseId, location)
        ));
        menu.addItem(new MenuItem(
            "Remove location",
            () ->
                {
                    if (pickConfirmation()) try
                    {
                        ctrl.deleteLocation(houseId, location);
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

    private @NonNull List<AbcDevice> supplyDevices()
    {
        return ctrl.getDevicesInstalled(houseId, location);
    }

    private void installDevice()
    {
        var installerMenu = new Menu(() ->
            DeviceStrategyFactory
            .listTypes()
            .stream()
            .map(x -> new MenuItem(x, () ->
                    new DeviceStrategyFactory(x)
                    .getInstaller()
                    .install(ctrl, houseId, location)
                )
            )
            .toList()
        );
        installerMenu.setRunOnce(true);
        installerMenu.start();
    }

    private boolean pickConfirmation()
    {
        var picker = new Picker<Boolean>(() -> List.of(
                new PickerItem<>("Yes I'm sure", () -> true)
            )
        );
        picker.setHeaderSupplier(() ->
            "Are you sure about this?"
        );
        return picker.start() == Boolean.valueOf(true);
    }

    private void uninstallDevice()
    {
        new Picker<Void>(() ->
            supplyDevices()
            .stream()
            .map(d -> new PickerItem<Void>(d.toLabelString(), () ->
                {
                    if (pickConfirmation()) try
                    {
                        ctrl.deleteLocation(houseId, location);
                    }
                    catch (Exception _)
                    {
                        println("[app] Failed: ");
                    }
                    return null;
                }
            ))
            .toList()
        ).start();
    }
}
