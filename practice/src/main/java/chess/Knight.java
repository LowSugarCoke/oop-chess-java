package chess;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {

    private static final int[][] DELTAS = {
        {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
        {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
    };

    public Knight(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'N';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();

        // 1. Loop over every delta in DELTAS (the eight "L-shaped" offsets).
        // 2. For each one, compute the candidate square with from.offset(delta[0], delta[1]).
        // 3. Skip it if it's out of bounds.
        // 4. Otherwise look up what's on that square: if it's empty, or it belongs to the
        //    opponent (use isOpponentOf), add it to the list. If it's the knight's own piece,
        //    skip it.

        return moves;
    }
}
