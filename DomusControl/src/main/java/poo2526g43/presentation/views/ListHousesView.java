package poo2526g43.presentation.views;

import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.menus.*;

import java.util.List;
import java.util.function.Supplier;

import static java.lang.IO.*;
import static java.lang.String.format;

public class ListHousesView
{
    private final AppController controller;

    public ListHousesView(AppController controller)
    {
        this.controller = controller;
    }

    public void start()
    {
        //
        // Returns a list of MenuItems, one For each house the logged-in account can access.
        // By passing it as a callback to a Menu constructor, the menu will call it
        // every time it displays, meaning the list of items is always up to date.
        //
        Supplier<List<MenuItem>> accessibleHousesSupplier = () ->
            {
                final String HOUSE_FORMAT = "\uD83C\uDFE0 House \"%s\" at \"%s\"";
                try
                {
                    return controller.listAccessibleHouses()
                        .stream()
                        .map(house -> new MenuItem(
                                format(HOUSE_FORMAT, house.getId(), house.getAddress()),
                                () -> new HouseView(controller, house.getId()).start()
                            )
                        )
                        .toList()
                    ;
                }
                catch (Exception e)
                {
                    println("[app] Failed: " + e.getMessage());
                    return List.of();
                }
            }
        ;

        Menu menu = new Menu(accessibleHousesSupplier);
        menu.addItem(new MenuItem("New house", this::promptCreateHouse));
        menu.start();
    }

    private void promptCreateHouse()
    {
        println("[app] Creating new house...");

        // input data...
        String id = "";
        String address = "";
        try
        {
            id = readln(">> Id >> ").strip();
            if (id == null || id.isBlank()) throw new Exception();

            address = readln(">> Address >> ").strip();
        }
        catch (Exception _)
        {
            println("Invalid input!");
            return;
        }

        // attempt insertion...
        try
        {
            controller.createHouse(id, address);
            println("[app] Successfully created house.");
        }
        catch (Exception e)
        {
            println("[app] House creation failed: " + e.getMessage());
        }
    }
}
