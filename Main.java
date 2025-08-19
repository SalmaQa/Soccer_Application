import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to my soccer game!");


      try {
           Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
       }


        League league = new League();


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }


        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter name for Team 1: ");
        String team1Name = scanner.nextLine();
        Team team1 = new Team(team1Name, 0);

        System.out.print("Enter number of players for " + team1Name + ": ");
        int numPlayers1 = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < numPlayers1; i++) {
            System.out.print("Enter player " + (i + 1) + " name: ");
            String playerName = scanner.nextLine();
            System.out.print("Enter player " + (i + 1) + " number: ");
            int playerNumber = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter player " + (i + 1) + " position: ");
            String position = scanner.nextLine();
            team1.addPlayer(new Player(playerName, playerNumber, position));
        }


        System.out.print("Enter name for Team 2: ");
        String team2Name = scanner.nextLine();
        Team team2 = new Team(team2Name, 0);

        System.out.print("Enter number of players for " + team2Name + ": ");
        int numPlayers2 = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < numPlayers2; i++) {
            System.out.print("Enter player " + (i + 1) + " name: ");
            String playerName = scanner.nextLine();
            System.out.print("Enter player " + (i + 1) + " number: ");
            int playerNumber = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter player " + (i + 1) + " position: ");
            String position = scanner.nextLine();
            team2.addPlayer(new Player(playerName, playerNumber, position));
        }


       league.addTeam(team1);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        league.addTeam(team2);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }



        league.playAllMatches();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        league.displayStandings();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


}