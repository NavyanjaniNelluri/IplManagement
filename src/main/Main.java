package main;

import controller.PlayerController;
import view.PlayerView;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        PlayerView view = new PlayerView(controller);
        view.displayMenu();
    }
}

