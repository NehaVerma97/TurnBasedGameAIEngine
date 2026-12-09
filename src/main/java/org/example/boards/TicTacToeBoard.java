package org.example.boards;

import org.example.game.Board;
import org.example.game.Cell;

public class TicTacToeBoard extends Board {
    public String[][] cells = new String[3][3];

    public String getCell(int row, int col) {
        return cells[row][col];
    }

    public void setCell(String symbol, Cell cell) {
        cells[cell.getRow()][cell.getCol()] = symbol;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sb.append(cells[i][j] == null ? "-" : cells[i][j]);

                if (j < 2) {
                    sb.append(" | ");
                }
            }

            sb.append("\n");
            if (i < 2) {
                sb.append("---------\n");
            }
        }

        return sb.toString();
    }
}
