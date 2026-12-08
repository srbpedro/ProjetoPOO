package poo2526g43.accounts.exceptions;

/// Thrown on setting the identifier to one that breaks the requirements.
public class BadIdFormatAccountException
        extends IllegalArgumentException
{
    public BadIdFormatAccountException(String message)
    {
        super(message);
    }
}