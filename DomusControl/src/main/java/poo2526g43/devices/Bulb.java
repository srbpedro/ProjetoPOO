package poo2526g43.devices;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.Objects;

import static java.lang.String.format;

public class Bulb
        extends Light
{
    // Domain observations...
    // BulbLight formula for wattage: P = Psuper * ( 0.8 + 0.2 * (T-Tmin)/(Tmax-Tmin) )

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Getter @Setter
    private int minTemp = 2700;

    @Getter @Setter
    private int maxTemp = 4000;

    @Getter
    private int temp = minTemp;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Bulb()
    {
    }

    public Bulb(int minTemp, int maxTemp)
    {
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
        setTemp(temp);
    }

    public Bulb(Bulb other)
    {
        super(other);
        this.minTemp = other.minTemp;
        this.maxTemp = other.maxTemp;
        this.temp    = other.temp;
    }

    //_______________________________________________________________________________________________
    // PROPERTY ACCESS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public final void setTemp(int temp)
    {
        this.temp = Math.clamp(temp,
                minTemp, maxTemp
        );
    }

    //_______________________________________________________________________________________________
    // BUSINESS LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public @NonNull String getType()
    {
        return "Bulb";
    }

    @Override
    public @NonNull String toLabelString()
    {
        return format("\uD83D\uDCA1 Bulb: %.1fW, %dK at %.1f brightness",
                super.getMaxWattage(),
                getTemp(),
                super.getBrightness()
        );
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public Bulb clone()
    {
        return new Bulb(this);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(
            super.hashCode(),
            this.minTemp, this.maxTemp, this.temp
        );
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (o == null || this.getClass() != o.getClass())
            return false;

        Bulb that = (Bulb) o;
        return super.equals(o)
            && this.minTemp == that.minTemp
            && this.maxTemp == that.maxTemp
            && this.temp    == that.temp
        ;
    }

    @Override
    public String toString()
    {
        return format(
            "%s{tempMin=%d, tempMax=%d, temp=%d}",
            super.toString(), minTemp, maxTemp, temp
        );
    }
}
