package chess;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private void clearBoard(Board board) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                board.placePiece(new Position(row, col), null);
            }
        }
    }

    @Test
    void legalMoveSucceedsAndSwitchesTurn() {
        Game game = new Game();

        TurnResult result = game.playTurn("e2 e4");

        assertEquals(TurnResult.SUCCESS, result);
        assertEquals(Color.BLACK, game.getCurrentTurn());
    }

    @Test
    void malformedInputIsRejectedWithoutChangingTurn() {
        Game game = new Game();

        TurnResult result = game.playTurn("e2e4");

        assertEquals(TurnResult.INVALID_FORMAT, result);
        assertEquals(Color.WHITE, game.getCurrentTurn());
    }

    @Test
    void movingOpponentsPieceOnYourTurnIsRejected() {
        Game game = new Game();

        TurnResult result = game.playTurn("e7 e5");

        assertEquals(TurnResult.WRONG_COLOR, result);
        assertEquals(Color.WHITE, game.getCurrentTurn());
    }

    @Test
    void illegalDestinationIsRejected() {
        Game game = new Game();

        TurnResult result = game.playTurn("e2 e5");

        assertEquals(TurnResult.ILLEGAL_MOVE, result);
        assertEquals(Color.WHITE, game.getCurrentTurn());
    }

    @Test
    void capturingTheOpponentsKingEndsTheGame() {
        Game game = new Game();
        clearBoard(game.getBoard());
        game.getBoard().placePiece(Position.fromAlgebraic("e1"), new Rook(Color.WHITE));
        game.getBoard().placePiece(Position.fromAlgebraic("e8"), new King(Color.BLACK));

        TurnResult result = game.playTurn("e1 e8");

        assertEquals(TurnResult.SUCCESS_CAPTURE, result);
        assertTrue(game.isGameOver());
        assertEquals(Color.WHITE, game.getWinner());
    }

    @Test
    void playingAfterGameOverReturnsGameOver() {
        Game game = new Game();
        clearBoard(game.getBoard());
        game.getBoard().placePiece(Position.fromAlgebraic("e1"), new Rook(Color.WHITE));
        game.getBoard().placePiece(Position.fromAlgebraic("e8"), new King(Color.BLACK));
        game.playTurn("e1 e8");

        TurnResult result = game.playTurn("a2 a3");

        assertEquals(TurnResult.GAME_OVER, result);
    }
}
