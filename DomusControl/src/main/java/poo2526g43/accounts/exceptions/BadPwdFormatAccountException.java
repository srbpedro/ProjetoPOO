package poo2526g43.accounts.exceptions;

/// Thrown on setting the password to one that breaks the requirements.
public class BadPwdFormatAccountException
        extends IllegalArgumentException
{
    public BadPwdFormatAccountException(String message)
    {
        super(message);
    }
}