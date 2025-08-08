package model;

public class Player {
    private String name;
    private int runs;
    private int matches;

    public Player(String name, int runs, int matches) {
        this.name = name;
        this.runs = runs;
        this.matches = matches;
    }

    public String getName() {
        return name;
    }

    public int getRuns() {
        return runs;
    }

    public int getMatches() {
        return matches;
    }

    public double getAverage() {
        if (matches == 0) return 0;
        return (double) runs / matches;
    }
}
