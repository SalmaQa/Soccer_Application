import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Collections;


public class SoccerAppGUI extends JFrame {
    // Team info inputs
    private final JTextField team1NameField = new JTextField();
    private final JTextField team2NameField = new JTextField();
    private final JSpinner goals1Spinner = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
    private final JSpinner goals2Spinner = new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));

    // Players models & lists for each team
    private final DefaultListModel<String> team1PlayersModel = new DefaultListModel<>();
    private final DefaultListModel<String> team2PlayersModel = new DefaultListModel<>();
    private final JList<String> team1PlayersList = new JList<>(team1PlayersModel);
    private final JList<String> team2PlayersList = new JList<>(team2PlayersModel);

    // Actual players
    private final java.util.List<Player> team1Players = new ArrayList<>();
    private final java.util.List<Player> team2Players = new ArrayList<>();

    // Player input controls
    private final JTextField playerNameField = new JTextField();
    private final JTextField playerNumberField = new JTextField();
    private final JTextField playerPositionField = new JTextField();
    private final JComboBox<String> teamSelect = new JComboBox<>(new String[]{"Team 1", "Team 2"});

    // Output areas
    private final JTextArea logArea = new JTextArea(10, 60);
    private final JTextArea tableArea = new JTextArea(5, 60);

    public SoccerAppGUI() {
        super("Soccer Application - GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        // ===== Top panel: Teams & Goals =====
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 12, 12));
        topPanel.add(buildTeamPanel("Team 1", team1NameField, goals1Spinner, team1PlayersList));
        topPanel.add(buildTeamPanel("Team 2", team2NameField, goals2Spinner, team2PlayersList));

        // ===== Middle panel: Add Player =====
        JPanel addPlayerPanel = buildAddPlayerPanel();

        // ===== Bottom panel: Actions + Outputs =====
        JPanel actionsPanel = buildActionsPanel();

        JScrollPane logScroll = new JScrollPane(logArea);
        logArea.setEditable(false);
        logArea.setBorder(new TitledBorder("Match Log"));

        JScrollPane tableScroll = new JScrollPane(tableArea);
        tableArea.setEditable(false);
        tableArea.setBorder(new TitledBorder("Standings"));

        JPanel bottomPanel = new JPanel(new BorderLayout(12, 12));
        bottomPanel.add(actionsPanel, BorderLayout.NORTH);
        bottomPanel.add(logScroll, BorderLayout.CENTER);
        bottomPanel.add(tableScroll, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(addPlayerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel buildTeamPanel(String title, JTextField nameField, JSpinner goalsSpinner, JList<String> playersList) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(8, 8));
        panel.setBorder(new TitledBorder(title));

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.add(new JLabel("Team Name:"));
        form.add(nameField);
        form.add(new JLabel("Goals:"));
        form.add(goalsSpinner);

        panel.add(form, BorderLayout.NORTH);

        playersList.setVisibleRowCount(6);
        JScrollPane listScroll = new JScrollPane(playersList);
        listScroll.setBorder(new TitledBorder("Players"));
        panel.add(listScroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildAddPlayerPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(new TitledBorder("Add Player"));

        panel.add(new JLabel("Player Name:"));
        panel.add(playerNameField);

        panel.add(new JLabel("Player Number:"));
        panel.add(playerNumberField);

        panel.add(new JLabel("Position:"));
        panel.add(playerPositionField);

        panel.add(new JLabel("Add To:"));
        panel.add(teamSelect);

        JButton addBtn = new JButton("Add Player");
        addBtn.addActionListener(this::onAddPlayer);
        panel.add(new JLabel());
        panel.add(addBtn);

        return panel;
    }

    private JPanel buildActionsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JButton playBtn = new JButton("Play Match");
        JButton saveBtn = new JButton("Save Result");
        JButton resetBtn = new JButton("Reset");

        playBtn.addActionListener(this::onPlayMatch);
        saveBtn.addActionListener(this::onSave);
        resetBtn.addActionListener(this::onReset);

        panel.add(playBtn);
        panel.add(saveBtn);
        panel.add(resetBtn);
        return panel;
    }

    private void onAddPlayer(ActionEvent e) {
        String name = playerNameField.getText().trim();
        String numberText = playerNumberField.getText().trim();
        String position = playerPositionField.getText().trim();

        if (!name.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Player name must contain letters only.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }


        if (name.isEmpty() || numberText.isEmpty() || position.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all player fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (position.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Position must contain letters (e.g., Goalkeeper, Defender).", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int number;
        try {
            number = Integer.parseInt(numberText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Player number must be an integer.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (number < 1 || number > 99) {
            JOptionPane.showMessageDialog(this, "Player number must be between 1 and 99.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Player p = new Player(name, number, position);
        if (teamSelect.getSelectedIndex() == 0) {
            if (team1Players.size() >= 11) {
                JOptionPane.showMessageDialog(this, "Team 1 already has 11 players.", "Limit Reached", JOptionPane.WARNING_MESSAGE);
                return;
            }
            team1Players.add(p);
            team1PlayersModel.addElement(formatPlayer(p));
        } else {
            if (team2Players.size() >= 11) {
                JOptionPane.showMessageDialog(this, "Team 2 already has 11 players.", "Limit Reached", JOptionPane.WARNING_MESSAGE);
                return;
            }
            team2Players.add(p);
            team2PlayersModel.addElement(formatPlayer(p));
        }



        playerNameField.setText("");
        playerNumberField.setText("");
        playerPositionField.setText("");
        playerNameField.requestFocus();
    }

    private void onPlayMatch(ActionEvent e) {
        String t1Name = team1NameField.getText().trim();
        String t2Name = team2NameField.getText().trim();

        if (!t1Name.matches("[a-zA-Z ]+") || !t2Name.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Team names must contain letters only.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (team1Players.size() < 7 || team2Players.size() < 7) {
            JOptionPane.showMessageDialog(this, "Each team must have at least 7 players to play.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }



        if (t1Name.isEmpty() || t2Name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both team names.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int g1 = (int) goals1Spinner.getValue();
        int g2 = (int) goals2Spinner.getValue();

        Team t1 = new Team(t1Name, 0);
        Team t2 = new Team(t2Name, 0);
        for (Player p : team1Players) t1.addPlayer(p);
        for (Player p : team2Players) t2.addPlayer(p);

        t1.goals = g1;
        t2.goals = g2;
        Game match = new Game(t1, t2);
        match.play();

        logArea.append(String.format("%s %d - %d %s\n", t1.name, t1.goals, t2.goals, t2.name));
        if (t1.points > t2.points) {
            logArea.append(t1.name + " won the match!\n\n");
        } else if (t2.points > t1.points) {
            logArea.append(t2.name + " won the match!\n\n");
        } else {
            logArea.append("It's a draw!\n\n");
        }

        List<Team> table = new ArrayList<>(Arrays.asList(t1, t2));
        table.sort(Comparator.comparingInt((Team tm) -> tm.points).thenComparingInt(tm -> tm.goals).reversed());

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-4s %-15s %-8s %-8s\n", "#", "Team", "Points", "Goals"));
        for (int i = 0; i < table.size(); i++) {
            Team tm = table.get(i);
            sb.append(String.format("%-4d %-15s %-8d %-8d\n", i + 1, tm.name, tm.points, tm.goals));
        }
        tableArea.setText(sb.toString());
    }

    private void onSave(ActionEvent e) {
        String t1Name = team1NameField.getText().trim();
        String t2Name = team2NameField.getText().trim();
        int g1 = (int) goals1Spinner.getValue();
        int g2 = (int) goals2Spinner.getValue();
        if (t1Name.isEmpty() || t2Name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both team names before saving.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try (FileWriter writer = new FileWriter("results.txt", true)) {

            writer.write(new java.util.Date() + " - " + t1Name + " " + g1 + " - " + g2 + " " + t2Name + "\n");



            JOptionPane.showMessageDialog(this, "Result saved to results.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving: " + ex.getMessage(), "IO Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onReset(ActionEvent e) {
        team1NameField.setText("");
        team2NameField.setText("");
        goals1Spinner.setValue(0);
        goals2Spinner.setValue(0);
        team1PlayersModel.clear();
        team2PlayersModel.clear();
        team1Players.clear();
        team2Players.clear();
        logArea.setText("");
        tableArea.setText("");
    }

    private String formatPlayer(Player p) {
        return p.name + " (#" + getSafeNumber(p) + ") - " + p.position;
    }

    private int getSafeNumber(Player p) {
        try {
            java.lang.reflect.Field f = Player.class.getDeclaredField("number");
            f.setAccessible(true);
            Object v = f.get(p);
            return (v instanceof Integer) ? (Integer) v : -1;
        } catch (Exception ignored) {
            return -1;
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(SoccerAppGUI::new);
    }
}
