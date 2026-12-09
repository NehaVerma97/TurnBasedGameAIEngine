package org.example;

import org.example.api.GameEngine;
import org.example.game.Board;
import org.example.game.Cell;
import org.example.game.Move;
import org.example.game.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] Args) {
        GameEngine gameEngine = new GameEngine();
        Player opponent = new Player("X");
        Player computer = new Player("O");
        Board board = gameEngine.start("TicTacToe");

        int row, col;
        Scanner scanner = new Scanner(System.in);

        while(!gameEngine.isComplete(board).isOver) {
            System.out.println("Make your move!");

            row = scanner.nextInt();
            col = scanner.nextInt();

            Move oppMove = new Move(new Cell(row, col));
            gameEngine.move(board, opponent, oppMove);
            System.out.println(board);

            if(!gameEngine.isComplete(board).isOver) {
                Move compMove = gameEngine.suggestMove(computer, board);
                gameEngine.move(board, computer, compMove);
                System.out.println(board);

            }
        }
        System.out.println("GameResult: " + gameEngine.isComplete(board));
    }
}
