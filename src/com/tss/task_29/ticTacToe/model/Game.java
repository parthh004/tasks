package com.tss.task_29.ticTacToe.model;

import com.tss.task_29.ticTacToe.model.enums.GameStatus;

import java.util.List;

public class Game {
    private final Board board;
    private final List<Player> players;
    private int currentPlayerIndex;
    private GameStatus status;

    public Game(Board board, List<Player> players, int currentPlayerIndex, GameStatus status) {
        this.board = board;
        this.players = players;
        this.currentPlayerIndex = currentPlayerIndex;
        this.status = status;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public void switchPlayer() {
        currentPlayerIndex =
                (currentPlayerIndex + 1) % players.size();
    }

    public boolean isFinished() {
        return status != GameStatus.IN_PROGRESS;
    }

    public void declareWinner() {
        status = GameStatus.WIN;
    }

    public void declareDraw() {
        status = GameStatus.DRAW;
    }

    public Board getBoard() {
        return board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public GameStatus getStatus() {
        return status;
    }

}
