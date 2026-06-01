package com.tss.task_29.ticTacToe.service;

import com.tss.task_29.ticTacToe.exception.GameAlreadyFinishedException;
import com.tss.task_29.ticTacToe.model.Game;
import com.tss.task_29.ticTacToe.model.Player;
import com.tss.task_29.ticTacToe.model.Position;
import com.tss.task_29.ticTacToe.model.enums.GameStatus;

public class GameService {
    private final BoardService boardService;
    private final WinnerService winnerService;

    public GameService(
            BoardService boardService,
            WinnerService winnerService) {

        this.boardService = boardService;
        this.winnerService = winnerService;
    }

    public void playTurn(Game game, Position position) {

        validateGameInProgress(game);

        Player currentPlayer = game.getCurrentPlayer();
        boardService.placeMove(game.getBoard(), position, currentPlayer.getSymbol());

        if (winnerService.hasWinner(
                game.getBoard(),
                currentPlayer.getSymbol())) {

            game.declareWinner();
            return;
        }

        if (boardService.isBoardFull(game.getBoard())) {
            game.declareDraw();
            return;
        }

        game.switchPlayer();
    }

    private void validateGameInProgress(Game game) {
        if (game.getStatus() != GameStatus.IN_PROGRESS) {
            throw new GameAlreadyFinishedException();
        }
    }
}
