package org.example.api;

import org.example.boards.TicTacToeBoard;
import org.example.game.*;


public class GameEngine {

    public Board start(String type) {
        if(type.equals("TicTacToe")){
            return new TicTacToeBoard();
        }
        else {
            throw new IllegalArgumentException();
        }
    }

    public void move(Board board, Player player, Move move) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;

            Cell cell = move.getCell();

            if(board1.getCell(cell.getRow(), cell.getCol()) != null) {
                throw new IllegalArgumentException("Cell already occupied!");
            }

            board1.setCell(player.symbol(), cell);
        }
        else {
            throw new IllegalArgumentException("Unsupported board type");
        }
    }

    public Move suggestMove(Player player, Board board) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            for(int i=0; i<3; i++) {
                for(int j=0; j<3; j++) {
                    if(board1.getCell(i,j) == null) {
                        return new Move(new Cell(i,j));
                    }
                }
            }
            throw new IllegalStateException();
        }
        else {
            throw new IllegalArgumentException();
        }
    }

    public GameResult isComplete(Board board) {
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
                    return new GameResult(true, firstCharacter);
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
                    return new GameResult(true, firstCharacter);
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
                return new GameResult(true, firstCharacter);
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
                return new GameResult(true, firstCharacter);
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
                return new GameResult(true, "-");
            }
            else {
                return new GameResult(false, "-");
            }
        }
        else {
            return new GameResult(true, "-");
        }
    }
}

