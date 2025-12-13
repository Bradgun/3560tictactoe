package tictactoe;//asks ConsolView for input safety

public class HumanPlayer extends Player {
    private final ConsoleView view;

    public HumanPlayer(Mark mark, ConsoleView view) {
        super(mark);
        this.view = view;
    }

    @Override
    public Move nextMove(Board board) {
        while (true) {
            int row = view.askRow();
            int col = view.askColumn();

            Move move = new Move(row, col, mark);

            if (board.place(move)) {
                return move;
            }

            view.showMessage("Invalid move, try again.");
        }
    }
}
