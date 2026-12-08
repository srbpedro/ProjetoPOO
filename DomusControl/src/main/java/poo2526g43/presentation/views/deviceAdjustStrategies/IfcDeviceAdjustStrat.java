package poo2526g43.presentation.views.deviceAdjustStrategies;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;

import java.util.UUID;

public interface IfcDeviceAdjustStrat
{
    void adjust(@NonNull AppController ctrl,
                @NonNull UUID deviceId);
}
