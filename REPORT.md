# 软件工程实训任务一：代码规范与标注

## 一、样例工程结构分析

### 1. 工程概况

World of Zuul 是一个基于控制台的文本冒险游戏。玩家在由房间组成的迷宫中移动，通过输入命令查看帮助、切换房间或退出游戏。样例工程共有 5 个房间和 3 条可用命令（`go`、`quit`、`help`），全部源代码位于 `src/cn/edu/whut/sept/zuul/` 包下，共 6 个 Java 类：`Main`、`Game`、`Parser`、`CommandWords`、`Command`、`Room`。

我在本地 IntelliJ IDEA 中打开从远程仓库克隆的工程，运行 `cn.edu.whut.sept.zuul.Main`，依次输入 `help`、`go east`、`go west`、`quit`，程序按提示输出欢迎信息、当前房间描述、命令列表与房间切换结果，最后输出告别信息并结束。

### 2. UML 类图

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class Game {
        -Parser parser
        -Room currentRoom
        +Game()
        +play() void
        -createRooms() void
        -printWelcome() void
        -processCommand(Command command) boolean
        -printHelp() void
        -goRoom(Command command) void
        -quit(Command command) boolean
    }

    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser()
        +getCommand() Command
        +showCommands() void
    }
    class CommandWords {
        -String[] validCommands
        +CommandWords()
        +isCommand(String aString) boolean
        +showAll() void
    }
    class Command {
        -String commandWord
        -String secondWord
        +Command(String firstWord, String secondWord)
        +getCommandWord() String
        +getSecondWord() String
        +isUnknown() boolean
        +hasSecondWord() boolean
    }
    class Room {
        -String description
        -HashMap~String, Room~ exits
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +getShortDescription() String
        +getLongDescription() String
        -getExitString() String
        +getExit(String direction) Room
    }

    Main --> Game : 创建并调用 play()
    Game --> Parser : 创建并持有
    Game --> Room : 创建并持有 currentRoom
    Game ..> Command : 接收并判断
    Parser --> CommandWords : 持有并校验命令字
    Parser ..> Command : 创建
    Room --> Room : exits 指向邻接房间
