package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RookTest {

    @Test
    void rookOnEmptyBoardSlidesAlongRankAndFile() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Rook(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertEquals(14, moves.size());
        assertTrue(moves.contains(Position.fromAlgebraic("d1")));
        assertTrue(moves.contains(Position.fromAlgebraic("d8")));
        assertTrue(moves.contains(Position.fromAlgebraic("a4")));
        assertTrue(moves.contains(Position.fromAlgebraic("h4")));
    }

    @Test
    void rookStopsBeforeOwnPieceAndCanCaptureOpponentPiece() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Rook(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("d6"), new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("f4"), new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("d5")));
        assertFalse(moves.contains(Position.fromAlgebraic("d6")));
        assertFalse(moves.contains(Position.fromAlgebraic("d7")));
        assertTrue(moves.contains(Position.fromAlgebraic("e4")));
        assertTrue(moves.contains(Position.fromAlgebraic("f4")));
        assertFalse(moves.contains(Position.fromAlgebraic("g4")));
    }
}
