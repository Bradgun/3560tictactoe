package tictactoe;

public enum Mark {
    X,
    O,
    EMPTY;

    @Overridepublic String toString() {
        if (this == EMPTY) return " ";
        return name();
    }
}