```

图中实线箭头表示对象之间的创建或持有关系，虚线箭头表示方法调用中的使用关系（依赖）。`Room` 到自身的箭头表示 `exits` 中存放的仍是 `Room` 对象，房间之间通过出口引用连成图结构。

### 3. 类的职责与部件组成

| 类 | 职责 | 主要成员 |
|---|---|---|
| `Main` | 程序入口，创建 `Game` 实例并调用 `play()` | `main` |
| `Game` | 游戏主控类：创建并连接所有房间、维护 `currentRoom`、运行命令循环、执行各命令 | `parser`、`currentRoom`、`createRooms()`、`play()`、`printWelcome()`、`processCommand()`、`printHelp()`、`goRoom()`、`quit()` |
| `Parser` | 读取终端输入的一行文本，按空格切词，调用 `CommandWords` 校验后生成 `Command` 对象 | `commands`、`reader`、`getCommand()`、`showCommands()` |
| `CommandWords` | 保存合法命令字数组，提供命令字判断与列表输出 | `validCommands`（静态常量数组）、`isCommand()`、`showAll()` |
| `Command` | 封装解析后的命令字和第二个词，提供未知命令与第二个词是否存在的判断 | `commandWord`、`secondWord`、`isUnknown()`、`hasSecondWord()` |
| `Room` | 表示一个房间，保存房间描述与「方向—邻接房间」映射，提供出口查询和描述输出 | `description`、`exits`、`setExit()`、`getExit()`、`getShortDescription()`、`getLongDescription()`、`getExitString()` |

### 4. 房间连接关系

`Game.createRooms()` 创建 5 个房间并设置出口，起点为 `outside`：

| 房间 | 描述 | 出口 |
|---|---|---|
| `outside` | outside the main entrance of the university | east → theater，south → lab，west → pub |
| `theater` | in a lecture theater | west → outside |
| `pub` | in the campus pub | east → outside |
| `lab` | in a computing lab | north → outside，east → office |
| `office` | in the computing admin office | west → lab |

各出口均成对设置，形成双向通道，共 4 组：`outside ↔ theater`、`outside ↔ lab`、`outside ↔ pub`、`lab ↔ office`。

### 5. 程序执行流程

1. `Main.main()` 创建 `Game`；`Game` 构造器调用 `createRooms()` 建好 5 个房间及出口，并创建 `Parser`。
2. `Game.play()` 调用 `printWelcome()`，输出欢迎信息和起点房间的长描述（房间描述与 `Exits:` 出口列表）。
3. 主循环每轮调用 `parser.getCommand()`：读取一行输入，拆出前两个词；若第一个词在 `CommandWords.validCommands` 中，则生成包含该命令字的 `Command`，否则生成命令字为 `null` 的 `Command`。
4. `Game.processCommand()` 先判断 `isUnknown()`，再用 `equals` 依次匹配 `help`、`go`、`quit`：
   - `help` 调用 `printHelp()`，输出说明文字并通过 `parser.showCommands()` 打印命令列表；
   - `go` 调用 `goRoom()`，缺少第二个词时提示 "Go where?"；否则用 `currentRoom.getExit(direction)` 查询出口，若无出口提示 "There is no door!"，若有则更新 `currentRoom` 并输出新房间描述；
   - `quit` 调用 `quit()`，若附带第二个词提示 "Quit what?" 并继续游戏，否则返回 `true` 结束循环。
5. 循环结束后打印 "Thank you for playing. Good bye."，程序退出。

对照项目代码说明中的类职责与类图（图 7-1）核对，除模板新增的 `Main` 入口类外，其余 5 个类的划分和依赖关系一致。

## 二、设计缺陷分析与改进

### 1. 隐性耦合实验与现象记录

在原样例工程中，合法命令字集中写在 `CommandWords.validCommands` 中，而命令的实际分派写在 `Game.processCommand()` 的 `if / else if` 链中，两处必须同步修改。

为验证这一缺陷，我在原始代码上仅向 `CommandWords.validCommands` 临时加入 `"look"`，不改 `Game.java`，重新编译后运行程序，依次输入 `help`、`look`、`quit`。实际输出如下：

- `help` 输出的命令列表中已经出现 `look`：`go  quit  help  look`；
- 输入 `look` 后，程序没有输出任何房间或物品信息，直接回到提示符 `> `，接着执行了 `quit`。

运行现象截图见 `screenshots/real-exp1-hidden-coupling.png`（真实控制台窗口截图）。该现象说明：`Parser` 已把 `look` 判为合法命令，但 `processCommand` 中没有对应分支，命令被静默忽略；程序仍能正常编译，错误只在运行时暴露。这属于项目代码说明 7.9 节（印刷页 165）所说的隐性耦合。实验结束后已恢复 `CommandWords.java` 的原始内容。

此外还观察到两处可改进之处：
- `Room.getExitString()` 在循环中使用字符串 `+=` 拼接，并直接遍历 `HashMap.keySet()`，出口显示顺序不固定；
- `printHelp()` 的帮助文字与命令分派逻辑一同写在 `Game` 中，命令相关逻辑分散在多个类里，不符合局部化原则。

### 2. 改进方案：命令表与命令类

针对 `processCommand()` 的 `if` 链膨胀问题，我采用命令模式进行重构：

1. 新增 `CommandAction` 接口，声明 `boolean execute(Game game, Command command)`，返回值表示是否结束游戏；
2. 将原 `Game` 中的 `printHelp()`、`goRoom()`、`quit()` 逻辑分别抽取为 `HelpCommand`、`GoCommand`、`QuitCommand`，连同扩充命令一起实现 `CommandAction`；
3. `CommandWords` 由原先保存静态命令字数组改为保存 `Map<String, CommandAction>`，在构造器中统一注册命令字与执行对象，同时提供 `isCommand()`（供 `Parser` 校验）和 `getAction()`（供 `Game` 分派）；`Parser` 增加 `getCommands()` 暴露该表；
4. `processCommand()` 改为：先判断 `isUnknown()`，再通过 `parser.getCommands().getAction(commandWord)` 取出命令对象并调用 `execute()`；若查不到则输出 "I don't know what you mean..."；
5. `Game` 提供 `getParser()`、`getCurrentRoom()`、`setCurrentRoom()`、`getPlayer()`、`getHistory()`、`getStartRoom()` 供命令类访问状态。

这样命令字校验与命令执行对象共用同一张注册表，新增命令时只需新建一个实现 `CommandAction` 的类并在 `CommandWords` 构造器中添加一行 `register(...)`，不必再同时修改命令词表和 `processCommand()`。命令执行类与 `Game` 的关系如下：

```mermaid
classDiagram
    class Game {
        -Parser parser
        -Room currentRoom
        -Player player
        -Deque~Room~ history
        -processCommand(Command) boolean
    }
    class Parser {
        -CommandWords commands
        +getCommand() Command
        +getCommands() CommandWords
    }
    class CommandWords {
        -Map~String, CommandAction~ actions
        +CommandWords()
        +register(String, CommandAction) void
        +isCommand(String) boolean
        +getAction(String) CommandAction
        +showAll() void
    }
    class CommandAction {
        <<interface>>
        +execute(Game, Command) boolean
    }
    class HelpCommand
    class GoCommand
    class QuitCommand
    class LookCommand
    class BackCommand
    class TakeCommand
    class DropCommand
    class ItemsCommand
    class EatCookieCommand

    Game --> Parser
    Parser --> CommandWords
    CommandWords --> CommandAction : 注册并查表调用
    CommandAction <|.. HelpCommand
    CommandAction <|.. GoCommand
    CommandAction <|.. QuitCommand
    CommandAction <|.. LookCommand
    CommandAction <|.. BackCommand
    CommandAction <|.. TakeCommand
    CommandAction <|.. DropCommand
    CommandAction <|.. ItemsCommand
    CommandAction <|.. EatCookieCommand
