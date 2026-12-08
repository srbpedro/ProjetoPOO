package poo2526g43.presentation.views.deviceAdjustStrategies;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;

import java.util.UUID;

import static java.lang.IO.println;

public class NullAdjustStrat
        implements IfcDeviceAdjustStrat
{
    @Override
    public void adjust(@NonNull AppController ctrl,
                       @NonNull UUID deviceId)
    {
        println("Unsupported device.");
    }
}
