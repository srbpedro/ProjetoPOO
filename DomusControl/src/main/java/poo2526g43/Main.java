package poo2526g43;

import poo2526g43.presentation.controllers.AppController;
import poo2526g43.presentation.views.StartView;

class Main
{
    static void main()
    {
        var ctrl = new AppController();
        var view = new StartView(ctrl);

        view.start();
    }
}
