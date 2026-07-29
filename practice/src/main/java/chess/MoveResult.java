package chess;

public enum MoveResult {
    SUCCESS,
    SUCCESS_CAPTURE,
    NO_PIECE_AT_SOURCE,
    WRONG_COLOR,
    ILLEGAL_MOVE
}
