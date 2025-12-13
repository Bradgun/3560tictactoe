package tictactoe;

public class Board {

    //3x3 board
    private static final int size = 3;
    private final Mark[][] grid;

    public Board() {
        grid = new Mark[size][size];
        reset();
    }

    //clear board
    public void reset() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = Mark.EMPTY;
            }
        }
    }

    //tictactoe.Move attempts
    //returns false if it's not within the borders of the grid, or if there is already a mark on the spot
    public boolean place(Move move) {
        int r = move.getRow();
        int c = move.getCol();

        if (!legalMove(r,c)) {
            return false;
        }

        if (grid[r][c] != Mark.EMPTY) {
            return false;
        }

        grid[r][c] = move.getMark();
        return true;
    }

    private boolean legalMove(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }

    //returns winner or empty if there is no winner yet
    public Mark getWinner() {

        //checks rows
        for (int r = 0; r < size; r++) {
            if (grid[r][0] != Mark.EMPTY && grid[r][0] == grid[r][1] && grid [r][1] == grid[r][2]) {
                return grid[r][0];
            }
        }

        //checks columns
        for (int c = 0; c < size; c++) {
            if (grid[c][0] != Mark.EMPTY && grid[0][c] == grid[1][c] && grid [1][c] == grid[2][c]) {
                return grid[0][c];
            }
        }

        //checks diagonals
        if (grid[0][0] != Mark.EMPTY && grid[0][0] == grid[1][1] && grid [1][1] == grid[2][2]) {
            return grid[0][0];
        }

        if (grid[0][2] != Mark.EMPTY && grid[0][2] == grid[1][1] && grid [1][1] == grid[2][0]) {
            return grid[0][2];
        }

        return Mark.EMPTY;
    }

    //if all tiles are marked
    public boolean isFull() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public Mark getMarkAt(int row, int col) {
        if (!legalMove(row, col)) {
            throw new IllegalArgumentException("Please select a tile in the grids");
        }
        return grid[row][col];
    }
}
