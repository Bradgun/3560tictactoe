package tictactoe;

//main function
public class ConsoleApp {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();

        Player playerX = new HumanPlayer(Mark.X, view);
        Player playerO = new RandomAIPlayer(Mark.O);

        Game game = new Game(playerX, playerO, view);
        game.play();
    }
}
