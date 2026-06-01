package com.tss.task_29.ticTacToe.view;

import java.util.Scanner;

import com.tss.task_29.ticTacToe.model.Board;
import com.tss.task_29.ticTacToe.model.Cell;
import com.tss.task_29.ticTacToe.model.Player;
import com.tss.task_29.ticTacToe.model.Position;

public class ConsoleView {
    private final Scanner scanner;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    public String readPlayerName(int playerNumber) {
        if (playerNumber == 1)
            System.out.print("Enter Player (X) "+ playerNumber+ " Name: ");
        else
            System.out.print("Enter Player (O) "+ playerNumber+ " Name: ");
        return scanner.nextLine();
    }

    public Position readPosition() {

        while (true) {
            System.out.print("Enter move (A1-C3): ");
            String input = scanner.nextLine()
                    .trim()
                    .toUpperCase();

            if (input.length() != 2) {
                System.out.println("Invalid input!");
                continue;
            }

            char rowChar = input.charAt(0);
            char colChar = input.charAt(1);

            if (rowChar < 'A' || rowChar > 'C'
                    || colChar < '1' || colChar > '3') {

                System.out.println("Invalid position!");
                continue;
            }

            int row = rowChar - 'A';
            int col = colChar - '1';

            return new Position(row, col);
        }

    }

    public void displayCurrentPlayer(
            Player player) {

        System.out.println();

        System.out.println(
                "Current Turn : "
                        + player.getUserName()
                        + " ("
                        + player.getSymbol()
                        + ")");
    }

    public void displayError(
            String message) {

        System.out.println();

        System.out.println(
                "Error : " + message);
    }

    public void displayWinner(
            Player player) {

        System.out.println();

        System.out.println(
                "Winner : "
                        + player.getUserName());
    }

    public void displayDraw() {

        System.out.println();

        System.out.println(
                "Match Draw!");
    }

    public void displayBoard(Board board) {
        int size = board.getSize();
        System.out.println();

        System.out.println("    1   2   3");

        for (int row = 0; row < 3; row++) {

            System.out.println("  -------------");
            char rowLabel = (char) ('A' + row);

            System.out.print(rowLabel + " |");
            for (int col = 0; col < 3; col++) {
                Cell cell = board.getCell(new Position(row, col));
                String value = cell.isEmpty()
                        ? " "
                        : cell.getSymbol().name();

                System.out.print(" " + value + " |");
            }
            System.out.println();
        }

        System.out.println("  -------------");
    }

    public Position getPositionFromUser() {

        while (true) {

            System.out.print("Enter move (e.g. A1, B3): ");

            String input = scanner.nextLine().trim().toUpperCase();

            if (input.length() != 2) {
                System.out.println("Invalid input!");
                continue;
            }

            char rowChar = input.charAt(0);
            char colChar = input.charAt(1);

            if (rowChar < 'A' || rowChar > 'C'
                    || colChar < '1' || colChar > '3') {

                System.out.println("Invalid position!");
                continue;
            }

            int row = rowChar - 'A';
            int col = colChar - '1';

            return new Position(row, col);
        }
    }
}
