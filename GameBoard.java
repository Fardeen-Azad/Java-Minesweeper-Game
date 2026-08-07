import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class GameBoard extends JPanel {


    private Cell[][] cells;

    private Difficulty difficulty;

    private boolean firstClick;

    private boolean gameOver;

    private int flagsPlaced;

    private GameFrame frame;



    public GameBoard(
            Difficulty difficulty,
            GameFrame frame
    ) {

        this.difficulty = difficulty;

        this.frame = frame;

        firstClick = true;

        gameOver = false;

        flagsPlaced = 0;

        createBoard();

    }




    private void createBoard() {


        int rows = difficulty.getRows();

        int columns = difficulty.getColumns();



        cells = new Cell[rows][columns];



        setLayout(
                new GridLayout(rows, columns)
        );



        for (int row = 0; row < rows; row++) {


            for (int column = 0; column < columns; column++) {



                Cell cell = new Cell(row, column);



                cell.addMouseListener(new MouseAdapter() {


                    @Override
                    public void mousePressed(MouseEvent e) {


                        if (gameOver) {

                            return;

                        }


                        int modifiers = e.getModifiersEx();

                        boolean leftDown = (modifiers & MouseEvent.BUTTON1_DOWN_MASK) != 0;

                        boolean rightDown = (modifiers & MouseEvent.BUTTON3_DOWN_MASK) != 0;


                        if (leftDown && rightDown) {


                            handleChord(cell);


                        }


                        else if (SwingUtilities.isLeftMouseButton(e)) {


                            handleClick(cell);


                        }


                        else if (SwingUtilities.isRightMouseButton(e)) {


                            if (!cell.isRevealed()) {


                                cell.toggleFlag();



                                if (cell.isFlagged()) {

                                    flagsPlaced++;

                                } else {

                                    flagsPlaced--;

                                }


                                if (frame != null) {

                                    frame.updateFlagCount(flagsPlaced);

                                }

                            }

                        }


                    }


                });



                cells[row][column] = cell;

                add(cell);


            }

        }


    }




    public Cell[][] getCells() {

        return cells;

    }





    public Difficulty getDifficulty() {

        return difficulty;

    }





    public void resetBoard(Difficulty newDifficulty) {


        difficulty = newDifficulty;


        firstClick = true;


        gameOver = false;


        flagsPlaced = 0;


        if (frame != null) {

            frame.updateFlagCount(flagsPlaced);

        }


        removeAll();


        createBoard();


        revalidate();


        repaint();


    }






    private void handleClick(Cell cell) {



        if (cell.isRevealed() || cell.isFlagged()) {


            return;

        }




        if (firstClick) {



            MineSweeperUtils.placeMines(
                    cells,
                    difficulty.getMines(),
                    cell
            );



            MineSweeperUtils.calculateNumbers(cells);



            firstClick = false;



            if (frame != null) {

                frame.startTimer();

            }


        }





        if (cell.isMine()) {



            gameOver = true;



            revealAllMines();



            if (frame != null) {

                frame.stopTimer();

            }



            JOptionPane.showMessageDialog(
                    this,
                    "Game Over!"
            );



            return;


        }





        revealCell(cell);





        if (checkWin()) {



            gameOver = true;



            JOptionPane.showMessageDialog(
                    this,
                    "You Win!"
            );



            revealAllMines();



            if (frame != null) {

                frame.stopTimer();

            }


        }


    }



    // Chording: pressing left+right together on an already-revealed
    // numbered cell reveals its unflagged neighbors, but only if the
    // number of flagged neighbors matches the cell's number. If a flag
    // was placed incorrectly, this can still trigger a loss.
    private void handleChord(Cell cell) {


        if (!cell.isRevealed() || cell.isMine()) {

            return;

        }


        int row = cell.getRowIndex();

        int column = cell.getColumnIndex();


        int flaggedNeighbors = 0;


        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {

            for (int columnOffset = -1; columnOffset <= 1; columnOffset++) {

                int newRow = row + rowOffset;

                int newColumn = column + columnOffset;

                if (isValidPosition(newRow, newColumn) &&
                        cells[newRow][newColumn].isFlagged()) {

                    flaggedNeighbors++;

                }

            }

        }


        if (flaggedNeighbors != cell.getNeighboringMines()) {

            return;

        }


        boolean hitMine = false;


        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {

            for (int columnOffset = -1; columnOffset <= 1; columnOffset++) {

                int newRow = row + rowOffset;

                int newColumn = column + columnOffset;

                if (isValidPosition(newRow, newColumn)) {

                    Cell neighbor = cells[newRow][newColumn];

                    if (!neighbor.isFlagged() && !neighbor.isRevealed()) {

                        if (neighbor.isMine()) {

                            hitMine = true;

                        } else {

                            revealCell(neighbor);

                        }

                    }

                }

            }

        }


        if (hitMine) {


            gameOver = true;


            revealAllMines();


            if (frame != null) {

                frame.stopTimer();

            }


            JOptionPane.showMessageDialog(
                    this,
                    "Game Over!"
            );


            return;


        }


        if (checkWin()) {


            gameOver = true;


            JOptionPane.showMessageDialog(
                    this,
                    "You Win!"
            );


            revealAllMines();


            if (frame != null) {

                frame.stopTimer();

            }


        }


    }






    private void revealCell(Cell cell) {



        if (cell.isRevealed()) {


            return;


        }




        cell.reveal();





        if (cell.getNeighboringMines() == 0) {



            int row = cell.getRowIndex();


            int column = cell.getColumnIndex();





            for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {



                for (int columnOffset = -1; columnOffset <= 1; columnOffset++) {




                    int newRow = row + rowOffset;


                    int newColumn = column + columnOffset;





                    if (isValidPosition(newRow, newColumn)) {



                        Cell neighbor = cells[newRow][newColumn];




                        if (!neighbor.isMine() && !neighbor.isFlagged()) {



                            revealCell(neighbor);



                        }


                    }


                }


            }


        }


    }






    private boolean isValidPosition(
            int row,
            int column
    ) {



        return row >= 0 &&
                row < cells.length &&
                column >= 0 &&
                column < cells[0].length;


    }







    private void revealAllMines() {



        for (int row = 0; row < cells.length; row++) {



            for (int column = 0; column < cells[0].length; column++) {



                if (cells[row][column].isMine()) {

                    cells[row][column].showMine();

                }



            }


        }


    }







    private boolean checkWin() {



        for (int row = 0; row < cells.length; row++) {



            for (int column = 0; column < cells[0].length; column++) {



                Cell cell = cells[row][column];



                if (!cell.isMine() && !cell.isRevealed()) {



                    return false;



                }


            }


        }



        return true;


    }


}