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

        for (int[] direction : DIRECTIONS) {
            Position candidate = from.offset(direction[0], direction[1]);
            if (!candidate.isInBounds()) {
                continue;
            }
            Piece target = board.getPiece(candidate);
            if (target == null || isOpponentOf(target)) {
                moves.add(candidate);
            }
        }

        return moves;
    }
}
