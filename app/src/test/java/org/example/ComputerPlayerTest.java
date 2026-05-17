package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ComputerPlayerTest {
    @Test public void testComputerChoosesValidMove() {
        Board board = new Board();
        ComputerPlayer cpu = new ComputerPlayer('X');
        int move = cpu.getMove(board);
        assertTrue(move >= 1 && move <= 9, "Computer should coose move between 1-9");

    }
    @Test public void testComputerAvoidsOccupiedSpaces() {
        Board board = new Board();
        ComputerPlayer cpu = new ComputerPlayer('X');
        board.placeMark(1, 'X');
        board.placeMark(5, 'O');
        board.placeMark(9, 'X');
        int move = cpu.getMove(board);
        assertNotEquals(1, move, "computer must not choose occupied space");
        assertNotEquals(5, move, "computer must not choose occupied space");
        assertNotEquals(5, move, "computer must not choose occupied space");
    }
    @Test public void testComputerBlockOpponentWin() {
        Board board = new Board();
        ComputerPlayer cpu = new ComputerPlayer('X');
        board.placeMark(1, 'O');
        board.placeMark(4, 'O');
        int move = cpu.getMove(board);
        assertEquals(7, move, "Computer should block opponents winning Move at position 7");
    }
    @Test public void testComputerTakeWinningMOve() {
        Board board = new Board();
        ComputerPlayer cpu = new ComputerPlayer('X');
        board.placeMark(1, 'X');
        board.placeMark(2, 'X');
        int move = cpu.getMove(board);
        assertEquals(3, move, "Computer should tkae winning move at the position 3");
    }
}
