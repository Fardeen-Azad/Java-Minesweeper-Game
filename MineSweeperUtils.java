import java.util.Random;

public class MineSweeperUtils {


    public static void placeMines(Cell[][] cells, int numberOfMines, Cell firstCell) {

        Random random = new Random();

        int placedMines = 0;

        int firstRow = firstCell.getRowIndex();
        int firstColumn = firstCell.getColumnIndex();


        while (placedMines < numberOfMines) {


            int row = random.nextInt(cells.length);

            int column = random.nextInt(cells[0].length);


            Cell cell = cells[row][column];


            if (cell != firstCell &&
                    !cell.isMine() &&
                    !isAdjacent(row, column, firstRow, firstColumn)) {


                cell.setMine(true);

                placedMines++;

            }

        }

    }


    // True if (row, column) is the same cell as (centerRow, centerColumn)
    // or one of its 8 neighbors -- used to keep the first click's
    // surrounding area mine-free so it's guaranteed to cascade open.
    private static boolean isAdjacent(
            int row,
            int column,
            int centerRow,
            int centerColumn
    ) {

        return Math.abs(row - centerRow) <= 1 &&
                Math.abs(column - centerColumn) <= 1;

    }



    public static void calculateNumbers(Cell[][] cells) {


        for (int row = 0; row < cells.length; row++) {


            for (int column = 0; column < cells[0].length; column++) {


                Cell cell = cells[row][column];


                if (!cell.isMine()) {

                    int mines = countNearbyMines(
                            cells,
                            row,
                            column
                    );


                    cell.setNeighboringMines(mines);

                }

            }

        }

    }



    private static int countNearbyMines(
            Cell[][] cells,
            int row,
            int column
    ) {


        int mineCount = 0;


        for (int rowOffset = -1; rowOffset <= 1; rowOffset++) {


            for (int columnOffset = -1; columnOffset <= 1; columnOffset++) {


                int newRow = row + rowOffset;

                int newColumn = column + columnOffset;



                if (isValidPosition(
                        cells,
                        newRow,
                        newColumn
                )) {


                    if (cells[newRow][newColumn].isMine()) {

                        mineCount++;

                    }

                }
            }
        }


        return mineCount;
    }



    private static boolean isValidPosition(
            Cell[][] cells,
            int row,
            int column
    ) {


        return row >= 0 &&
                row < cells.length &&
                column >= 0 &&
                column < cells[0].length;
    }

}