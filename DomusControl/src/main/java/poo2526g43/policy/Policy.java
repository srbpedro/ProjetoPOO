package poo2526g43.policy;

import lombok.Getter;
import lombok.NonNull;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.lang.String.format;

///
/// Defines who can access some resource and up to which degree.
/// Used to stratify house permissions.
///
public class Policy
{
    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull @Getter
    private String adminId;

    @NonNull
    private Set<String> guestIds = new HashSet<>();

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    ///
    /// Creates a new policy with no initial guests.
    ///
    public Policy(@NonNull String adminId)
    {
        this.adminId = adminId;
    }

    ///
    /// Creates a new policy with an admin and initial guests.
    ///
    public Policy(@NonNull String adminId, @NonNull Set<String> guestIds)
    {
        this(adminId);
        this.guestIds = guestIds.stream()
                                .filter(Objects::nonNull)
                                .collect(Collectors.toSet());
    }

    ///
    /// True if the given account is the admin of this resource.
    ///
    public boolean isAdministeredBy(@NonNull String accountId)
    {
        return adminId.equals(accountId);
    }

    ///
    /// True if the account is present and has guest-level access or greater.
    ///
    public boolean isAccessedBy(@NonNull String accountId)
    {
        return adminId.equals(accountId) || guestIds.contains(accountId);
    }

    ///
    /// Adds an account with guest-level permissions.
    /// Nothing done if the account is already registered at guest-level or above.
    ///
    public void enlistGuest(@NonNull String accountId)
            throws PreexistentResourceException,
                   IllegalArgumentException
    {
        if (guestIds.contains(accountId)) throw new PreexistentResourceException(
            "The given account is a guest already."
        );

        if (adminId.equals(accountId)) throw new IllegalArgumentException(
            "Can't add the admin as guest."
        );

        guestIds.add(accountId);
    }

    ///
    /// Removes a guest.
    ///
    public void delistGuest(@NonNull String accountId)
            throws InexistentResourceException
    {
        if (!guestIds.contains(accountId)) throw new InexistentResourceException(
            "The given account isn't a guest here."
        );
        guestIds.remove(accountId);
    }

    ///
    /// Returns a copy of the registered guests' IDs.
    ///
    public Set<String> getGuestIds()
    {
        return new HashSet<>(guestIds);
    }

    ///
    /// Returns the ids of everyone with access to this resource.
    ///
    public Set<String> getAllWithAccess()
    {
        return Stream.concat(Stream.of(adminId), guestIds.stream())
             .collect(Collectors.toUnmodifiableSet());
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public String toString()
    {
        return format(
            "%s{adminId=%s, guestIds=[%s]}",
            getClass().getSimpleName(),
            adminId,
            String.join(",", guestIds)
        );
    }
}