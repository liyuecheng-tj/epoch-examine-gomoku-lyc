package com.echo.gomoku.service;

import com.echo.gomoku.model.Board;
import com.echo.gomoku.model.Piece;

public class WinChecker {

    //获胜所需的连续棋子数
    private static final int WIN_COUNT = 5;

    private static final int[][] DIRECTIONS = {
            {0, 1},     // 横向 ——
            {1, 0},     // 纵向 ｜
            {1, 1},     // 正斜 ↘
            {1, -1}     // 反斜 ↙
    };

    public boolean isWin(Board board, int row, int col) {
        Piece piece = board.get(row, col);
        if (!piece.isStone()) {
            return false;
        }

        for (int[] direction : DIRECTIONS) {
            int dRow = direction[0];
            int dCol = direction[1];

            int count = 1
                    + countDirection(board, row, col, dRow, dCol, piece)
                    + countDirection(board, row, col, -dRow, -dCol, piece);

            if (count >= WIN_COUNT) {
                return true;
            }
        }
        return false;
    }
    
    private int countDirection(Board board, int row, int col,
                               int dRow, int dCol, Piece piece) {
        int count = 0;
        int r = row + dRow;
        int c = col + dCol;

        while (board.inBounds(r, c) && board.get(r, c) == piece) {
            count++;
            r += dRow;
            c += dCol;
        }
        return count;
    }
}