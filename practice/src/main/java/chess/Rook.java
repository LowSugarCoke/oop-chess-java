package chess;

import java.util.ArrayList;
import java.util.List;

public class Rook extends Piece {

    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public Rook(Color color) {
        super(color);
    }

    @Override
    public char getSymbol() {
        return 'R';
    }

    @Override
    public List<Position> getPossibleMoves(Board board, Position from) {
        List<Position> moves = new ArrayList<>();

        // 1. Loop over each of the four straight DIRECTIONS (up, down, left, right).
        // 2. For each direction, slide one square at a time for as long as the candidate
        //    square stays in bounds (same sliding pattern as a bishop, just orthogonal).
        // 3. At each square: if it's empty, add it and keep sliding further in that direction.
        // 4. If it's occupied: add it to the list ONLY if it belongs to the opponent (a capture),
        //    then stop sliding in this direction either way — a rook can't jump over pieces.

        return moves;
    }
}
