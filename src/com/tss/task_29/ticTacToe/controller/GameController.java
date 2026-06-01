package com.tss.task_29.ticTacToe.controller;

import com.tss.task_29.ticTacToe.exception.InvalidMoveException;
import com.tss.task_29.ticTacToe.model.Game;
import com.tss.task_29.ticTacToe.model.Player;
import com.tss.task_29.ticTacToe.model.Position;
import com.tss.task_29.ticTacToe.model.enums.GameStatus;
import com.tss.task_29.ticTacToe.service.GameService;
import com.tss.task_29.ticTacToe.view.ConsoleView;

public class GameController {
    private final Game game;
    private final GameService gameService;
    private final ConsoleView consoleView;

    public GameController(Game game, GameService gameService, ConsoleView consoleView) {
        this.game = game;
        this.gameService = gameService;
        this.consoleView = consoleView;
    }

    public void start() {
        while (!game.isFinished()) {
            playSingleTurn();
        }
        displayResult();
    }

    private void playSingleTurn() {
        try {
            consoleView.displayBoard(game.getBoard());

            Player currentPlayer = game.getCurrentPlayer();
            consoleView.displayCurrentPlayer(currentPlayer);

            Position position = consoleView.readPosition();

            gameService.playTurn(game, position);
        } catch (InvalidMoveException e) {
            consoleView.displayError(e.getMessage());
        }
    }

    private void displayResult() {
        consoleView.displayBoard(game.getBoard());

        if (game.getStatus() == GameStatus.WIN) {
            Player player = game.getCurrentPlayer();
            consoleView.displayWinner(player);
            return;
        }

        consoleView.displayDraw();
    }
}
