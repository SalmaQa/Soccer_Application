import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class League {
    ArrayList<Team> teams;

    public League() {
        teams = new ArrayList<>();
    }
    public void addTeam(Team team) {
        teams.add(team);
    }
    public void playAllMatches() {
        for (int i = 0; i < teams.size(); i++) {
            for (int j = i + 1 ; j <teams.size(); j++) {
                Team t1 = teams.get(i);
                Team t2 = teams.get(j);

             //   int goals1 = (int) (Math.random() * 5);
             //   int goals2 = (int) (Math.random() * 5);
                Scanner scanner = new Scanner(System.in);
                System.out.print("Enter goals for " + t1.name + ": ");
                int goals1 = scanner.nextInt();
                System.out.print("Enter goals for " + t2.name + ": ");
                int goals2 = scanner.nextInt();


                t1.goals = goals1;
                t2.goals = goals2;

                Game match = new Game(t1, t2);
                match.play();
                saveResult(t1, t2);

               // Event event = new Event("Match Day", t1.name + " vs " + t2.name, "Regular Season Match");
               // event.displayEvent();


            }

        }
    }
    private void saveResult(Team t1, Team t2) {
        try (FileWriter writer = new FileWriter("results.txt", true)) {
            writer.write(t1.name + " " + t1.goals + " - " + t2.goals + " " + t2.name + "\n");
        } catch (IOException e) {
            System.out.println("Error saving results: " + e.getMessage());
        }
    }
    public  void displayStandings() {
        Collections.sort(teams, new Comparator<Team>() {
            @Override
            public int compare(Team t1, Team t2) {
                return t2.points - t1.points;
            }
        });
        System.out.println("\n=== League Standings ===");
        for (int i = 0; i < teams.size(); i++) {
            Team t = teams.get(i);
            System.out.println((i + 1) + ". " + t.name + " - " + t.points + "pts");
        }
    }
}

