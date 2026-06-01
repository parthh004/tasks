package com.tss.task_29.ticTacToe.model;

public class Position {
    private final int row;
    private final int coloumn;

    public Position(int row, int coloumn) {
        this.row = row;
        this.coloumn = coloumn;
    }

    public int getRow() {
        return row;
    }

    public int getColoumn() {
        return coloumn;
    }
}
