import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;

public class Cell extends JButton {


    private final int row;
    private final int column;

    private boolean mine;
    private boolean revealed;
    private boolean flagged;

    private int neighboringMines;



    public Cell(int row, int column) {

        this.row = row;
        this.column = column;

        mine = false;
        revealed = false;
        flagged = false;

        neighboringMines = 0;


        setFocusable(false);

        setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        setForeground(Color.BLACK);

        setMargin(new java.awt.Insets(0, 0, 0, 0));

        setBackground(Color.LIGHT_GRAY);

    }



    public void reveal() {

        revealed = true;

        setBackground(Color.WHITE);


        if (mine) {

            setText("*");

            setForeground(Color.RED);

        } else {

            setText(neighboringMines == 0 ? "" : String.valueOf(neighboringMines));

            setForeground(Color.BLACK);

        }


    }



    public void toggleFlag() {

        if (revealed) {

            return;

        }


        flagged = !flagged;


        if (flagged) {

            setText("F");

            setForeground(Color.RED);

        } else {

            setText("");

            setForeground(Color.BLACK);

        }

    }



    // Used only when the game ends (win or loss) to visually reveal a mine
    // without marking it "revealed" for gameplay purposes -- GameBoard
    // guards further clicks with its own gameOver flag, so this stays simple.
    public void showMine() {

        if (mine) {

            setText("*");

            setForeground(Color.RED);

            setBackground(Color.WHITE);

        }

    }



    public int getRowIndex() {

        return row;

    }



    public int getColumnIndex() {

        return column;

    }



    public boolean isMine() {

        return mine;

    }



    public void setMine(boolean mine) {

        this.mine = mine;

    }



    public boolean isRevealed() {

        return revealed;

    }



    public void setRevealed(boolean revealed) {

        this.revealed = revealed;

    }



    public boolean isFlagged() {

        return flagged;

    }



    public void setFlagged(boolean flagged) {

        this.flagged = flagged;

    }



    public int getNeighboringMines() {

        return neighboringMines;

    }



    public void setNeighboringMines(int neighboringMines) {

        this.neighboringMines = neighboringMines;

    }

}