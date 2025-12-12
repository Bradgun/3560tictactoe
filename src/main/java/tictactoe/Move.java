package tictactoe;//Place a mark at (row, col)

public class Move {
    private final int row;
    private final int col;
    private final Mark mark;

    public Move(int row, int col, Mark mark) {
        if (row < 0 || col < 0) {
            throw new IllegalArgumentException("row/col must be greater than 0");
        }
        if (mark == null) {
            throw new IllegalArgumentException("mark can't be null");
        }
        if (mark == Mark.EMPTY) {
            throw new IllegalArgumentException("tictactoe.Mark can't be EMPTY");
        }

        this.row = row;
        this.col = col;
        this.mark = mark;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Mark getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return "tictactoe.Move row =" + row + ", col =" + col + ", mark = " + mark;
        }


}
