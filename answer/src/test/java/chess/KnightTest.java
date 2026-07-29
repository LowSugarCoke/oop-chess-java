package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KnightTest {

    @Test
    void knightInCenterOfEmptyBoardHasEightMoves() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Knight(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(8, moves.size());
        assertTrue(moves.contains(Position.fromAlgebraic("b3")));
        assertTrue(moves.contains(Position.fromAlgebraic("f5")));
    }

    @Test
    void knightCannotLandOnOwnPieceButCanCaptureOpponent() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Knight(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("b3"), new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("f5"), new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertFalse(moves.contains(Position.fromAlgebraic("b3")));
        assertTrue(moves.contains(Position.fromAlgebraic("f5")));
        assertEquals(7, moves.size());
    }

    @Test
    void knightInCornerHasOnlyTwoMoves() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("a1");
        board.placePiece(start, new Knight(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(2, moves.size());
        assertTrue(moves.contains(Position.fromAlgebraic("b3")));
        assertTrue(moves.contains(Position.fromAlgebraic("c2")));
    }
}
