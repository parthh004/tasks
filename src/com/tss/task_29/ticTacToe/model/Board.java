package com.tss.task_29.ticTacToe.model;

public class Board {
    private final Cell[][] cells;

    public Board() {
        this.cells = new Cell[3][3];
        for (int row = 0; row < cells.length; row++) {

            for (int col = 0; col < cells.length; col++) {

                cells[row][col] = new Cell();
            }
        }
    }

    public Cell getCell(Position position) {
        return cells[position.getRow()][position.getColoumn()];
    }

    public int getSize() {
        return cells.length;
    }
}
