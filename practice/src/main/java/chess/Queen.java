package chess;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {

    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1},
        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    public Queen(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'Q';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();

        // A queen moves exactly like a rook and bishop combined — the DIRECTIONS array
        // above already lists all eight straight + diagonal directions.
        // 1. Loop over each direction in DIRECTIONS.
        // 2. Slide one square at a time for as long as the candidate square stays in bounds.
        // 3. At each square: if it's empty, add it and keep sliding further in that direction.
        // 4. If it's occupied: add it to the list ONLY if it belongs to the opponent (a capture),
        //    then stop sliding in this direction either way.

        return moves;
    }
}
