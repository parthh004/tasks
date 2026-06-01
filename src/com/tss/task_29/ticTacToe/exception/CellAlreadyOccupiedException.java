package com.tss.task_29.ticTacToe.exception;

public class CellAlreadyOccupiedException extends InvalidMoveException {
    public CellAlreadyOccupiedException() {
        super("Cell is already occupied.");
    }
}
