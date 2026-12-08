package poo2526g43.presentation.views.deviceInstallStrategies;

import lombok.NonNull;
import poo2526g43.devices.Shutter;
import poo2526g43.presentation.controllers.AppController;
import static java.lang.IO.println;
import static java.lang.String.format;
import static poo2526g43.utils.ConsoleUtils.*;

public class ShutterInstallStrat
        implements IfcDeviceInstallStrat
{
    @Override
    public void install(@NonNull AppController ctrl,
                        @NonNull String houseId,
                        @NonNull String location)
    {
        println(format("[app] Installing a shutter in \"%s\" of \"%s\"...", location, houseId));
        try
        {
            double maxWattage = readDouble("Max wattage");
            if (maxWattage <= 0.0)
            {
                throw new IllegalArgumentException("Physics-defying utterance.");
            }

            double secondsToOpen = readDouble("Seconds to open");
            if (secondsToOpen <= 0.0)
            {
                throw new IllegalArgumentException("Physics-defying utterance.");
            }

            var dev = new Shutter();
            dev.setMaxWattage(maxWattage);
            dev.setSecondsToOpen(secondsToOpen);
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