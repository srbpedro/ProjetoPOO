package poo2526g43.presentation.menus;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static java.lang.IO.*;
import static java.lang.String.format;
import static java.lang.System.lineSeparator;

public class Menu
{
    private static final String ITEM_FORMAT = "[%d] %s";

    public static void cls()
    {
        println(lineSeparator().repeat(3) + "─".repeat(30));
    }

    //_______________________________________________________________________________________________
    // INSTANCE FIELDS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    @Setter
    private boolean running = true;

    @Setter
    private boolean runOnce = false;

    private List<MenuItem> staticItems = new ArrayList<>();
    private Supplier<List<MenuItem>> dynamicItemSupplier = null;
    private List<MenuItem> currentItems = new ArrayList<>();

    @Getter @Setter
    private Supplier<String> headerSupplier = () -> "";

    //_______________________________________________________________________________________________
    // CONSTRUCTORS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public Menu()
    {
    }

    public Menu(@NonNull List<@NonNull MenuItem> staticItems)
    {
        this.staticItems.addAll(staticItems);
    }

    public Menu(@NonNull Supplier<@NonNull List<MenuItem>> dynamicItemSupplier)
    {
        this.dynamicItemSupplier = dynamicItemSupplier;
    }

    //_______________________________________________________________________________________________
    // INTERNAL HELPERS
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    private void displayItems()
    {
        // build a fresh items list
        currentItems.clear();
        if (dynamicItemSupplier != null)
        {
            currentItems.addAll(dynamicItemSupplier.get());
        }
        currentItems.addAll(staticItems);

        // then print the items
        for (int i = 0; i < currentItems.size(); i++)
        {
            println(String.format(ITEM_FORMAT, i + 1, currentItems.get(i).toString()));
        }
        println(String.format(ITEM_FORMAT, 0, "Back"));
    }

    private void displayHeader()
    {
        println(headerSupplier.get());
    }

    private int getSelection()
            throws NumberFormatException
    {
        return Integer.parseInt(readln(">> Option >> "));
    }

    private void handleSelection(int sel)
        throws IndexOutOfBoundsException
    {
        switch (sel)
        {
            case 0 -> running = false;
            default -> currentItems.get(sel-1).handle();
        }
    }

    //_______________________________________________________________________________________________
    // LOGIC
    //‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾‾

    public void addItem(@NonNull MenuItem item)
    {
        staticItems.add(item);
    }

    public void start()
    {
        while (running) try
        {
            displayHeader();
            displayItems();
            int sel = getSelection();
            cls();
            handleSelection(sel);
            if (runOnce) break;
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