public class Event {
    int minute;
    String type;
    Player player;
    Team team;

    public Event(int minute, String type, Player player, Team team) {
        this.minute = minute;
        this.type = type;
        this.player = player;
        this.team = team;
    }

    public void displayEvent() {
        System.out.println("Minute " + minute + ": " + type + " by " + player.name + " (" + team.name + ")");
    }
}
