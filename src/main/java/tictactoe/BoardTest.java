package tictactoe;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BoardTest {

    @Test
    void rowWinDetected() {
        Board b = new Board();
        b.place(new Move(0,0, Mark.X));
        b.place(new Move(0,1, Mark.X));
        b.place(new Move(0, 2, Mark.X));

        assertEquals(Mark.X, b.getWinner());
    }

    @Test
    void detectsDiagonalWinner() {
        Board b = new Board();
        b.place(new Move(0, 0, Mark.O));
        b.place(new Move(1, 1, Mark.O));
        b.place(new Move(2, 2, Mark.O));
        assertEquals(Mark.O, b.getWinner());
    }

    @Test
    void TieGame() {
        Board b = new Board();

        b.place(new Move(0,0, Mark.X));
        b.place(new Move(0,1, Mark.X));
        b.place(new Move(0,2, Mark.X));
        b.place(new Move(1,0, Mark.X));
        b.place(new Move(1,1, Mark.X));
        b.place(new Move(1,2, Mark.X));
        b.place(new Move(2,0, Mark.X));
        b.place(new Move(2,1, Mark.X));
        b.place(new Move(2,2, Mark.X));
        assertEquals(Mark.O, b.getWinner());
    }
}
