package chess;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {

    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1},
        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    public King(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'K';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();

        // 1. Loop over each of the eight surrounding DIRECTIONS.
        // 2. Compute the candidate square with from.offset(direction[0], direction[1]) and
        //    skip it if it's out of bounds (a king only ever moves one square, no sliding).
        // 3. Otherwise: if the square is empty, or holds an opponent's piece (isOpponentOf),
        //    add it to the list. If it holds the king's own piece, skip it.

        return moves;
    }
}
