package com.tss.task_29.ticTacToe.service;

import com.tss.task_29.ticTacToe.model.Board;
import com.tss.task_29.ticTacToe.model.Cell;
import com.tss.task_29.ticTacToe.model.Position;
import com.tss.task_29.ticTacToe.model.enums.Symbol;

public class WinnerService {

    public boolean hasWinner(
            Board board,
            Symbol symbol) {

        return hasWinningRow(board, symbol)
                || hasWinningColumn(board, symbol)
                || hasWinningDiagonal(board, symbol);
    }

    private boolean hasWinningRow(
            Board board,
            Symbol symbol) {

        int size = board.getSize();

        for (int row = 0; row < size; row++) {

            boolean winningRow = true;

            for (int col = 0; col < size; col++) {

                Cell cell = board.getCell(
                        new Position(row, col));

                if (cell.isEmpty()
                        || cell.getSymbol() != symbol) {

                    winningRow = false;
                    break;
                }
            }

            if (winningRow) {
                return true;
            }
        }

        return false;
    }

    private boolean hasWinningColumn(
            Board board,
            Symbol symbol) {

        int size = board.getSize();

        for (int col = 0; col < size; col++) {

            boolean winningColumn = true;

            for (int row = 0; row < size; row++) {

                Cell cell = board.getCell(
                        new Position(row, col));

                if (cell.isEmpty()
                        || cell.getSymbol() != symbol) {

                    winningColumn = false;
                    break;
                }
            }

            if (winningColumn) {
                return true;
            }
        }

        return false;
    }

    private boolean hasWinningDiagonal(
            Board board,
            Symbol symbol) {

        return hasPrimaryDiagonal(board, symbol)
                || hasSecondaryDiagonal(board, symbol);
    }

    private boolean hasPrimaryDiagonal(
            Board board,
            Symbol symbol) {

        int size = board.getSize();

        for (int i = 0; i < size; i++) {

            Cell cell = board.getCell(
                    new Position(i, i));

            if (cell.isEmpty()
                    || cell.getSymbol() != symbol) {

                return false;
            }
        }

        return true;
    }

    private boolean hasSecondaryDiagonal(
            Board board,
            Symbol symbol) {

        int size = board.getSize();

        for (int i = 0; i < size; i++) {

            Cell cell = board.getCell(
                    new Position(i, size - 1 - i));

            if (cell.isEmpty()
                    || cell.getSymbol() != symbol) {

                return false;
            }
        }

        return true;
    }
}