package tictactoe;

public abstract class Player {
    protected final Mark mark;
    public Player(Mark mark) {
        if (mark == null || mark == Mark.EMPTY) {
            throw new IllegalArgumentException("Invalid mark");
        }
        this.mark = mark;
    }

    public Mark getMark() {
        return mark;
    }

    //each player has to make a move
    public abstract Move nextMove(Board board);
}
