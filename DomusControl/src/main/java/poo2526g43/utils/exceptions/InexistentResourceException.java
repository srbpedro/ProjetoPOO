package poo2526g43.utils.exceptions;

/// Thrown on request for a keyed resource that isn't contained, like
/// trying to login with an account id that doesn't exist.
public class InexistentResourceException
        extends Exception
{
    public InexistentResourceException(String message)
    {
        super(message);
    }
}
