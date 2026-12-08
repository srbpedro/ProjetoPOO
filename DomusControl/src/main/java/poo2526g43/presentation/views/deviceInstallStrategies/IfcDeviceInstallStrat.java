package poo2526g43.presentation.views.deviceInstallStrategies;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;

public interface IfcDeviceInstallStrat
{
    void install(@NonNull AppController ctrl,
                 @NonNull String houseId,
                 @NonNull String location);
}
