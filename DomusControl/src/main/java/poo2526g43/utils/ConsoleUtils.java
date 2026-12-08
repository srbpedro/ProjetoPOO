package poo2526g43.utils;

import static java.lang.IO.*;
import static java.lang.String.format;
import static java.lang.System.lineSeparator;

public class ConsoleUtils
{
    public static int readInt(String label)
            throws NumberFormatException
    {
        return Integer.parseInt(readln(
            format(">> %s >> ", (label==null) ? "Value" : label.strip()))
        );
    }

    public static double readDouble(String label)
            throws NumberFormatException
    {
        return Double.parseDouble(readln(
            format(">> %s >> ", (label==null) ? "Value" : label.strip()))
        );
    }

    public static void printf(String fmt, Object... args)
    {
        print(format(fmt, args));
    }

    public static void printfln(String fmt, Object... args)
    {
        printf(fmt + lineSeparator(), args);
    }
}
