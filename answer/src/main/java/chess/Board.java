package chess;

import java.util.List;

public class Board {
    private final Piece[][] grid = new Piece[8][8];

    public Board() {
        setupStandardPosition();
    }

    /** Pass false to get a bare 8x8 board with no pieces, useful for testing individual pieces. */
    public Board(boolean withStandardSetup) {
        if (withStandardSetup) {
            setupStandardPosition();
        }
    }

    /** Places a piece on the board, overwriting whatever was there. Handy for tests and setup. */
    public void placePiece(Position pos, Piece piece) {
        setPiece(pos, piece);
    }

    private void setupStandardPosition() {
        Color[] backRankColors = {Color.WHITE, Color.BLACK};
        int[] backRankRows = {0, 7};
        int[] pawnRows = {1, 6};

        for (int i = 0; i < 2; i++) {
            Color color = backRankColors[i];
            int backRow = backRankRows[i];
            int pawnRow = pawnRows[i];

            setPiece(new Position(backRow, 0), new Rook(color));
            setPiece(new Position(backRow, 1), new Knight(color));
            setPiece(new Position(backRow, 2), new Bishop(color));
            setPiece(new Position(backRow, 3), new Queen(color));
            setPiece(new Position(backRow, 4), new King(color));
            setPiece(new Position(backRow, 5), new Bishop(color));
            setPiece(new Position(backRow, 6), new Knight(color));
            setPiece(new Position(backRow, 7), new Rook(color));

            for (int col = 0; col < 8; col++) {
                setPiece(new Position(pawnRow, col), new Pawn(color));
            }
        }
    }

    public Piece getPiece(Position pos) {
        return grid[pos.getRow()][pos.getCol()];
    }

    private void setPiece(Position pos, Piece piece) {
        grid[pos.getRow()][pos.getCol()] = piece;
    }

    private void clearPiece(Position pos) {
        grid[pos.getRow()][pos.getCol()] = null;
    }

    /** Scans the board for a king of the given color. Used to detect when a king has been captured. */
    public boolean hasKing(Color color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = grid[row][col];
                if (piece instanceof King && piece.getColor() == color) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Attempts to move the piece at {@code from} to {@code to} on behalf of {@code currentPlayerColor}.
     * 1. Get the piece at 'from'; if there isn't one, return NO_PIECE_AT_SOURCE.
     * 2. If that piece doesn't belong to currentPlayerColor, return WRONG_COLOR.
     * 3. Ask the piece for its possible moves (piece.getPossibleMoves(this, from)); if 'to' isn't
     *    among them, return ILLEGAL_MOVE.
     * 4. Note whether there is a piece at 'to' (that would be a capture).
     * 5. Perform the move: place the piece at 'to' and clear 'from'.
     * 6. Return SUCCESS_CAPTURE if a piece was captured, otherwise SUCCESS.
     */
    public MoveResult movePiece(Position from, Position to, Color currentPlayerColor) {
        Piece piece = getPiece(from);
        if (piece == null) {
            return MoveResult.NO_PIECE_AT_SOURCE;
        }
        if (piece.getColor() != currentPlayerColor) {
            return MoveResult.WRONG_COLOR;
        }
        List<Position> possibleMoves = piece.getPossibleMoves(this, from);
        if (!possibleMoves.contains(to)) {
            return MoveResult.ILLEGAL_MOVE;
        }
        boolean isCapture = getPiece(to) != null;
        setPiece(to, piece);
        clearPiece(from);
        return isCapture ? MoveResult.SUCCESS_CAPTURE : MoveResult.SUCCESS;
    }

    public void printBoard() {
        System.out.println("  +------------------------+");
        for (int row = 7; row >= 0; row--) {
            StringBuilder line = new StringBuilder();
            line.append(row + 1).append(" | ");
            for (int col = 0; col < 8; col++) {
                Piece piece = grid[row][col];
                line.append(piece == null ? "." : piece.toString()).append("  ");
            }
            line.append("|");
            System.out.println(line);
        }
        System.out.println("  +------------------------+");
        System.out.println("    a  b  c  d  e  f  g  h");
    }
}
