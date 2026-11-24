package com.echo.gomoku.model;

public enum Piece {
    EMPTY("+"),BLACK("X"),WHITE("O");

    private final String symbol;
    Piece(String symbol) {
        this.symbol = symbol;
    }
    public String getSymbol() {
        return symbol;
    }
    public Piece opposite() {
        switch (this) {
            case BLACK:return WHITE;
            case WHITE:return BLACK;
            default:return EMPTY;
        }
    }

    public boolean isStone() {
        return this != EMPTY;
    }

    @Override
    public String toString() {
        return name() + "(" + symbol + ")";
    }
}
