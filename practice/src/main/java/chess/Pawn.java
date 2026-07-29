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

        // 1. Work out which direction this pawn moves: white moves toward row 7 (+1),
        //    black moves toward row 0 (-1). Also work out this pawn's starting row
        //    (1 for white, 6 for black).

        // 2. Check the single square directly ahead (from.offset(direction, 0)). If it's
        //    in bounds and empty, it's a legal move — add it to the list.

        // 3. If step 2 succeeded AND this pawn is still on its starting row, also check the
        //    square two ahead. If that's in bounds and empty too, add it as a legal move.

        // 4. Check both diagonals ahead (col -1 and +1). For each one that is in bounds and
        //    contains an opponent's piece, add it to the list (a capture).

        return moves;
    }
}
