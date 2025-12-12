package tictactoe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomAIPlayer extends Player {
    private final Random randomNumber;

    public RandomAIPlayer(Mark mark) {
        super(mark);
        this.randomNumber = new Random();
    }

    @Override
    public Move nextMove(Board board) {

        //stores all empty cells
        List<int[]> unMarked = new ArrayList<>();

        //look for unmarked cells
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board.getMarkAt(row, col) == Mark.EMPTY) {
                    unMarked.add(new int[]{row,col});
                }
            }
        }

        //pick a random empty cell
        int[] choice = unMarked.get(randomNumber.nextInt(unMarked.size()));
        int row = choice[0];
        int col = choice[1];

        return new Move(row, col, mark);
    }
}
