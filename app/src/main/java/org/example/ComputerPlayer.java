package org.example;
import java.util.*;

public class ComputerPlayer extends Player {
    private Random rand = new Random();
    public ComputerPlayer(char symbol) {
        public ComputerPlayer(char symbol) {
            super(symbol);
        }
        @Override public int getMove(Board board) {
            List<Integer> available = getAvailableMoves(board);
            if (countMarked(board) == 0) {
                int[] corners = {1, 3, 7, 9};
                return corners[rand.nextInt(4)];

            }
        }
    }
    
}
