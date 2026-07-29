package chess;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PawnTest {

    @Test
    void whitePawnOnStartingRowCanMoveOneOrTwoSquares() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("e2");
        board.placePiece(start, new Pawn(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("e3")));
        assertTrue(moves.contains(Position.fromAlgebraic("e4")));
        assertEquals(2, moves.size());
    }

    @Test
    void whitePawnNotOnStartingRowCanOnlyMoveOneSquare() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("e4");
        board.placePiece(start, new Pawn(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("e5")));
        assertFalse(moves.contains(Position.fromAlgebraic("e6")));
    }

    @Test
    void pawnCannotMoveForwardThroughBlockingPieceButCanStillCaptureDiagonally() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("e2");
        board.placePiece(start, new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("e3"), new Pawn(Color.BLACK));
        board.placePiece(Position.fromAlgebraic("d3"), new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertFalse(moves.contains(Position.fromAlgebraic("e3")));
        assertFalse(moves.contains(Position.fromAlgebraic("e4")));
        assertTrue(moves.contains(Position.fromAlgebraic("d3")));
        assertEquals(1, moves.size());
    }

    @Test
    void pawnCanCaptureDiagonallyButNotOwnColor() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("e4");
        board.placePiece(start, new Pawn(Color.WHITE));
        board.placePiece(Position.fromAlgebraic("d5"), new Pawn(Color.BLACK));
        board.placePiece(Position.fromAlgebraic("f5"), new Pawn(Color.WHITE));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("d5")));
        assertFalse(moves.contains(Position.fromAlgebraic("f5")));
    }

    @Test
    void blackPawnMovesDownwardTheBoard() {
        Board board = new Board(false);
        Position start = Position.fromAlgebraic("e7");
        board.placePiece(start, new Pawn(Color.BLACK));

        List<Position> moves = board.getPiece(start).getPossibleMoves(board, start);

        assertTrue(moves.contains(Position.fromAlgebraic("e6")));
        assertTrue(moves.contains(Position.fromAlgebraic("e5")));
    }
}
