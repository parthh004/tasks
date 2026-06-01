package com.tss.task_29.ticTacToe;

import com.tss.task_29.ticTacToe.controller.GameController;
import com.tss.task_29.ticTacToe.model.Board;
import com.tss.task_29.ticTacToe.model.Game;
import com.tss.task_29.ticTacToe.model.Player;
import com.tss.task_29.ticTacToe.model.enums.GameStatus;
import com.tss.task_29.ticTacToe.model.enums.Symbol;
import com.tss.task_29.ticTacToe.service.BoardService;
import com.tss.task_29.ticTacToe.service.GameService;
import com.tss.task_29.ticTacToe.service.WinnerService;
import com.tss.task_29.ticTacToe.view.ConsoleView;

import java.util.List;

public class Runner {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();

        String playerOneName = view.readPlayerName(1);
        String playerTwoName = view.readPlayerName(2);

        Player playerOne = new Player(playerOneName, Symbol.X);
        Player playerTwo = new Player(playerTwoName, Symbol.O);

        Board board = new Board();

        Game game = new Game(
                board,
                List.of(playerOne, playerTwo),
                0,
                GameStatus.IN_PROGRESS);


        BoardService boardService = new BoardService();
        WinnerService winnerService = new WinnerService();
        GameService gameService = new GameService(boardService, winnerService);

        GameController controller = new GameController(game, gameService, view);
        controller.start();
    }
}
