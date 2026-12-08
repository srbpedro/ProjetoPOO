package poo2526g43.accounts;

import lombok.NonNull;
import poo2526g43.accounts.exceptions.*;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountManager
{
    private final Map<String, Account> accounts = new HashMap<>();

    public boolean contains(@NonNull String accountId)
    {
        return accounts.containsKey(accountId);
    }

    public void remove(@NonNull String accountId)
    {
        accounts.remove(accountId);
    }

    public Account get(@NonNull String accountId)
            throws InexistentResourceException
    {
        Account acc = accounts.get(accountId);
        if (acc == null) throw new InexistentResourceException("No account with id \"" + accountId + "\"");
        return new Account(acc);
    }

    public List<Account> getAll()
    {
        return accounts.values().stream().map(Account::clone).toList();
    }

    public boolean validatePassword(@NonNull String accountId, @NonNull String pwd)
            throws InexistentResourceException
    {
        return get(accountId).getPwd().equals(pwd);
    }

    public void add(@NonNull String accountId, @NonNull String pwd)
            throws PreexistentResourceException,
                   BadPwdFormatAccountException,
                   BadIdFormatAccountException
    {
        // deny bad data first...
        if (!Account.validIdFormat(accountId))
            throw new BadIdFormatAccountException("Account ID cannot be blank.");

        if (!Account.validPasswordFormat(pwd))
            throw new BadPwdFormatAccountException(
                String.format("Password must be at least %d characters long and cannot be blank.", Account.PWD_MIN_SIZE)
            );

        if (contains(accountId))
            throw new PreexistentResourceException(String.format("Account \"%s\" already exists.", accountId));

        accounts.put(accountId, new Account(accountId, pwd));
    }
}