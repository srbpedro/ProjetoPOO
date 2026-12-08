package poo2526g43.policy;

import lombok.NonNull;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.*;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;

import static java.lang.String.format;

/**
 * Maps a resource to its access policy.
 * Only accounts mentioned in a resource's access policy should be able to interact with it.
 * It's used on the context of managing an account's permissions to a house in the system.
 */
public class PolicyManager
{
    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    /**
     * For each resource, the access policy that governs access to it.
     */
    private Map<String, Policy> policies = new HashMap<>();

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public PolicyManager()
    {
    }

    //_______________________________________________________________________________________________
    // LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    ///
    /// Test that the resource exists.
    ///
    public boolean contains(@NonNull String resourceId)
    {
        return policies.containsKey(resourceId);
    }

    ///
    /// Gets the corresponding policy. Fails if not found.
    ///
    public Policy get(@NonNull String resourceId)
            throws InexistentResourceException
    {
        Policy policy = policies.get(resourceId);
        if (policy == null) throw new InexistentResourceException("No such resource.");
        return policy;
    }

    ///
    /// Adds a policy for a unique resourceId.
    /// Fails if the resourceId already exists.
    ///
    public void add(@NonNull String resourceId, @NonNull String adminId)
            throws PreexistentResourceException
    {
        policies.put(resourceId, new Policy(adminId));
    }

    ///
    /// Removes a policy ifor the given resourceId, if it exists.
    ///
    public void remove(@NonNull String resourceId)
            throws InexistentResourceException
    {

        policies.remove(resourceId);
    }

    public List<String> getAllResources(Predicate<Policy> filter)
    {
        return policies.entrySet().stream()
            .filter(x -> filter.test(x.getValue()))
            .map(Map.Entry::getKey)
            .toList();
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public String toString()
    {
        return format("PolicyManager{policies=%s}", policies);
    }
}