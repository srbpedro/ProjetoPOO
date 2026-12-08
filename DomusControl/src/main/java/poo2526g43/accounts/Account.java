package poo2526g43.accounts;

import lombok.Getter;
import lombok.NonNull;
import poo2526g43.accounts.exceptions.BadIdFormatAccountException;
import poo2526g43.accounts.exceptions.BadPwdFormatAccountException;

import java.util.Objects;

public class Account
{
    static final int PWD_MIN_SIZE = 3;

    public static boolean validIdFormat(@NonNull String id)
    {
        return !id.isBlank();
    }

    public static boolean validPasswordFormat(@NonNull String password)
    {
        return !password.isBlank()
            && password.length() >= PWD_MIN_SIZE
        ;
    }

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull @Getter
    private String id;

    @NonNull @Getter
    private String pwd;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Account(@NonNull String id, @NonNull String pwd)
    {
        this.id = id;
        this.pwd = pwd;
    }

    public Account(@NonNull Account a)
            throws BadIdFormatAccountException,
                   BadPwdFormatAccountException
    {
        this(a.id, a.pwd);
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public Account clone()
    {
        return new Account(this);
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Account that = (Account) o;
        return Objects.equals(this.id, that.id)
            && Objects.equals(this.pwd, that.pwd)
            ;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, pwd);
    }

    @Override
    public String toString()
    {
        return "Account{id=" + id + ", pwd=" + pwd + "}";
    }
}