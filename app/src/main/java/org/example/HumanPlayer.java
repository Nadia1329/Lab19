package org.example;
import java.util.Scanner;

public class HumanPlayer extends Player {
    private Scanner scanner;
    public HumanPlayer(char symbol, Scanner scanner) {
        super(symbol);
        this.scanner = scanner;
    }

    @Override
    public int getMove(Board board) {
        System.out.print("Player " + symbol + ", what is your move? ");
        String input = scanner.nextLine().trim();
        if (!input.matches("\\d+")) {
            return -1;
        }
        return Integer.parseInt(input);
    }
}
