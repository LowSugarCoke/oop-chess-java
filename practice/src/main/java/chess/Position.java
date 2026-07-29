package chess;

import java.util.Objects;

/**
 * A single square on the board. row 0-7 maps to ranks 1-8, col 0-7 maps to files a-h.
 * This is a plain value object — already fully implemented, no need to touch it.
 */
public final class Position {
    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isInBounds() {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    public Position offset(int rowDelta, int colDelta) {
        return new Position(row + rowDelta, col + colDelta);
    }

    /** Parses algebraic notation like "e2" into a Position. Returns null if malformed. */
    public static Position fromAlgebraic(String text) {
        if (text == null || text.length() != 2) {
            return null;
        }
        char fileChar = Character.toLowerCase(text.charAt(0));
        char rankChar = text.charAt(1);
        if (fileChar < 'a' || fileChar > 'h' || rankChar < '1' || rankChar > '8') {
            return null;
        }
        int col = fileChar - 'a';
        int row = rankChar - '1';
        return new Position(row, col);
    }

    public String toAlgebraic() {
        char fileChar = (char) ('a' + col);
        char rankChar = (char) ('1' + row);
        return "" + fileChar + rankChar;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position other = (Position) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return toAlgebraic();
    }
}
