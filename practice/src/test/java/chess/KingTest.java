package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class KingTest {

    @Test
    void kingInCenterOfEmptyBoardHasEightMoves() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new King(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(8, moves.size());
        assertTrue(moves.contains(Position.fromAlgebraic("d5")));
        assertTrue(moves.contains(Position.fromAlgebraic("c3")));
    }

    @Test
    void kingCannotMoveOntoOwnPieceButCanCaptureOpponent() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new King(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("d5"), new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("c3"), new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertFalse(moves.contains(Position.fromAlgebraic("d5")));
        assertTrue(moves.contains(Position.fromAlgebraic("c3")));
        assertEquals(7, moves.size());
    }

    @Test
    void kingInCornerHasOnlyThreeMoves() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("a1");
        board.placePiece(start, new King(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(3, moves.size());
    }
}
