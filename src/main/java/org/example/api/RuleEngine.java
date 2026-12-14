package org.example.api;

import org.example.boards.TicTacToeBoard;
import org.example.game.Board;
import org.example.game.GameState;

public class RuleEngine {

    public GameState getState(Board board) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            Boolean rowComplete = true;
            String firstCharacter = "-";
            for(int i=0; i<3; i++) {
                firstCharacter = board1.getCell(i,0);
                rowComplete = firstCharacter != null;
                if(firstCharacter != null) {
                    for(int j=1; j<3; j++) {
                        if(!firstCharacter.equals(board1.cells[i][j])) {
                            rowComplete = false;
                            break;
                        }
                    }
                }
                if(rowComplete) {
                    return new GameState(true, firstCharacter);
                }
            }

            Boolean colComplete = true;
            for(int i=0; i<3; i++) {
                firstCharacter = board1.getCell(0,i);
                colComplete = firstCharacter != null;
                if(firstCharacter != null) {
                    for(int j=1; j<3; j++) {
                        if(!firstCharacter.equals(board1.cells[j][i])) {
                            colComplete = false;
                            break;
                        }
                    }
                }
                if(colComplete) {
                    return new GameState(true, firstCharacter);
                }
            }

            Boolean diagComplete = true;
            for(int i=0; i<3; i++) {
                firstCharacter = board1.getCell(0,0);
                diagComplete = firstCharacter != null;
                if(firstCharacter != null && !firstCharacter.equals(board1.cells[i][i])) {
                    diagComplete = false;
                    break;
                }
            }

            if(diagComplete) {
                return new GameState(true, firstCharacter);
            }

            Boolean revdiagComplete = true;
            for(int i=0; i<3; i++) {
                firstCharacter = board1.getCell(0,2);
                revdiagComplete = firstCharacter != null;
                if(firstCharacter != null && !firstCharacter.equals(board1.cells[i][2-i])) {
                    revdiagComplete = false;
                    break;
                }
            }

            if(revdiagComplete) {
                return new GameState(true, firstCharacter);
            }

            int countFilledCells = 0;
            for(int i=0; i<3; i++) {
                for(int j=0; j<3; j++) {
                    if(board1.cells[i][j] != null) {
                        countFilledCells++;
                    }
                }
            }

            if(countFilledCells == 9) {
                return new GameState(true, "-");
            }
            else {
                return new GameState(false, "-");
            }
        }
        else {
            return new GameState(true, "-");
        }
    }
}
