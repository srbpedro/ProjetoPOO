package poo2526g43.presentation.views.deviceInstallStrategies;

import lombok.NonNull;
import poo2526g43.devices.Light;
import poo2526g43.presentation.controllers.AppController;

import static java.lang.IO.*;
import static java.lang.String.format;
import static poo2526g43.utils.ConsoleUtils.*;

public class LightInstallStrat
        implements IfcDeviceInstallStrat
{
    private String getType()
    {
        return "Light";
    }

    @Override
    public void install(@NonNull AppController ctrl,
                        @NonNull String houseId,
                        @NonNull String location)
    {
        printfln("[app] Installing a light in \"%s\" of \"%s\"...", location, houseId);
        try
        {
            double maxWattage = readDouble("Max wattage");
            if (maxWattage < 0.0)
            {
                throw new IllegalArgumentException("Physics-defying utterance.");
            }

            var dev = new Light();
            dev.setMaxWattage(maxWattage);
            ctrl.installDevice(houseId, location, dev);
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