package tictactoe;

//game flow
public class Game {
    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private final ConsoleView view;

    public Game(Player playerX, Player playerO, ConsoleView view) {
        this.board = new Board();
        this.playerO = playerO;
        this.playerX = playerX;
        this.view = view;
    }

    public void play() {
        Player activePlayer = playerX;

        view.showMessage("tictactoe.Game has started.");
        view.displayBoard(board);

        //main game loop
        while (true) {
            view.showMessage("tictactoe.Player's turn: " + activePlayer.getMark());

            activePlayer.nextMove(board);
            view.displayBoard(board);

            Mark winner = board.getWinner();
            if (winner != Mark.EMPTY) {
                view.showMessage("Winner! " + winner);
                break;
            }
            if (board.isFull()) {
                view.showMessage("Draw!");
                break;
            }

            //switch player turns
            if (activePlayer == playerX) {
                activePlayer = playerO;
            }
            else {
                activePlayer = playerX;
            }
        }
    }
}
