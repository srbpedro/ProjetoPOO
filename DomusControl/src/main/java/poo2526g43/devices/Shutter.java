package poo2526g43.devices;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.Objects;

import static java.lang.String.format;

public class Shutter
        extends AbcDevice
{

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Getter
    private double opening = 0.0;

    @Getter @Setter
    private double secondsToOpen = 5.0;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Shutter()
    {
    }

    public Shutter(double opening)
    {
        setOpening(opening);
    }

    public Shutter(@NonNull Shutter other)
    {
        super(other);
        this.opening = other.opening;
        this.secondsToOpen = other.secondsToOpen;
    }

    //_______________________________________________________________________________________________
    // PROPERTY ACCESS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public void setOpening(double opening)
    {
        this.opening = Math.clamp(opening, 0.0, 1.0);
    }

    //_______________________________________________________________________________________________
    // BUSINESS LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public @NonNull String getType()
    {
        return "Shutter";
    }

    @Override
    public @NonNull String toLabelString()
    {
        return format("Shutter: %.1fW, %.1f opened",
                super.getMaxWattage(),
                getOpening()
        );
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public Shutter clone()
    {
        return new Shutter(this);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(
            super.hashCode(),
            this.opening,
            this.secondsToOpen
        );
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || this.getClass() != o.getClass())
            return false;

        Shutter that = (Shutter) o;
        return super.equals(o)
            && this.opening == that.opening
            && this.secondsToOpen == that.secondsToOpen
        ;
    }

    @Override
    public String toString()
    {
        return String.format(
            "%s{opening=%.2f}",
            super.toString(), opening
        );
    }
}
