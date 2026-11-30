package com.echo.gomoku.model;

public class Board {

    private final Piece[][] grid;
    private final int size;
    private int stoneCount;

    public Board( int size) {
        if ( size <= 0 ) {throw new IllegalArgumentException("棋盘尺寸必须大于0" + "当前：" +  size);}
        this.size = size;
        this.grid = new Piece[size][size];
        this.stoneCount = 0;
        fillAll(Piece.EMPTY);
    }

    public int getSize() {
        return size;
    }
    public boolean inBounds(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }
    public Piece get(int row, int col) {
        if (!inBounds(row, col)) {
            throw new IndexOutOfBoundsException("坐标越界:(" + row + "," + col + "),有效范围0~" + (size - 1));
        }
        return grid[row][col];
    }
    public boolean place(int row, int col, Piece piece) {
        if (!inBounds(row, col)) {
            return false;
        }
        if (piece == Piece.EMPTY || piece == null) {
            return false;
        }
        if (grid[row][col] != Piece.EMPTY) {
            return false;
        }
        grid[row][col] = piece;
        stoneCount++;
        return true;
    }
    public boolean isFull() {
        return stoneCount == size * size;
    }

    public void clear() {
        fillAll(Piece.EMPTY);
        stoneCount = 0;
    }
    private void fillAll(Piece piece) {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[row][col] = piece;
            }
        }
    }
}
