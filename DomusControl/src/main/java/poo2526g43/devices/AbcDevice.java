package poo2526g43.devices;

import java.util.Objects;
import java.util.UUID;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import poo2526g43.utils.IfcViewable;

public abstract class AbcDevice
        implements IfcViewable
{
    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull @Getter @Setter
    private UUID id = UUID.randomUUID();

    @NonNull @Getter @Setter
    private String manufacturer = "";

    @NonNull @Getter @Setter
    private String model = "";

    @Getter @Setter
    private double maxWattage = 0.0;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    protected AbcDevice()
    {
    }

    protected AbcDevice(@NonNull AbcDevice other)
    {
        this.id            = other.id;
        this.manufacturer  = other.manufacturer;
        this.model         = other.model;
        this.maxWattage    = other.maxWattage;
    }

    //_______________________________________________________________________________________________
    // BUSINESS LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public abstract @NonNull String getType();

    public @NonNull String toLabelString()
    {
        return "Unsupported device";
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public abstract AbcDevice clone();

    @Override
    public int hashCode()
    {
        return Objects.hash(
            id, manufacturer, model
        );
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;

        AbcDevice that = (AbcDevice) o;
        return id.equals(that.id)
            && manufacturer.equals(that.manufacturer)
            && model.equals(that.model)
        ;
    }

    @Override
    public String toString()
    {
        return String.format(
            "%s{id='%s', manufacturer='%s', model='%s'}",
            getClass().getSimpleName(), id, manufacturer, model
        );
    }
}