```

同时把 `Room.exits`、`Room.items` 与 `Player.items` 改为 `LinkedHashMap`，`getExitString()` 改用 `StringBuilder` 拼接，使出口与物品的输出顺序保持稳定并减少临时字符串对象。

### 3. 重构后的回归验证

重构完成后，输入 `help`、`go east`、`go north`、`go`、`quit something`、`quit` 验证原有行为，输出分别为：命令列表、`theater` 房间描述、"There is no door!"、"Go where?"、"Quit what?" 与告别信息，与重构前一致。运行现象截图见 `screenshots/real-exp2-refactor-regression.png`（真实控制台窗口截图）。

## 三、功能扩充实现说明

按照任务要求，完成了 3 项扩充：房间物品与 `look` 命令、高级 `back` 命令、`Player` 类与 `take` / `drop` / `items` / `eat cookie` 命令。

### 1. 扩充一：房间物品与 look 命令

- 新增 `Item` 类，包含名称 `name`、描述 `description` 和重量 `weight`，提供 `getLongDescription()` 输出单件物品信息。
- `Room` 新增 `Map<String, Item> items` 及 `addItem()`、`getItem()`、`removeItem()`、`getItems()`、`getItemCount()`、`getTotalItemWeight()` 方法，使一个房间可存放任意数量的物件。
- `Game.createRooms()` 为 5 个房间各放置一件普通物件（key、book、coin、laptop、paper）。
- 新增 `LookCommand`，打印 `currentRoom.getLongDescription()` 与房间内所有物件及总重量；房间无物件时输出 "There is nothing here."。

### 2. 扩充二：高级 back 命令

- `Game` 新增 `Deque<Room> history` 记录移动前的房间，每次 `GoCommand` 成功切换房间前把旧房间压栈。
- 新增 `BackCommand`，弹出栈顶房间并切换过去，同时同步 `player.currentRoom`；当回退到起点 `startRoom` 时清空历史栈，再次输入 `back` 输出 "You are already at the starting room."。
- 连续使用 `back` 即可逐层回退多个房间，直到回到游戏起点。

### 3. 扩充三：Player 类与物品操作命令

- 新增 `Player` 类，保存姓名、当前房间、随身物品 `Map<String, Item>` 和负重上限 `weightLimit`（初始 20），提供 `getTotalWeight()`、`canCarry()`、`increaseWeightLimit()`、`addItem()`、`removeItem()`、`removeAllItems()` 等方法。
- `TakeCommand`：按名称从当前房间拾取物件，拾取前用 `canCarry()` 判断总重量是否超过上限；超重时输出 "Too heavy! ..." 且不改变房间与玩家状态。
- `DropCommand`：按名称丢弃一件物品回当前房间，或输入 `drop all` 丢弃全部物品。
- `ItemsCommand`：分别打印当前房间内所有物件及总重量、玩家随身携带的所有物件及总重量与负重上限。
- `EatCookieCommand`：在 `Game.createRooms()` 中用 `Random` 随机选一个房间放置名称为 `cookie` 的魔法饼干（重量 1）；玩家拾取后输入 `eat cookie` 可吃掉饼干，负重上限增加 10，并输出新的上限。为便于复现实验，`Game` 支持通过系统属性 `zuul.seed` 固定随机种子，未设置时每局仍随机放置。

扩充后的全部类关系如下：

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class Game {
        -Parser parser
        -Room currentRoom
        -Room startRoom
        -Player player
        -Deque~Room~ history
        +play() void
        -processCommand(Command) boolean
    }
    class Parser {
        -CommandWords commands
        -Scanner reader
        +getCommand() Command
        +getCommands() CommandWords
    }
    class CommandWords {
        -Map~String, CommandAction~ actions
        +register(String, CommandAction) void
        +isCommand(String) boolean
        +getAction(String) CommandAction
        +showAll() void
    }
    class Command {
        -String commandWord
        -String secondWord
        +isUnknown() boolean
    }
    class CommandAction {
        <<interface>>
        +execute(Game, Command) boolean
    }
    class Room {
        -String description
        -Map~String, Room~ exits
        -Map~String, Item~ items
        +getExit(String) Room
        +addItem(String, Item) void
    }
    class Item {
        -String name
        -String description
        -int weight
    }
    class Player {
        -String name
        -Room currentRoom
        -Map~String, Item~ items
        -int weightLimit
        +canCarry(Item) boolean
    }
    class HelpCommand
    class GoCommand
    class QuitCommand
    class LookCommand
    class BackCommand
    class TakeCommand
    class DropCommand
    class ItemsCommand
    class EatCookieCommand

    Main --> Game
    Game --> Parser
    Game --> Room
    Game --> Player
    Game ..> Command
    Parser --> CommandWords
    CommandWords --> CommandAction : 注册并查表调用
    Parser ..> Command
    Room --> Room : exits
    Room --> Item : items
    Player --> Item : items
    CommandAction <|.. HelpCommand
    CommandAction <|.. GoCommand
    CommandAction <|.. QuitCommand
    CommandAction <|.. LookCommand
    CommandAction <|.. BackCommand
    CommandAction <|.. TakeCommand
    CommandAction <|.. DropCommand
    CommandAction <|.. ItemsCommand
    CommandAction <|.. EatCookieCommand
```

