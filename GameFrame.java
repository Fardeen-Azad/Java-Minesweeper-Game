import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private JLabel mineLabel;

    private JLabel timerLabel;

    private JButton restartButton;

    private GameBoard gamePanel;

    private Difficulty difficulty;

    private GameTimer timer;


    public GameFrame(Difficulty startingDifficulty) {

        difficulty = startingDifficulty;

        timer = new GameTimer(() -> {

            timerLabel.setText(
                    "Time: " + timer.getSeconds()
            );

        });

        setTitle("Java Minesweeper");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        createComponents();
        createMenuBar();

        setLocationRelativeTo(null);
        setVisible(true);
    }


    private void createComponents() {

        setLayout(new BorderLayout());


        JPanel topPanel = new JPanel(new BorderLayout());


        mineLabel = new JLabel("Mines: " + difficulty.getMines());
        mineLabel.setFont(new Font("Arial", Font.BOLD, 14));


        timerLabel = new JLabel("Time: 0");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));


        restartButton = new JButton("Restart");

        restartButton.addActionListener(e -> restartGame());


        topPanel.add(mineLabel, BorderLayout.WEST);
        topPanel.add(restartButton, BorderLayout.CENTER);
        topPanel.add(timerLabel, BorderLayout.EAST);


        add(topPanel, BorderLayout.NORTH);


        gamePanel = new GameBoard(
                difficulty,
                this
        );

        applyBoardSize();


        gamePanel.setBorder(
                BorderFactory.createLineBorder(Color.BLACK)
        );


        add(gamePanel, BorderLayout.CENTER);


        pack();
    }


    private void createMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu gameMenu = new JMenu("Game");


        JMenuItem easy = new JMenuItem("Easy");
        JMenuItem medium = new JMenuItem("Medium");
        JMenuItem hard = new JMenuItem("Hard");


        easy.addActionListener(e -> changeDifficulty(Difficulty.EASY));

        medium.addActionListener(e -> changeDifficulty(Difficulty.MEDIUM));

        hard.addActionListener(e -> changeDifficulty(Difficulty.HARD));


        gameMenu.add(easy);
        gameMenu.add(medium);
        gameMenu.add(hard);


        menuBar.add(gameMenu);


        setJMenuBar(menuBar);
    }


    private void changeDifficulty(Difficulty newDifficulty) {

        difficulty = newDifficulty;

        restartGame();
    }


    private void restartGame() {

        mineLabel.setText(
                "Mines: " + difficulty.getMines()
        );

        resetTimer();

        timerLabel.setText("Time: 0");


        gamePanel.resetBoard(difficulty);

        applyBoardSize();


        pack();
        setLocationRelativeTo(null);
    }


    // Keeps the board panel's preferred size in sync with the current
    // difficulty so pack() sizes the window correctly after a difficulty
    // change, not just on initial construction.
    private void applyBoardSize() {

        gamePanel.setPreferredSize(
                new Dimension(
                        difficulty.getColumns() * 35,
                        difficulty.getRows() * 35
                )
        );

    }


    public void startTimer() {

        timer.start();

    }



    public void stopTimer() {

        timer.stop();

    }



    public void resetTimer() {

        timer.reset();

        timerLabel.setText("Time: 0");

    }


    // Called by GameBoard whenever a flag is placed or removed, so the
    // label always shows how many mines are still unflagged.
    public void updateFlagCount(int flagsPlaced) {

        mineLabel.setText(
                "Mines: " + (difficulty.getMines() - flagsPlaced)
        );

    }

}