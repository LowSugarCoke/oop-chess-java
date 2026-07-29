package chess;

import java.util.ArrayList;
import java.util.List;

public class Bishop extends Piece {

    private static final int[][] DIRECTIONS = {
        {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    public Bishop(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'B';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();

        for (int[] direction : DIRECTIONS) {
            Position candidate = from.offset(direction[0], direction[1]);
            while (candidate.isInBounds()) {
                Piece target = board.getPiece(candidate);
                if (target == null) {
                    moves.add(candidate);
                } else {
                    if (isOpponentOf(target)) {
                        moves.add(candidate);
                    }
                    break;
                }
                candidate = candidate.offset(direction[0], direction[1]);
            }
        }

        return moves;
    }
}
