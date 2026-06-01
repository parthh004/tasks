package com.tss.task_29.ticTacToe.exception;

public class GameAlreadyFinishedException extends RuntimeException {
    public GameAlreadyFinishedException() {
        super("Game has already finished.");
    }
}
