package poo2526g43.presentation.views;

import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.menus.Menu;
import poo2526g43.presentation.menus.MenuItem;

import java.util.List;

import static java.lang.IO.*;
import static java.lang.String.format;

public class LoginView
{
    private final AppController controller;

    public LoginView(AppController controller)
    {
        this.controller = controller;
    }

    public void start()
    {
        Menu menu = new Menu();
        menu.setHeaderSupplier(() -> String.join("\n",
            "                                                ",
            "  .---.                                         ",
            "  : .  :                                        ",
            "  : :: : .--. ,-.,-.,-..-..-. .--.              ",
            "  : :; :' .; :: ,. ,. :: :; :`._-.'             ",
            "  :___.'`.__.':_;:_;:_;`.__.'`.__.'             ",
            "         .--.              .-.            .-.   ",
            "        : .--'            .' `.           : :   ",
            "        : :    .--. ,-.,-.`. .'.--.  .--. : :   ",
            "        : :__ ' .; :: ,. : : : : ..'' .; :: :   ",
            "        `.__.'`.__.':_;:_; :_; :_;  `.__.'`._;  ",
            "                                                ",
            "                                                "
        ));
        menu.addItem(new MenuItem("Log in", () ->
            {
                promptLogIntoAccount();
                if (controller.isLoggedIn())
                {
                    new ListHousesView(controller).start();
                    controller.logOutOfAccount();
                }
            }
        ));
        menu.addItem(new MenuItem("Register", this::promptCreateAccount));
        menu.addItem(new MenuItem("List Accounts", () ->
            {
                List<String> accounts = controller.listAccounts();
                println("Registered Accounts:");
                if (accounts.isEmpty())
                {
                    println("(none)");
                }
                else
                {
                    accounts.forEach(IO::println);
                }
            }
        ));
        menu.start();
    }


    ///
    /// Receives input of credentials for account creation.
    ///
    private void promptCreateAccount()
    {
        println("[app] Creating account...");

        // input credentials...
        String name;
        String pwd;
        try
        {
            name = readln(">> Name >> ").strip();
            if (name == null || name.isBlank()) throw new Exception();

            pwd  = readln(">> Pass >> ");
            if (pwd == null || pwd.isBlank()) throw new Exception();
        }
        catch (Exception _)
        {
            println("Invalid input!");
            return;
        }

        // attempt account creation...
        try
        {
            controller.createAccount(name, pwd);
            println(
                format("[app] Successfully created account \"%s\".", name)
            );
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
        }
    }

    ///
    /// Receives input of credentials for account login.
    ///
    private void promptLogIntoAccount()
    {
        println("[app] Logging into account...");

        // input credentials...
        String name;
        String pwd;
        try
        {
            name = readln(">> Name >> ").strip();
            if (name == null || name.isBlank()) throw new Exception();

            pwd = readln(">> Pass >> ");
            if (pwd == null || pwd.isBlank()) throw new Exception();
        }
        catch (Exception _)
        {
            println("Invalid input!");
            return;
        }

        // attempt login...
        try
        {
            boolean success = controller.logIntoAccount(name, pwd);
            if (!success)
            {
                throw new Exception("Invalid credentials!");
            }
            println("[app] Successfully logged in.");
        }
        catch (Exception e)
        {
            println("[app] Failed: " + e.getMessage());
        }
    }
}