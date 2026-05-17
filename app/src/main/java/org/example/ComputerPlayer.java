package org.example;

import java.util.*;

public class ComputerPlayer extends Player {

    private Random rand = new Random();

    public ComputerPlayer(char symbol) {
        super(symbol);
    }

    @Override
    public int getMove(Board board) {
        char[] cells = board.getCells();

        // 1. First move -> choose a corner
        if (countMarked(cells) == 0) {
            int[] corners = {1, 3, 7, 9};
            return corners[rand.nextInt(4)];
        }

        // 2. Second move -> choose center if open
        if (countMarked(cells) == 1 && cells[4] != 'X' && cells[4] != 'O') {
            return 5;
        }

        // 3. Win if possible
        int winMove = findWinningMove(board, symbol);
        if (winMove != -1) return winMove;

        // 4. Block opponent
        char opponent = (symbol == 'X') ? 'O' : 'X';
        int blockMove = findWinningMove(board, opponent);
        if (blockMove != -1) return blockMove;

        // 5. Random available move
        List<Integer> available = getAvailableMoves(cells);
        return available.get(rand.nextInt(available.size()));
    }

    private int countMarked(char[] cells) {
        int count = 0;
        for (char c : cells) {
            if (c == 'X' || c == 'O') count++;
        }
        return count;
    }

    private List<Integer> getAvailableMoves(char[] cells) {
        List<Integer> moves = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            if (cells[i] != 'X' && cells[i] != 'O') {
                moves.add(i + 1);
            }
        }
        return moves;
    }

    private int findWinningMove(Board board, char mark) {
        for (int i = 1; i <= 9; i++) {
            Board copy = copyBoard(board);
            if (copy.placeMark(i, mark) && copy.getWinner() == mark) {
                return i;
            }
        }
        return -1;
    }

    private Board copyBoard(Board original) {
        Board copy = new Board();
        char[] orig = original.getCells();
        char[] dest = copy.getCells();
        for (int i = 0; i < 9; i++) {
            dest[i] = orig[i];
        }
        return copy;
    }
}
