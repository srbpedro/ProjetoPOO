package poo2526g43.presentation.menus;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static java.lang.IO.*;
import static java.lang.String.format;
import static java.lang.Integer.parseInt;
import static java.lang.System.lineSeparator;


public class Picker<T>
{
    private static final String ITEM_FORMAT = "[%d] %s";

    private static void cls()
    {
        println(lineSeparator().repeat(3) + "─".repeat(30));
        // print(lineSeparator().repeat(3));
    }

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private final List<PickerItem<T>> staticItems = new ArrayList<>();
    private Supplier<List<PickerItem<T>>> dynamicItemSupplier = null;
    private List<PickerItem<T>> currentItems = new ArrayList<>();

    @Getter @Setter
    private Supplier<String> headerSupplier = () -> "";

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Picker()
    {
    }

    public Picker(@NonNull List<@NonNull PickerItem<T>> staticItems)
    {
        this.staticItems.addAll(staticItems);
    }

    public Picker(@NonNull Supplier<@NonNull List<PickerItem<T>>> dynamicItemSupplier)
    {
        this.dynamicItemSupplier = dynamicItemSupplier;
    }

    //_______________________________________________________________________________________________
    // INTERNAL HELPERS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private void displayHeader()
    {
        println(headerSupplier.get());
    }

    private void displayItems()
    {
        // update the items
        currentItems.clear();
        if (dynamicItemSupplier != null)
        {
            currentItems.addAll(dynamicItemSupplier.get());
        }
        currentItems.addAll(staticItems);

        // then print them
        for (int i = 0; i < currentItems.size(); i++)
        {
            println(format(ITEM_FORMAT, i+1, currentItems.get(i)));
        }
        println(format(ITEM_FORMAT, 0, "Cancel"));
    }

    private int getSelection()
            throws NumberFormatException
    {
        return parseInt(readln(">> Option >> "));
    }

    private T handleSelection(int sel)
        throws IndexOutOfBoundsException
    {
        return switch (sel)
        {
            case 0 ->  null;
            default -> currentItems.get(sel-1).handle();
        };
    }

    //_______________________________________________________________________________________________
    // LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public void addItem(@NonNull PickerItem<T> item)
    {
        staticItems.add(item);
    }

    ///
    /// Shows the menu once, waits for a valid selection,
    /// executes the chosen item's action and returns its result.
    ///
    /// @return the result of the selected item, or null if the user chose "Back"
    ///
    public T start()
    {
        while (true) try
        {
            displayHeader();
            displayItems();
            int sel = getSelection();
            cls();
            return handleSelection(sel);
        }
        catch (NumberFormatException _)
        {
            println("Invalid input :(");
        }
        catch (IndexOutOfBoundsException _)
        {
            println(format("Enter an option in 0..%d!", currentItems.size()));
        }
    }
}