package poo2526g43.presentation.views;
import lombok.NonNull;
import poo2526g43.presentation.views.deviceAdjustStrategies.*;
import poo2526g43.presentation.views.deviceInstallStrategies.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class DeviceStrategyFactory
{
    private record StratTuple(
        @NonNull IfcDeviceInstallStrat installer,
        @NonNull IfcDeviceAdjustStrat adjuster)
    {}

    @NonNull
    private static final Map<String, StratTuple> STRATS = Map.of(
        "Shutter", new StratTuple(new ShutterInstallStrat(), new ShutterAdjustStrat()),
        "Light",   new StratTuple(new LightInstallStrat(),   new LightAdjustStrat()),
        "Bulb",    new StratTuple(new BulbInstallStrat(),    new BulbAdjustStrat())
    );

    @NonNull
    private static final DeviceStrategyFactory.StratTuple NULL_STRAT = new StratTuple(
            new NullInstallStrat(), new NullAdjustStrat()
    );

    public static List<String> listTypes()
    {
        return STRATS.keySet().stream().sorted().toList();
    }

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull
    final String deviceType;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    DeviceStrategyFactory(@NonNull String deviceType)
    {
        this.deviceType = deviceType;
    }

    //_______________________________________________________________________________________________
    // STRAT ACCESSORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public @NonNull IfcDeviceAdjustStrat getAdjuster()
    {
        return Optional
            .ofNullable(STRATS.get(deviceType))
            .orElse(NULL_STRAT)
            .adjuster()
        ;
    }

    public @NonNull IfcDeviceInstallStrat getInstaller()
    {
        return Optional
            .ofNullable(STRATS.get(deviceType))
            .orElse(NULL_STRAT)
            .installer()
        ;
    }
}