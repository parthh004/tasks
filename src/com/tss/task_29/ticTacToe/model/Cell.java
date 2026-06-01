package com.tss.task_29.ticTacToe.model;

import com.tss.task_29.ticTacToe.model.enums.Symbol;

public class Cell {
    private Symbol symbol;

    public Symbol getSymbol() {
        return symbol;
    }

    public boolean isEmpty() {
        return symbol == null;
    }

    public void occupy(Symbol symbol) {
        this.symbol = symbol;
    }

}
