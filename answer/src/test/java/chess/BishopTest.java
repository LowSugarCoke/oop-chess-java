package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BishopTest {

    @Test
    void bishopOnEmptyBoardSlidesAlongAllFourDiagonals() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Bishop(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("a1")));
        assertTrue(moves.contains(Position.fromAlgebraic("h8")));
        assertTrue(moves.contains(Position.fromAlgebraic("a7")));
        assertTrue(moves.contains(Position.fromAlgebraic("g1")));
        assertEquals(13, moves.size());
    }

    @Test
    void bishopStopsBeforeOwnPieceAndCanCaptureOpponentPiece() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("d4");
        board.placePiece(start, new Bishop(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("f6"), new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("b6"), new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertFalse(moves.contains(Position.fromAlgebraic("f6")));
        assertFalse(moves.contains(Position.fromAlgebraic("g7")));
        assertTrue(moves.contains(Position.fromAlgebraic("e5")));
        assertTrue(moves.contains(Position.fromAlgebraic("b6")));
        assertFalse(moves.contains(Position.fromAlgebraic("a7")));
    }
}
