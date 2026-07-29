package chess;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {

    public Pawn(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'P';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();
        int direction = getColor() == Color.WHITE ? 1 : -1;
        int startRow = getColor() == Color.WHITE ? 1 : 6;

        Position oneStep = from.offset(direction, 0);
        if (oneStep.isInBounds() && board.getPiece(oneStep) == null) {
            moves.add(oneStep);

            Position twoStep = from.offset(direction * 2, 0);
            if (from.getRow() == startRow && twoStep.isInBounds() && board.getPiece(twoStep) == null) {
                moves.add(twoStep);
            }
        }

        for (int colDelta : new int[] {-1, 1}) {
            Position diagonal = from.offset(direction, colDelta);
            if (diagonal.isInBounds()) {
                Piece target = board.getPiece(diagonal);
                if (target != null && isOpponentOf(target)) {
                    moves.add(diagonal);
                }
            }
        }

        return moves;
    }
}
