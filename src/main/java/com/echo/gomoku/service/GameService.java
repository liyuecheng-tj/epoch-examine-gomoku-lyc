package com.echo.gomoku.service;

import com.echo.gomoku.model.Board;
import com.echo.gomoku.model.Piece;
import com.echo.gomoku.util.Constants;
import com.echo.gomoku.util.InputReader;
import com.echo.gomoku.view.ConsoleView;

import java.util.NoSuchElementException;

public class GameService {

    private final Board board;
    private final ConsoleView view;
    private final InputReader input;
    private final WinChecker winChecker;

    //当前行动方。每局开始时重置为黑棋
    private Piece current;

    public GameService() {
        this(new Board(Constants.BOARD_SIZE),
                new ConsoleView(),
                new InputReader(),
                new WinChecker());
    }

    GameService(Board board, ConsoleView view, InputReader input, WinChecker winChecker) {
        this.board = board;
        this.view = view;
        this.input = input;
        this.winChecker = winChecker;
    }

    public void start() {
        view.showWelcome();
        try {
            boolean playAgain = true;
            while (playAgain) {
                playOneGame();
                playAgain = input.readYesNo("是否再来一局？(y/n)：");
            }
        } catch (NoSuchElementException e) {
            view.showMessage("输入已结束，程序退出。");
        }
        view.showGoodbye();
    }

    private void playOneGame() {
        board.clear();
        current = Piece.BLACK;

        while (true) {
            view.render(board);
            view.showTurn(current);

            int[] position = input.readMove(board.getSize());
            int row = position[0];
            int col = position[1];

            if (!board.place(row, col, current)) {
                view.showMessage("该位置已有棋子，请重新选择。");
                continue;
            }

            boolean win = winChecker.isWin(board, row, col);
            boolean full = board.isFull();

            if (win || full) {
                view.render(board);
                if (win) {
                    view.showResult(current);
                } else {
                    view.showDraw();
                }
                return;
            }

            current = current.opposite();
        }
    }
}
