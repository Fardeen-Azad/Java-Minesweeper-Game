import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Difficulty selectedDifficulty = promptForDifficulty();

                new GameFrame(selectedDifficulty);

        });

    }


    private static Difficulty promptForDifficulty() {

        String[] options = {"Easy", "Medium", "Hard"};

        int choice = JOptionPane.showOptionDialog(
                null,
                "Choose a difficulty to start:",
                "Java Minesweeper",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 1:
                return Difficulty.MEDIUM;

            case 2:
                return Difficulty.HARD;

            default:
                // Covers "Easy" (index 0) and the dialog being closed
                // without a selection (choice == -1).
                return Difficulty.EASY;

        }

    }

}