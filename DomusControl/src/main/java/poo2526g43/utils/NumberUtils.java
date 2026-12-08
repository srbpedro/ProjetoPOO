package poo2526g43.utils;

public class NumberUtils
{
    public static void requireRange(double x, double min, double max)
    {
        if (x < min || x > max) throw new IllegalArgumentException("Out of bounds.");
    }

    public static void requireRange(int x, int min, int max)
    {
        if (x < min || x > max) throw new IllegalArgumentException("Out of bounds.");
    }
}
