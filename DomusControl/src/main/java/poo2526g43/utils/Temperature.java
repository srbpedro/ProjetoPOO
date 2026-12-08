package poo2526g43.utils;

public class Temperature
{

    /// Celsius to Fahrenheit. 
    public static double c2f(double c) {return c * 9/5 + 32;}

    /// Fahrenheit to Celsius. 
    public static double f2c(double f) {return (f - 32) * 5/9;}

    /// Celsius to Kelvin. 
    public static double c2k(double c) {return c + 273.15;}

    /// Kelvin to Celsius. 
    public static double k2c(double k) {return k - 273.15;}

    /// Fahrenheit to Kelvin. 
    public static double f2k(double f) {return (f - 32) * 5/9 + 273.15;}

    /// Kelvin to Fahrenheit. 
    public static double k2f(double k) {return (k - 273.15) * 9/5 + 32;}
}