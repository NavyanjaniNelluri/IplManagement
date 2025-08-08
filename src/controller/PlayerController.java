package controller;

import model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players;

    public PlayerController() {
        players = new ArrayList<>();
    }

    public void addPlayer(String name, int runs, int matches) {
        Player player = new Player(name, runs, matches);
        players.add(player);
    }

    public List<Player> getAllPlayers() {
        return players;
    }

    public Player getTopScorer() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        return top;
    }
}
