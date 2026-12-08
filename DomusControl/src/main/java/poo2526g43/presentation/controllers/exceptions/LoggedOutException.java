package poo2526g43.presentation.controllers.exceptions;

public class LoggedOutException
        extends Exception
{
    public LoggedOutException()
    {
        super("Operation requires being logged in.");
    }
}
