package org.example;

import org.example.api.AIPlayer;
import org.example.api.GameEngine;
import org.example.api.RuleEngine;
import org.example.game.Board;
import org.example.game.Cell;
import org.example.game.Move;
import org.example.game.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] Args) {
        GameEngine gameEngine = new GameEngine();
        AIPlayer aiPlayer = new AIPlayer();
        RuleEngine ruleEngine = new RuleEngine();
        Player opponent = new Player("X");
        Player computer = new Player("O");
        Board board = gameEngine.start("TicTacToe");

        int row, col;
        Scanner scanner = new Scanner(System.in);

        while(!ruleEngine.getState(board).isOver) {
            System.out.println("Make your move!");

            row = scanner.nextInt();
            col = scanner.nextInt();

            Move oppMove = new Move(new Cell(row, col), opponent);
            gameEngine.move(board, oppMove);
            System.out.println(board);

            if(!ruleEngine.getState(board).isOver) {
                Move compMove = aiPlayer.suggestMove(computer, board);
                gameEngine.move(board, compMove);
                System.out.println(board);

            }
        }
        System.out.println("GameResult: " + ruleEngine.getState(board));
    }
}
