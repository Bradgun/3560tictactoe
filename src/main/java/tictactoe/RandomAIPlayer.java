package tictactoe;
import java.util.Random;

public class RandomAIPlayer extends Player {
    private final Random randomNumber;

    public RandomAIPlayer(Mark mark) {
        super(mark);
        this.randomNumber = new Random();
    }

    @Override
    public Move nextMove(Board board) {

        while (true) {
            int row = randomNumber.nextInt(3);
            int col = randomNumber.nextInt(3);

            Move move = new Move(row, col, mark);

            if (board.place(move)) {
                return move;
            }
        }
    }
}
