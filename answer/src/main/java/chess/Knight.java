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

        for (int[] delta : DELTAS) {
            Position candidate = from.offset(delta[0], delta[1]);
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