### 4. 综合运行演示

使用固定种子 `zuul.seed=2026`（该局魔法饼干位于 `office`）依次执行下列操作，运行现象截图见 `screenshots/real-exp3-extensions.png`（真实控制台窗口截图），完整输出文本见 `screenshots/exp3-transcript.txt`：

1. `help` 输出 9 条命令；`look` 与 `items` 显示起点房间物品 `key`（重量 3）及玩家初始负重 0/20；
2. `take key`、`go east`、`take book` 后，玩家携带 key 与 book 共重 11；
3. `go south` 到 `lab` 后执行 `take laptop`（重量 15），输出 "Too heavy! You are carrying 11 and the limit is 20."，玩家负重仍为 11，说明超重时状态未被修改；
4. `go east` 到 `office` 后连续执行 3 次 `back`，依次回到 `lab`、`outside`，第三次输出 "You are already at the starting room."，说明逐层回退到起点后停止；
5. `go south`、`go east` 再次到达 `office`，`look` 显示 `paper` 与 `cookie`；`take cookie`、`eat cookie` 后输出 "You ate the magic cookie. Your weight limit is now 30."；
6. `go west` 回 `lab` 后再执行 `take laptop` 成功，`items` 显示携带总重量 26、上限 30；`drop book` 与 `drop all` 后房间物品总重量恢复为 26，玩家携带为 0。

## 四、源代码标注

按 Javadoc 规范对全部源代码完成标注，包括新引入的 `CommandAction`、`Item`、`Player` 及 9 个命令实现类，以及原有的 `Main`、`Game`、`Parser`、`CommandWords`、`Command`、`Room` 六个类。包说明单独写在 `package-info.java` 中。

标注遵循以下结构：`package` 声明与 `import` 在前，类注释紧邻类声明，包含职责说明、`@author` 与 `@version`；方法注释写明功能、`@param` 与 `@return`；默认构造器也补充了说明。使用 JDK 的 `javadoc` 工具生成 API 文档时，全部 18 个类（连同 `package-info.java` 共 19 个源文件）均无错误、无警告。

## 五、单元测试

在 `src/test/cn/edu/whut/sept/zuul/GameTest.java` 中编写了 10 个 JUnit 4 测试用例，依赖的 `junit-4.13.2.jar` 与 `hamcrest-core-2.2.jar` 放在项目 `lib/` 目录中。测试通过重定向 `System.in` 与 `System.out` 驱动 `Game.play()`，并使用系统属性 `zuul.seed=2026` 固定魔法饼干的位置，使结果可复现。

| 测试方法 | 覆盖内容 |
|---|---|
| `testRoomExitsAndItems` | 房间出口设置与查询、物品增删及总重量统计 |
| `testParserWithValidAndUnknownCommands` | 合法命令、未知命令与空输入的解析结果 |
| `testGoCommandUpdatesRoomAndHistory` | `go` 切换房间、历史栈记录与玩家当前房间同步 |
| `testBackCommandReturnsToStart` | 连续 `back` 逐层回退至起点并清空历史栈 |
| `testPlayerWeightLimitAndOverweightTake` | 拾取超重时拒绝并保持状态不变 |
| `testEatCookieRaisesWeightLimit` | 拾取并吃掉魔法饼干后负重上限由 20 提升至 30 |
| `testDropAndDropAll` | 按名称丢弃与 `drop all` 全丢后物品归属与总重量 |
| `testCommandWordsAndActionsShareOneRegistry` | 命令字校验与命令执行对象来自同一注册表，验证隐性耦合已消除 |
| `testLookCommandListsRoomItems` | `look` 输出房间物件清单及总重量 |
| `testItemsCommandPrintsRoomAndPlayerWeights` | `items` 同时输出房间与玩家随身物件及总重量 |

使用 JUnitCore 运行全部测试，结果 `OK (10 tests)`，全部通过。
