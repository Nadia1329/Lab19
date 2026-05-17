package org.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GameLog log = new GameLog();

        System.out.println("Welcome to Tic-Tac-Toe!");

        boolean playAgain = true;

        while (playAgain) {

            int mode = 0;
            while (mode < 1 || mode > 3) {
                System.out.println();
                System.out.println("What kind of game would you like to play?");
                System.out.println("1. Human vs Human");
                System.out.println("2. Human vs Computer");
                System.out.println("3. Computer vs Human");
                System.out.print("Enter your selection: ");

                String choice = scanner.nextLine().trim();
                if (choice.matches("\\d+")) {
                    mode = Integer.parseInt(choice);
                }
                if (mode < 1 || mode > 3) {
                    System.out.println("Invalid selection. Try again.");
                }
            }
            char humanSymbol = 'X';
            char computerSymbol = 'O';

            if (mode == 2 || mode == 3) {

                System.out.println();

                // If computer goes first, computer MUST be X
                if (mode == 3) {
                    computerSymbol = 'X';
                    humanSymbol = 'O';
                    System.out.println("Computer will go first and must be X.");
                } else {
                    boolean valid = false;
                    while (!valid) {
                        System.out.print("Choose your symbol (X/O): ");
                        String sym = scanner.nextLine().trim().toUpperCase();

                        if (sym.equals("X")) {
                            humanSymbol = 'X';
                            computerSymbol = 'O';
                            valid = true;
                           } else if (sym.equals("O")) {
                            humanSymbol = 'O';
                            computerSymbol = 'X';
                            valid = true;
                            } else {
                            System.out.println("Invalid choice. Enter X or O.");
                         }
                     }
                 }
              }
            Player playerX;
            Player playerO;
            if (mode == 1) {
                // Human vs Human
                playerX = new HumanPlayer('X', scanner);
                playerO = new HumanPlayer('O', scanner);
               } else if (mode == 2) {
                // Human vs Computer
                if (humanSymbol == 'X') {
                    playerX = new HumanPlayer('X', scanner);
                    playerO = new ComputerPlayer('O');
                } else {
                    playerX = new ComputerPlayer('X');
                    playerO = new HumanPlayer('O', scanner);
                }

            } else {
                // Computer vs Human (computer ALWAYS X)
                playerX = new ComputerPlayer('X');
                playerO = new HumanPlayer('O', scanner);
            }

            Game game = new Game();
            game.reset('X'); // X always starts

            game.getBoard().printBoard();

            while (!game.isGameOver()) {

                char current = game.getCurrentPlayer();
                Player activePlayer = (current == 'X') ? playerX : playerO;

                int move = activePlayer.getMove(game.getBoard());

                if (move < 1 || move > 9) {
                    System.out.println("That is not a valid move! Try again.");
                    continue;
                }
                if (activePlayer instanceof ComputerPlayer) {
                    System.out.println("Computer chooses: " + move);
                }

                if (!game.getBoard().placeMark(move, current)) {
                    System.out.println("That is not a valid move! Try again.");
                    continue;
                }

                game.getBoard().printBoard();

                if (!game.isGameOver()) {
                    game.switchPlayer();
                }
            }
            char winner = game.getBoard().getWinner();
            log.recordResult(winner);

            if (winner == 'X' || winner == 'O') {
                System.out.println("Player " + winner + " wins!");
            } else {
                System.out.println("The game is a draw!");
            }

            System.out.println();
            System.out.println("The current log is:\n");
            log.printLog();

            playAgain = askPlayAgain(scanner);
        }
        System.out.println();
        log.saveToFile();
        System.out.println("Goodbye!");
        scanner.close();
    }

    private static boolean askPlayAgain(Scanner scanner) {
        while (true) {
            System.out.print("Play Again (yes/no)? ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("yes") || answer.equals("y")) {
                System.out.println();
                return true;
            } else if (answer.equals("no") || answer.equals("n")) {
                return false;
            } else {
                System.out.println("That is not a valid entry!");
            }
        }
    }
}
