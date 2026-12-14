import org.example.api.AIPlayer;
import org.example.api.GameEngine;
import org.example.api.RuleEngine;
import org.example.game.Board;
import org.example.game.Cell;
import org.example.game.Move;
import org.example.game.Player;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import javax.swing.*;


public class GamePlayTest {

    GameEngine gameEngine;
    AIPlayer aiPlayer;
    RuleEngine ruleEngine;

    @Before
    public void setup() {
        gameEngine = new GameEngine();
        aiPlayer = new AIPlayer();
        ruleEngine = new RuleEngine();
    }

    @Test
    public void checkForRowWin() {
        Board board = gameEngine.start("TicTacToe");

        int moves[][] = new int[][]{{1,0},{1,1},{1,2}};

        playGame(board, moves);

        Assert.assertTrue(ruleEngine.getState(board).isOver);
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }

    @Test
    public void checkForColWin() {
        Board board = gameEngine.start("TicTacToe");

        int moves[][] = new int[][]{{0,1},{1,1},{2,1}};

        playGame(board, moves);

        Assert.assertTrue(ruleEngine.getState(board).isOver);
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }

    @Test
    public void checkForDiagWin() {
        Board board = gameEngine.start("TicTacToe");

        int moves[][] = new int[][]{{0,0},{1,1},{2,2}};

        playGame(board, moves);

        Assert.assertTrue(ruleEngine.getState(board).isOver);
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }

    @Test
    public void checkForRevDiagWin() {
        Board board = gameEngine.start("TicTacToe");

        int moves[][] = new int[][]{{0,2},{1,1},{2,0}};

        playGame(board, moves);

        Assert.assertTrue(ruleEngine.getState(board).isOver);
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"X");
    }

    @Test
    public void checkForComputerWin() {
        Board board = gameEngine.start("TicTacToe");

        int moves[][] = new int[][]{{1,0},{1,1},{2,0}};

        playGame(board, moves);

        Assert.assertTrue(ruleEngine.getState(board).isOver);
        Assert.assertEquals(ruleEngine.getState(board).getWinner(),"O");
    }

    void playGame(Board board, int moves[][]) {
        Player opponent = new Player("X");
        Player computer = new Player("O");
        int row, col;
        int next = 0;
        while(!ruleEngine.getState(board).isOver) {
            System.out.println("Make your move!");

            row = moves[next][0];
            col = moves[next][1];
            next++;

            Move oppMove = new Move(new Cell(row, col), opponent);
            gameEngine.move(board, oppMove);
            System.out.println(board);

            if(!ruleEngine.getState(board).isOver) {
                Move compMove = aiPlayer.suggestMove(computer, board);
                gameEngine.move(board, compMove);
                System.out.println(board);

            }
        }
    }
}
