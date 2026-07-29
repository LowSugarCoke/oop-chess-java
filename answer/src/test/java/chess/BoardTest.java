package chess;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    void movePieceRelocatesPieceAndClearsSource() {
        Board board = new Board(false);
        Position from = Position.fromAlgebraic("e2");
        Position to = Position.fromAlgebraic("e4");
        board.placePiece(from, new Pawn(Color.WHITE));

        MoveResult result = board.movePiece(from, to, Color.WHITE);

        assertEquals(MoveResult.SUCCESS, result);
        assertNull(board.getPiece(from));
        assertNotNull(board.getPiece(to));
        assertEquals(Color.WHITE, board.getPiece(to).getColor());
    }

    @Test
    void movePieceReportsNoPieceAtSource() {
        Board board = new Board(false);
        Position from = Position.fromAlgebraic("e2");
        Position to = Position.fromAlgebraic("e4");

        MoveResult result = board.movePiece(from, to, Color.WHITE);

        assertEquals(MoveResult.NO_PIECE_AT_SOURCE, result);
    }

    @Test
    void movePieceRejectsWrongColor() {
        Board board = new Board(false);
        Position from = Position.fromAlgebraic("e2");
        Position to = Position.fromAlgebraic("e4");
        board.placePiece(from, new Pawn(Color.BLACK));

        MoveResult result = board.movePiece(from, to, Color.WHITE);

        assertEquals(MoveResult.WRONG_COLOR, result);
    }

    @Test
    void movePieceRejectsIllegalDestination() {
        Board board = new Board(false);
        Position from = Position.fromAlgebraic("e2");
        Position to = Position.fromAlgebraic("e5");
        board.placePiece(from, new Pawn(Color.WHITE));

        MoveResult result = board.movePiece(from, to, Color.WHITE);

        assertEquals(MoveResult.ILLEGAL_MOVE, result);
        assertNotNull(board.getPiece(from));
    }

    @Test
    void movePieceReportsCaptureAndRemovesCapturedPiece() {
        Board board = new Board(false);
        Position from = Position.fromAlgebraic("e4");
        Position to = Position.fromAlgebraic("d5");
        board.placePiece(from, new Pawn(Color.WHITE));
        board.placePiece(to, new Pawn(Color.BLACK));

        MoveResult result = board.movePiece(from, to, Color.WHITE);

        assertEquals(MoveResult.SUCCESS_CAPTURE, result);
        assertEquals(Color.WHITE, board.getPiece(to).getColor());
    }

    @Test
    void hasKingReflectsWhetherThatColorsKingIsStillOnTheBoard() {
        Board board = new Board(false);
        board.placePiece(Position.fromAlgebraic("e1"), new King(Color.WHITE));

        assertTrue(board.hasKing(Color.WHITE));
        assertFalse(board.hasKing(Color.BLACK));
    }

    @Test
    void standardSetupPlacesThirtyTwoPieces() {
        Board board = new Board();

        int count = 0;
        for (char file = 'a'; file <= 'h'; file++) {
            for (char rank = '1'; rank <= '8'; rank++) {
                if (board.getPiece(Position.fromAlgebraic("" + file + rank)) != null) {
                    count++;
                }
            }
        }

        assertEquals(32, count);
        assertTrue(board.getPiece(Position.fromAlgebraic("e1")) instanceof King);
        assertTrue(board.getPiece(Position.fromAlgebraic("e2")) instanceof Pawn);
    }
}
