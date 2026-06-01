package com.tss.task_29.ticTacToe.exception;

import com.tss.task_29.ticTacToe.model.Position;

public class PositionOutOfBoundsException extends InvalidMoveException {
    public PositionOutOfBoundsException() {
        super("Position is outside the board.");
    }
}
