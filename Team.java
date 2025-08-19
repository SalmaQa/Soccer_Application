import java.util.ArrayList;

public class Team {
     public String name;
    public int goals;
    int points;

    public Team(String name, int goals) {
        this.name = name;
        this.goals = goals;
        this.points = 0;
    }
    public void displayInfo() {
        System.out.println("Team: " + name + " | Goals: " + goals + " | Points: " + points);
    }
    public void addPoints(int points) {
        this.points += points;
        System.out.println("Team: " + name + " | Goals: " + goals + " | Points: " + points);
    }

    ArrayList<Player> players = new ArrayList<>();

    public void addPlayer(Player p) {
        players.add(p);
    }
    public void displayPlayers() {
        System.out.println("Players of " + name + ":");
        for (Player p : players) {
            p.displayPlayer();
        }
    }
}
