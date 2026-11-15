# 控制台双人对战五子棋

> 回声实验室 2026 年秋季 Java 方向招新 · 阶段性考核项目
> 选题：选项二 · 控制台双人对战五子棋

一个在标准控制台运行的、双人轮流落子的五子棋程序，采用分层结构实现，具备完整的输入防御与回合闭环。

---

## 一、项目名称与选题

| 项 | 内容 |
| --- | --- |
| 项目名称 | 控制台双人对战五子棋 |
| 对应选题 | 选项二：控制台双人对战五子棋 |
| 运行环境 | JDK 17+，标准控制台（Windows Terminal / PowerShell / CMD） |
| 交互方式 | 键盘输入坐标，文本渲染棋盘 |

**游戏规则**

1. 棋盘 15×15，行号 `1~15`，列号 `A~O`。
2. 黑棋先行，双方轮流落子，每步只能落在空白格上。
3. 横、竖、正斜、反斜任一方向率先连成 5 子（含 5 子以上）者获胜。
4. 棋盘 225 格全部落满且无人连成 5 子时，判定为平局。
5. 每局结束后可选择「再来一局」或「退出程序」。

---

## 二、系统架构与主要类职责

### 2.1 包结构

```text
gomoku/
├── .gitignore
├── README.md
└── src/main/java/com/echo/gomoku/
    ├── Main.java                    程序入口
    ├── model/
    │   ├── Piece.java               棋子状态枚举
    │   ├── Board.java               棋盘模型与状态查询
    │   └── Move.java                一步棋的记录（不可变）
    ├── service/
    │   ├── GameService.java         对局流程控制
    │   └── WinChecker.java          胜负判定算法
    ├── view/
    │   └── ConsoleView.java         控制台渲染与输出
    └── util/
        ├── InputReader.java         健壮输入解析
        └── Constants.java           全局常量
```

分层思路：`model` 只存数据与状态，`service` 负责规则与流程，`view` 负责所有输出，`util` 提供通用能力。**各层之间单向依赖**：`view` 可以读 `model`，但 `model` 不感知 `view`；`WinChecker` 只接收棋盘、只返回布尔值，不打印也不修改棋盘。

### 2.2 主要类职责

| 类 | 所在包 | 职责 |
| --- | --- | --- |
| `Main` | 根 | 程序入口，仅负责装配并启动 `GameService`，不含任何业务逻辑 |
| `Piece` | `model` | 定义 `EMPTY` / `BLACK` / `WHITE` 三种棋子状态及其显示符号，提供取反方法 |
| `Board` | `model` | 持有 15×15 二维数组，提供落子、判空、判满、清空、边界检查等能力；内部状态全部私有 |
| `Move` | `model` | 记录一步棋的行、列、棋子与手数，字段不可变，供日志与悔棋使用 |
| `GameService` | `service` | 控制一局棋的完整流程：渲染、读输入、落子、调用判定、切换回合、处理再来一局 |
| `WinChecker` | `service` | 以最近落子的坐标为中心，向四个轴向双向延伸计数，判断是否达成五连 |
| `ConsoleView` | `view` | 集中承担全部控制台输出：欢迎语、棋盘渲染、回合提示、结果宣告 |
| `InputReader` | `util` | 唯一读取键盘的类，负责把原始字符串解析为合法坐标，所有解析异常就地消化并重读 |
| `Constants` | `util` | 集中存放棋盘尺寸、连子数等不可变常量 |

### 2.3 坐标与符号约定

| 层 | 约定 |
| --- | --- |
| 玩家输入 | `H8` 或 `h 8`（列字母 + 行号，大小写与空格均容错） |
| 界面显示 | 列 `A~O`，行 `1~15`，与输入一致 |
| 程序内部 | `grid[row][col]`，行列均为 `0~14`，换算只在 `InputReader` 中完成一次 |

| 符号 | 含义 |
| --- | --- |
| `+` | 空位 |
| `X` | 黑棋 |
| `O` | 白棋 |

> 说明：三种符号均选用单宽 ASCII 字符，以保证在不同终端与字体下棋盘列宽固定、渲染不错位。

---

## 三、编译与运行指南

### 3.1 环境要求

- JDK 17 或更高版本

验证环境：

```bash
java -version
javac -version
```

### 3.2 使用 IntelliJ IDEA 运行

1. `File → Open`，选择项目根目录 `gomoku`。
2. 等待索引完成，确认 `Project Structure → SDK` 已选择 JDK 17+。
3. 打开 `src/main/java/com/echo/gomoku/Main.java`，点击 `main` 方法左侧的运行按钮。
4. 在下方 `Run` 窗口控制台中进行交互。

### 3.3 命令行编译运行

在项目根目录执行（Windows PowerShell）：

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
java -cp out com.echo.gomoku.Main
```

macOS / Linux：

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out com.echo.gomoku.Main
```

> `-encoding UTF-8` 不可省略，否则源码中的中文提示在 GBK 默认编码下会编译失败或输出乱码。

### 3.4 操作说明与运行示例

| 操作 | 输入 |
| --- | --- |
| 落子 | `H8`（列字母 + 行号，可写 `h 8`） |
| 再来一局 | `y` |
| 退出程序 | `n` |

```text
    A  B  C  D  E  F  G  H  I  J  K  L  M  N  O

 1  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 2  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 3  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 4  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 5  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 6  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 7  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +
 8  +  +  +  +  +  +  +  +  +  +  +  +  +  +  +

轮到 黑棋(X) 落子，请输入坐标（如 H8）：H8

...
```

**输入防御**：程序对空输入、非数字行号、超出 `A~O` 的列字母、超出 `1~15` 的行号、无关符号等情况均给出明确提示并要求重新输入，不会因非法输入抛出异常或退出。

---

## 四、遇到的困难与解决方案

### 困难一：胜负判定漏判（只扫单向）

- **现象**：横向连子只有在最新一颗落在最左端时才判胜，落在中间或右端时程序不结束。
- **定位**：`WinChecker` 最初只沿 `(0,1)` 正方向累加，忽略了落子左侧已有的同色棋子。
- **解决**：改为以落子点为中心**双向延伸**，正方向与反方向各计一次，总数 `>= 5` 即判胜。

### 困难二：越界导致程序崩溃

- **现象**：在边界格（如 `A1`、`O15`）落子并形成连子时，偶尔抛出 `ArrayIndexOutOfBoundsException`。
- **定位**：扫描时先取值再判断边界，`while` 条件中 `board.get()` 写在 `inBounds()` 之前。
- **解决**：调整短路顺序为 `inBounds(x, y) && get(x, y) == piece`，越界即停止延伸。

### 困难三：输入解析引发异常与死循环

- **现象**：输入字母后程序直接抛 `InputMismatchException`；改用 `nextInt()` 后又出现读到空字符串的问题。
- **定位**：`Scanner.nextInt()` 既不消费换行符，遇到类型不符又直接抛异常，后续 `nextLine()` 读到残留的空行。
- **解决**：统一改为 `nextLine()` 读整行，再用 `Integer.parseInt()` 并捕获 `NumberFormatException`，配合 `while` 循环持续重试。
