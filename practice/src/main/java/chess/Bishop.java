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

        // 1. Loop over each of the four diagonal DIRECTIONS.
        // 2. For each direction, "slide" one square at a time (starting from from.offset(...),
        //    then repeatedly offsetting again) for as long as the candidate square stays in bounds.
        // 3. At each square: if it's empty, add it and keep sliding further in that direction.
        // 4. If it's occupied: add it to the list ONLY if it belongs to the opponent (a capture),
        //    then stop sliding in this direction either way — a bishop can't jump over pieces.

        return moves;
    }
}
