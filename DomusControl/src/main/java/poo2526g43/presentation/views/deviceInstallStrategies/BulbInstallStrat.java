package poo2526g43.presentation.views.deviceInstallStrategies;

import lombok.NonNull;
import poo2526g43.devices.Bulb;
import poo2526g43.presentation.controllers.AppController;

import static java.lang.IO.*;
import static java.lang.String.format;
import static poo2526g43.utils.ConsoleUtils.*;

public class BulbInstallStrat
        implements IfcDeviceInstallStrat
{
    @Override
    public void install(@NonNull AppController ctrl,
                        @NonNull String houseId,
                        @NonNull String location)
    {
        println(format("[app] Installing a bulb in \"%s\" of \"%s\"...", location, houseId));
        try
        {
            double maxWattage = readDouble("Max wattage");
            if (maxWattage < 0.0)
            {
                throw new IllegalArgumentException("Physics-defying.");
            }

            int minTemp = readInt("Min kelvins");
            if (minTemp < 0)
            {
                throw new IllegalArgumentException("Physics-defying.");
            }

            int maxTemp = readInt("Max kelvins");
            if (maxTemp < 0 || maxTemp <= minTemp)
            {
                throw new IllegalArgumentException("Physics-defying.");
            }

            var dev = new Bulb();
            dev.setMaxWattage(maxWattage);
            dev.setMinTemp(minTemp);
            dev.setMaxTemp(maxTemp);
            dev.setTemp(dev.getMinTemp());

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
