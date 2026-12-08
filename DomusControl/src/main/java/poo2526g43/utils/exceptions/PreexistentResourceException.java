package poo2526g43.utils.exceptions;

/// Thrown on creation of a new keyed resource if passed a key that's already contained,
/// like trying to register a new account with a non-unique identifier.
public class PreexistentResourceException
        extends Exception
{
    public PreexistentResourceException(String message)
    {
        super(message);
    }
}
