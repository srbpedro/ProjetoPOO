package poo2526g43.presentation.views;

import lombok.NonNull;
import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.menus.Menu;

import static java.lang.IO.*;

public class StartView
{
    @NonNull
    private final AppController controller;

    public StartView(@NonNull AppController controller)
    {
        this.controller = controller;
    }

    public void start()
    {
        Menu.cls();
        new LoginView(controller).start();
        println("That's all, folks!");
    }
}
