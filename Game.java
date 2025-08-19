import com.sun.nio.sctp.SctpStandardSocketOptions;

public class Game {
    Team team1;
    Team team2;

    public Game(Team team1 , Team team2) {
        this.team1=team1;
        this.team2=team2;

    }
    public void play() {
        System.out.println("\n=== Match: " + team1.name + " vs " + team2.name + " ===");
        System.out.println(team1.name + " scored: " + team1.goals);
        System.out.println(team2.name + " scored: " + team2.goals);

        if (team1.goals > team2.goals) {
            System.out.println(team1.name + " won the match!");
            team1.addPoints(3);

        }else if (team2.goals > team1.goals) {
            System.out.println(team2.name + " won the match!");
            team2.addPoints(3);

        }else {
            System.out.println("It's a draw!");
            team1.addPoints(1);
            team2.addPoints(1);

        }
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- Final Team Info ---");
        team1.displayInfo();
        team1.displayPlayers();
        System.out.println();
        team2.displayInfo();
        team2.displayPlayers();

    }
}
