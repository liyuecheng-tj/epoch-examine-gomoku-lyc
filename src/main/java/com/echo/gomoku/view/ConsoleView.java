package com.echo.gomoku.view;
import com.echo.gomoku.model.Board;
import com.echo.gomoku.model.Piece;

public class ConsoleView {
    //格子之间的固定间距
    private static final String CELL_GAP = "  ";
    //行号的显示宽度
    private static final int ROW_LABEL_WIDTH = 2;
    //列头缩进：必须等于
    private static final String INDENT = "    ";
    //统一提示前缀
    private static final String HINT = "【提示】";
    public void showWelcome() {
        System.out.println("========================================");
        System.out.println("         控制台双人对战五子棋");
        System.out.println("========================================");
        System.out.println("规则：黑棋(X) 先行，双方轮流落子；");
        System.out.println("      横、竖、正斜、反斜任一方向先连成");
        System.out.println("      5 子（含 5 子以上）者获胜；");
        System.out.println("      棋盘下满且无人连成 5 子则判平局");
        System.out.println("坐标：列字母 + 行数字，例如 H8");
        System.out.println();
    }
    public void render(Board board) {
        System.out.print(buildBoard(board));
    }

    String buildBoard(Board board) {
        int size = board.getSize();
        StringBuilder sb = new StringBuilder();
        sb.append(INDENT);
        for (int col = 0; col < size; col++) {
            sb.append((char) ('A' + col)).append(CELL_GAP);
        }
        sb.append(System.lineSeparator()).append(System.lineSeparator());
        for (int row = 0; row < size; row++) {
            sb.append(String.format("%" + ROW_LABEL_WIDTH + "d", row + 1)).append(CELL_GAP);
            for (int col = 0; col < size; col++) {
                sb.append(board.get(row, col).getSymbol()).append(CELL_GAP);
            }
            sb.append(System.lineSeparator());
        }
        sb.append(System.lineSeparator());
        return sb.toString();
    }

    public void showMessage(String message) {
        System.out.println(HINT + message);
    }

    public void showTurn(Piece current) {
        System.out.println("轮到 " + labelOf(current) + " 落子。");
    }


    public void showResult(Piece winner) {
        System.out.println();
        System.out.println("=== " + labelOf(winner) + " 获胜！ ===");
        System.out.println();
    }

    public void showDraw() {
        System.out.println();
        System.out.println("=== 棋盘已满，本局平局。 ===");
        System.out.println();
    }

    public void showGoodbye() {
        System.out.println();
        System.out.println("感谢游玩，再见。");
    }

    private String labelOf(Piece piece) {
        switch (piece) {
            case BLACK:
                return "黑棋(X)";
            case WHITE:
                return "白棋(O)";
            default:
                return "空位";
        }
    }
}