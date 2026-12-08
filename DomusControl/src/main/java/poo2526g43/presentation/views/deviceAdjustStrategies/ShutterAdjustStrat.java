package poo2526g43.presentation.views.deviceAdjustStrategies;

import lombok.NonNull;
import poo2526g43.devices.Shutter;
import poo2526g43.presentation.controllers.AppController;

import java.util.UUID;

import static java.lang.IO.println;
import static java.lang.String.format;
import static poo2526g43.utils.ConsoleUtils.printfln;
import static poo2526g43.utils.ConsoleUtils.readDouble;
import static poo2526g43.utils.NumberUtils.requireRange;

public class ShutterAdjustStrat
        implements IfcDeviceAdjustStrat
{
    @Override
    public void adjust(@NonNull AppController ctrl,
                       @NonNull UUID deviceId)
    {
        try
        {
            var device = (Shutter) ctrl.getDevice(deviceId);
            printfln("Adjusting %s", device.toString());

            // updating opening
            double opening = readDouble(format("Opening [0..1] (curr: %.2f)", device.getOpening()));
            requireRange(opening, 0.0, 1.0);
            device.setOpening(opening);

            // send updated
            ctrl.updateDevice(device);
        }
        catch (NumberFormatException _)
        {
            println("Invalid input!");
        }
        catch (IllegalArgumentException e)
        {
            println("Invalid input! " + e.getMessage());
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
        }
    }
}
