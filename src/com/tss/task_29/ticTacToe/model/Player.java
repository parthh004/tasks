package com.tss.task_29.ticTacToe.model;

import com.tss.task_29.ticTacToe.model.enums.Symbol;

public class Player {
    private final String userName;
    private final Symbol symbol;

    public Player(String userName, Symbol symbol) {
        this.userName = userName;
        this.symbol = symbol;
    }

    public String getUserName() {
        return userName;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
