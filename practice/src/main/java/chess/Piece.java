package chess;

import java.util.List;

/**
 * Base class for every chess piece. Each subclass only needs to describe its own
 * movement rules by implementing getPossibleMoves() — everything else (color,
 * display symbol, capture checks) is shared here.
 */
public abstract class Piece {
    private final Color color;

    protected Piece(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    /** Single-letter symbol used when printing the board, e.g. 'P', 'N', 'K'. */
    public abstract char getSymbol();

    /**
     * Returns every square this piece could legally move to from {@code from},
     * given the current arrangement of pieces on {@code board}. Does not need to
     * worry about whether the player's own king would be left in check.
     */
    public abstract List<Position> getPossibleMoves(Board board, Position from);

    public boolean isOpponentOf(Piece other) {
        return other != null && other.color != this.color;
    }

    @Override
    public String toString() {
        return color == Color.WHITE ? String.valueOf(getSymbol()) : String.valueOf(Character.toLowerCase(getSymbol()));
    }
}
