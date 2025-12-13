package tictactoe;

public enum Mark {
    X,
    O,
    EMPTY;

    @Override
    public String toString() {
        if (this == EMPTY) return " ";
        return name();
    }
}
