package poo2526g43.house;

import lombok.NonNull;
import poo2526g43.utils.exceptions.*;

import java.util.*;

import static java.lang.String.format;

public class HouseManager
{
    private static final String INEXISTENT_HOUSE_FORMAT = "House \"%s\" not found.";
    private static final String PREEXISTENT_HOUSE_FORMAT = "House \"%s\" already exists.";

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    /// House id -> House
    private final Map<String, House> houses = new HashMap<>();

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public HouseManager()
    {
    }

    //_______________________________________________________________________________________________
    // EXCEPTION HELPERS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private void throwIfMissing(@NonNull String houseId)
            throws InexistentResourceException
    {
        if (!houses.containsKey(houseId)) throw new InexistentResourceException(
            format(INEXISTENT_HOUSE_FORMAT, houseId)
        );
    }

    private void throwIfExists(@NonNull String houseId)
            throws PreexistentResourceException
    {
        if (houses.containsKey(houseId)) throw new PreexistentResourceException(
            format(PREEXISTENT_HOUSE_FORMAT, houseId)
        );
    }

    private void validateHouseId(@NonNull String houseId)
            throws IllegalArgumentException
    {
        if (!House.validIdFormat(houseId)) throw new IllegalArgumentException(
            "House id cannot be blank."
        );
    }

    //_______________________________________________________________________________________________
    // OPERATIONS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    /// Adds a new house to the manager.
    /// Fails if a house with the same ID already exists.
    public void add(@NonNull House h)
            throws PreexistentResourceException,
                   IllegalArgumentException
    {
        validateHouseId(h.getId());
        throwIfExists(h.getId());
        houses.put(h.getId(), new House(h));
    }

    /// Removes the house with the given id, if present.
    /// Fails if no house with that id exists.
    public void remove(@NonNull String houseId)
        throws InexistentResourceException
    {
        throwIfMissing(houseId);
        houses.remove(houseId);
    }

    ///
    /// Retrieves the house with the given id.
    /// Fails if no house with that id exists.
    ///
    @NonNull
    public House get(@NonNull String houseId)
            throws InexistentResourceException
    {
        throwIfMissing(houseId);
        return houses.get(houseId);
    }

    ///
    /// Returns every contained house.
    ///
    @NonNull
    public List<House> getAll()
    {
        return houses.values().stream().toList();
    }

    ///
    /// Tests if a house with the given id exists.
    ///
    public boolean contains(@NonNull String houseId)
    {
        return houses.containsKey(houseId);
    }

    //_______________________________________________________________________________________________
    // OBJECT OVERRIDES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Override
    public String toString() {
        return "HouseManager{houses=" + houses + "}";
    }
}
