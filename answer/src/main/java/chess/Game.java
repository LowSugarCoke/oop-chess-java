package chess;

public class Game {
    private final Board board;
    private Color currentTurn;
    private boolean gameOver;
    private Color winner;

    public Game() {
        this.board = new Board();
        this.currentTurn = Color.WHITE;
        this.gameOver = false;
        this.winner = null;
    }

    public Board getBoard() {
        return board;
    }

    public Color getCurrentTurn() {
        return currentTurn;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Color getWinner() {
        return winner;
    }

    /**
     * Plays one turn from a move string such as "e2 e4".
     * 1. If the game is already over, return GAME_OVER immediately.
     * 2. Split moveInput on whitespace; if it isn't exactly two tokens, or either token
     *    fails Position.fromAlgebraic(), return INVALID_FORMAT.
     * 3. Call board.movePiece(from, to, currentTurn).
     * 4. If the result is NO_PIECE_AT_SOURCE, WRONG_COLOR or ILLEGAL_MOVE, return the
     *    matching TurnResult and don't change currentTurn.
     * 5. Otherwise, if board.hasKing(currentTurn.opposite()) is now false, the move just
     *    captured the opponent's king: set gameOver = true and winner = currentTurn.
     * 6. Flip currentTurn to the other color and return SUCCESS or SUCCESS_CAPTURE
     *    (matching whichever MoveResult board.movePiece returned).
     */
    public TurnResult playTurn(String moveInput) {
        if (gameOver) {
            return TurnResult.GAME_OVER;
        }

        String[] tokens = moveInput.trim().split("\\s+");
        if (tokens.length != 2) {
            return TurnResult.INVALID_FORMAT;
        }

        Position from = Position.fromAlgebraic(tokens[0]);
        Position to = Position.fromAlgebraic(tokens[1]);
        if (from == null || to == null) {
            return TurnResult.INVALID_FORMAT;
        }

        MoveResult moveResult = board.movePiece(from, to, currentTurn);
        switch (moveResult) {
            case NO_PIECE_AT_SOURCE:
                return TurnResult.NO_PIECE_AT_SOURCE;
            case WRONG_COLOR:
                return TurnResult.WRONG_COLOR;
            case ILLEGAL_MOVE:
                return TurnResult.ILLEGAL_MOVE;
            default:
                break;
        }

        if (!board.hasKing(currentTurn.opposite())) {
            gameOver = true;
            winner = currentTurn;
        }

        TurnResult turnResult = moveResult == MoveResult.SUCCESS_CAPTURE
            ? TurnResult.SUCCESS_CAPTURE
            : TurnResult.SUCCESS;
        currentTurn = currentTurn.opposite();
        return turnResult;
    }
}
