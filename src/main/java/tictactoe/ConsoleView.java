package tictactoe;

import java.util.Scanner;

//Handles all console input and output

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    public int askRow() {
        System.out.print("Enter your row number from 0-2: ");
        return readInt();
    }

    public int askColumn() {
        System.out.print("Enter your column number from 0-2: ");
        return readInt();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void displayBoard(Board board) {
        System.out.println();
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(" " + board.getMarkAt(r, c) + " ");
                if (c < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (r < 2) {
                System.out.println("=---=---=---=");
            }
        }
        System.out.println();
    }

    //reads user input, input has to be valid integer
    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Please enter a valid integer from 0-2: ");
        }
        return scanner.nextInt();
    }

}
