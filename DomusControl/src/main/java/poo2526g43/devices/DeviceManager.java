package poo2526g43.devices;

import lombok.NonNull;
import poo2526g43.utils.exceptions.InexistentResourceException;
import poo2526g43.utils.exceptions.PreexistentResourceException;

import java.util.*;
import java.util.function.Predicate;

import static java.lang.String.format;

public class DeviceManager
{
    private static final String INEXISTENT_FORMAT = "Device %s not found.";
    private static final String PREEXISTENT_FORMAT = "Device %s already exists.";

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private final Map<UUID, AbcDevice> devices = new HashMap<>();

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public DeviceManager()
    {
    }

    //_______________________________________________________________________________________________
    // EXCEPTION HELPERS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private void throwIfMissing(@NonNull UUID id)
            throws InexistentResourceException
    {
        if (!devices.containsKey(id)) throw new InexistentResourceException(
            format(INEXISTENT_FORMAT, id)
        );
    }

    private void throwIfExists(@NonNull UUID id)
            throws PreexistentResourceException
    {
        if (devices.containsKey(id)) throw new PreexistentResourceException(
            format(PREEXISTENT_FORMAT, id)
        );
    }

    //_______________________________________________________________________________________________
    // OPERATIONS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public boolean contains(@NonNull UUID id)
    {
        return devices.containsKey(id);
    }

    public AbcDevice get(@NonNull UUID id)
            throws InexistentResourceException
    {
        throwIfMissing(id);
        return devices.get(id).clone();
    }

    public void add(@NonNull AbcDevice d)
            throws PreexistentResourceException
    {
        throwIfExists(d.getId());
        devices.put(d.getId(), d.clone());
    }

    public void update(@NonNull AbcDevice d)
            throws InexistentResourceException,
                   IllegalStateException
    {
        throwIfMissing(d.getId());
        if (d.getClass() != devices.get(d.getId()).getClass())
        {
            throw new IllegalStateException("Can't change a device's type.");
        }
        devices.put(d.getId(), d.clone());
    }

    public void remove(@NonNull UUID id)
            throws InexistentResourceException
    {
        throwIfMissing(id);
        devices.remove(id);
    }

    public List<AbcDevice> getAll(Predicate<AbcDevice> filter)
    {
        return devices.values().stream().filter(filter).map(x -> x.clone()).toList();
    }
}
