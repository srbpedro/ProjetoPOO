package poo2526g43.presentation.views.deviceAdjustStrategies;

import lombok.NonNull;
import poo2526g43.devices.Light;
import poo2526g43.presentation.controllers.AppController;

import java.util.UUID;

import static java.lang.IO.println;
import static java.lang.String.format;
import static poo2526g43.utils.ConsoleUtils.*;
import static poo2526g43.utils.NumberUtils.requireRange;

public class LightAdjustStrat
        implements IfcDeviceAdjustStrat
{
    @Override
    public void adjust(@NonNull AppController ctrl,
                       @NonNull UUID deviceId)
    {
        try
        {
            var device = (Light) ctrl.getDevice(deviceId);
            printfln("Adjusting %s", device.toString());

            // updating brightness
            double brightness = readDouble(format("Brightness [0..1] (curr: %.2f)", device.getBrightness()));
            requireRange(brightness, 0.0, 1.0);
            device.setBrightness(brightness);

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
