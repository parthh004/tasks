package com.tss.task_29.ticTacToe.service;

import com.tss.task_29.ticTacToe.exception.CellAlreadyOccupiedException;
import com.tss.task_29.ticTacToe.exception.PositionOutOfBoundsException;
import com.tss.task_29.ticTacToe.model.Board;
import com.tss.task_29.ticTacToe.model.Cell;
import com.tss.task_29.ticTacToe.model.Position;
import com.tss.task_29.ticTacToe.model.enums.Symbol;

public class BoardService {
    public void placeMove(Board board, Position position, Symbol symbol) {
        validatePosition(board, position);

        Cell cell = board.getCell(position);

        if (!cell.isEmpty()) {
            throw new CellAlreadyOccupiedException();
        }

        cell.occupy(symbol);
    }

    private void validatePosition(Board board, Position position) {

        int row = position.getRow();
        int col = position.getColoumn();

        int size = board.getSize();

        if (row < 0 || row >= size ||
                col < 0 || col >= size) {
            throw new PositionOutOfBoundsException();
        }
    }

    public boolean isBoardFull(Board board) {
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getCell(new Position(i, j)).isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }
}
