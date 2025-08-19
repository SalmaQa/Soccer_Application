public class Player {
    String name;
    int number;
    String position;

    public Player(String name, int number, String position) {
        this.name = name;
        this.number = number;
        this.position = position;
    }
    public void displayPlayer() {
        System.out.println("Player #" + number + " - " + " (" + position + ")");
    }
}
