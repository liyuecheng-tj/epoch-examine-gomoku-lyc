package com.echo.gomoku.util;

import java.util.Scanner;

public class InputReader {

    private static final String HINT = "【提示】";

    private final Scanner scanner;

    public InputReader() {
        this(new Scanner(System.in));
    }

    InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public int[] readMove(int boardSize) {
        if (boardSize <= 0 || boardSize > 26) {
            throw new IllegalArgumentException("棋盘边长必须在 1~26 之间，当前为：" + boardSize);
        }
        char maxColumn = (char) ('A' + boardSize - 1);

        while (true) {
            System.out.print("请输入坐标（如 H8）：");
            System.out.flush();

            String raw = scanner.nextLine();
            String input = raw.trim().replace(" ", "").toUpperCase();

            // 空输入
            if (input.isEmpty()) {
                System.out.println(HINT + "输入不能为空，请重新输入。");
                continue;
            }

            // 长度不合理
            if (input.length() < 2 || input.length() > 3) {
                System.out.println(HINT + "格式错误，正确格式为「列字母 + 行号」，如 H8 或 O15。");
                continue;
            }

            char column = input.charAt(0);

            // 用户把行号写在前面了
            if (column >= '0' && column <= '9') {
                System.out.println(HINT + "列字母应写在前面，例如 H8（H 表示列，8 表示行）。");
                continue;
            }

            // 列字母超出棋盘范围
            if (column < 'A' || column > maxColumn) {
                System.out.println(HINT + "列号必须在 A~" + maxColumn + " 之间，请重新输入。");
                continue;
            }

            // 行号部分不是数字
            int rowNumber;
            try {
                rowNumber = Integer.parseInt(input.substring(1));
            } catch (NumberFormatException e) {
                System.out.println(HINT + "行号必须是数字，正确格式如 H8。");
                continue;
            }

            // 行号超出棋盘范围
            if (rowNumber < 1 || rowNumber > boardSize) {
                System.out.println(HINT + "行号必须在 1~" + boardSize + " 之间，请重新输入。");
                continue;
            }

            return new int[]{rowNumber - 1, column - 'A'};
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            System.out.flush();

            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Y") || input.equals("YES")) {
                return true;
            }
            if (input.equals("N") || input.equals("NO")) {
                return false;
            }
            System.out.println(HINT + "请输入 y 或 n。");
        }
    }
    public void close() {
        scanner.close();
    }
}