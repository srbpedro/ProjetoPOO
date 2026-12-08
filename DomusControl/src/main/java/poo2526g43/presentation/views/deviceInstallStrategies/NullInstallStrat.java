package poo2526g43.presentation.views.deviceInstallStrategies;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;

import static java.lang.IO.println;
import static java.lang.String.format;

public class NullInstallStrat
        implements IfcDeviceInstallStrat
{

    @Override
    public void install(@NonNull AppController ctrl,
                        @NonNull String houseId,
                        @NonNull String location)
    {
        println("Unsupported device.");
    }
}