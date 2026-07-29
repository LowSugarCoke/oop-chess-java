package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QueenTest {

    @Test
    void queenOnEmptyBoardCombinesRookAndBishopMoves() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Queen(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(27, moves.size());
        assertTrue(moves.contains(Position.fromAlgebraic("d8")));
        assertTrue(moves.contains(Position.fromAlgebraic("a4")));
        assertTrue(moves.contains(Position.fromAlgebraic("a1")));
        assertTrue(moves.contains(Position.fromAlgebraic("h8")));
    }

    @Test
    void queenIsBlockedByOwnPieceInEveryDirection() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Queen(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("d5"), new Pawn(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertFalse(moves.contains(Position.fromAlgebraic("d5")));
        assertFalse(moves.contains(Position.fromAlgebraic("d6")));
        assertTrue(moves.contains(Position.fromAlgebraic("d1")));
        assertTrue(moves.contains(Position.fromAlgebraic("a1")));
        assertEquals(23, moves.size());
    }
}
