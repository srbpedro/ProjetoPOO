package poo2526g43.presentation.menus;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class PickerItem<T>
{
    private static final BooleanSupplier TRUTH = () -> true;
    private static final Supplier<?> NOP = () -> null;

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @NonNull @Getter @Setter
    private String label;

    @NonNull
    private BooleanSupplier precondition = TRUTH;

    @NonNull
    private Supplier<T> action;

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public PickerItem(@NonNull String label,
                      @NonNull Supplier<T> action,
                      @NonNull BooleanSupplier precondition)
    {
        this.label = label;
        this.action = action;
        this.precondition = precondition;
    }

    public PickerItem(@NonNull String label, @NonNull Supplier<T> action)
    {
        this(label, action, TRUTH);
    }

    public PickerItem(@NonNull String label)
    {
        this(label, (Supplier<T>) NOP, TRUTH);
    }

    //_______________________________________________________________________________________________
    // FACTORIES
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    /// For actions that don't return anything.
    public static PickerItem<Void> ofVoid(String label, Runnable action, BooleanSupplier precondition)
    {
        return new PickerItem<>(label, () -> {action.run(); return null;}, precondition);
    }

    /// For actions that don't return anything.
    public static PickerItem<Void> ofVoid(String label, Runnable action)
    {
        return ofVoid(label, action, TRUTH);
    }

    //_______________________________________________________________________________________________
    // LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public boolean isSelectable()
    {
        return precondition.getAsBoolean();
    }

    public T handle()
    {
        return isSelectable() ? action.get() : null;
    }

    @Override
    public String toString()
    {
        return isSelectable() ? label : "-";
    }
}