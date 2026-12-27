# 软件工程实践（一）报告：World-of-Zuul 样例工程分析与功能扩充

姓名：田传玺　学号：1024005001　班级：软件工程2402　指导教师：唐祖锴

项目仓库：https://github.com/TCX-Git/world-of-zuul-1-template

## 一、项目概述

本项目以 Java 语言实现的文本冒险游戏 World-of-Zuul 样例工程为对象，完成了以下工作：

- 分析样例工程的代码结构，绘制 UML 类图并补充中文 Javadoc 注释与包说明；
- 识别 `Game.processCommand()` 中 if-else 命令分派的设计缺陷，使用命令模式进行重构；
- 完成物品系统与 `look` 命令、`back` 回退命令、`Player` 玩家类与背包负重系统（`take`/`drop`/`items`、随机魔法饼干与 `eat cookie`）等功能扩展；
- 配置 Maven 与 JUnit 5，编写 6 个测试类共 40 个单元测试用例；
- 按功能节点分多次提交并推送到 GitHub，保留开发过程记录。

## 二、样例工程代码结构分析

### 2.1 工程组成

工程核心代码位于 `cn.edu.whut.sept.zuul` 包，源码在 `src/` 目录，单元测试在 `test/` 目录，根目录提供 `pom.xml`。最终工程包含 18 个 Java 类及 `package-info.java`。

| 类 | 职责 |
| --- | --- |
| `Main` | 程序入口，创建 `Game` 并调用 `play()` |
| `Game` | 游戏主控：创建房间、初始物品、玩家和解析器，持有 `Parser`、`Player`、`Random`，驱动主循环 |
| `Parser` | 从标准输入读取一行文本，拆分为命令词和第二个单词 |
| `CommandWords` | 命令注册表与工厂：保存命令词到命令构造函数的映射，创建命令对象并输出命令列表 |
| `Command` | 抽象命令基类，保存可选的第二个单词并定义抽象方法 `execute(Game game)` |
| `GoCommand` | 处理 `go <方向>`，移动到相邻房间 |
| `BackCommand` | 处理 `back`，沿房间历史栈逐层回退 |
| `LookCommand` | 处理 `look`，查看当前房间描述、出口与物品 |
| `TakeCommand` | 处理 `take <物品>`，拾取房间物品并检查负重 |
| `DropCommand` | 处理 `drop <物品>` 与 `drop all`，将背包物品放回房间 |
| `ItemsCommand` | 处理 `items`，列出房间与背包物品及重量 |
| `EatCommand` | 处理 `eat cookie`，吃掉魔法饼干并提升负重上限 |
| `QuitCommand` | 处理 `quit`，结束游戏 |
| `HelpCommand` | 处理 `help`，输出帮助与命令列表 |
| `UnknownCommand` | 处理无法识别的命令词 |
| `Player` | 玩家：姓名、当前房间、房间历史、背包物品、负重上限 |
| `Room` | 房间：描述、出口映射、物品集合 |
| `Item` | 物品：名称、描述、重量 |

### 2.2 UML 类图

```mermaid
classDiagram
    class Main {
        +main(args) void
    }
    class Game {
        -Parser parser
        -Player player
        -Random random
        +Game()
        +getPlayer() Player
        +showCommands() void
        +play() void
    }
    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser()
        +getCommand() Command
        +showCommands() void
    }
    class CommandWords {
        -Map~String, Function~ commands
        +CommandWords()
        +isCommand(String word) boolean
        +createCommand(String commandWord, String secondWord) Command
        +showAll() void
    }
    class Command {
        <<abstract>>
        -String secondWord
        +getSecondWord() String
        +hasSecondWord() boolean
        +execute(Game game) boolean
    }
    class GoCommand
    class BackCommand
    class LookCommand
    class TakeCommand
    class DropCommand
    class ItemsCommand
    class EatCommand
    class QuitCommand
    class HelpCommand
    class UnknownCommand
    class Player {
        -String name
        -Room currentRoom
        -Deque~Room~ roomHistory
        -Map~String, Item~ inventory
        -int maxWeight
        +getName() String
        +getCurrentRoom() Room
        +moveTo(Room nextRoom) void
        +goBack() Room
        +getInventory() Collection~Item~
        +getItem(String name) Item
        +hasItem(String name) boolean
        +addItem(Item item) void
        +removeItem(String name) Item
        +getTotalWeight() int
        +canCarry(Item item) boolean
        +getMaxWeight() int
        +increaseMaxWeight(int amount) void
    }
    class Room {
        -String description
        -Map~String, Room~ exits
        -Map~String, Item~ items
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +getExit(String direction) Room
        +getShortDescription() String
        +getLongDescription() String
        +addItem(Item item) void
        +removeItem(String name) Item
        +getItem(String name) Item
        +hasItem(String name) boolean
        +getItems() Collection~Item~
        +getTotalWeight() int
    }
    class Item {
        -String name
        -String description
        -int weight
        +getName() String
        +getDescription() String
        +getWeight() int
        +toString() String
    }

    Main --> Game : 创建并启动
    Game --> Parser : 读取命令
    Game --> Player : 管理玩家
    Game ..> Command : 调用 execute
    Parser --> CommandWords : 创建命令
    CommandWords ..> Command : 实例化
    Command <|-- GoCommand
    Command <|-- BackCommand
    Command <|-- LookCommand
    Command <|-- TakeCommand
    Command <|-- DropCommand
    Command <|-- ItemsCommand
    Command <|-- EatCommand
    Command <|-- QuitCommand
    Command <|-- HelpCommand
    Command <|-- UnknownCommand
    Command ..> Game : execute(game)
    Player --> Room : 当前房间
    Player --> Item : 背包物品
    Room --> Room : 出口
    Room --> Item : 房间物品
```

### 2.3 结构与调用流程说明

- `Main` 创建并启动 `Game`；`Game.createRooms()` 创建 outside、theater、pub、lab、office 五个房间及出口，放置初始物品，随机选择一个房间放入魔法饼干，然后创建 `Player`（起点 outside，负重上限 5）和 `Parser`。
- 主循环中，`Game.play()` 通过 `Parser.getCommand()` 读取输入：`Parser` 拆分命令词和第二个单词，调用 `CommandWords.createCommand()` 创建命令对象，`Game` 调用 `command.execute(this)` 并根据返回值决定是否继续。
- `Room` 与自身形成出口关联（`Map<String, Room>`）并聚合多个 `Item`；`Player` 保存当前房间、房间历史栈和背包；`Item` 保存名称、描述、重量。所有与命令相关的逻辑封装在 `Command` 子类中，`Game` 不再与具体命令耦合。

## 三、设计改进：命令模式重构

### 3.1 原设计的问题

原工程在 `Game.processCommand()` 中使用一串 if-else 按命令词分派：

```java
if (commandWord.equals("help")) {
    printHelp();
}
else if (commandWord.equals("go")) {
    goRoom(command);
}
else if (commandWord.equals("quit")) {
    wantToQuit = quit(command);
}
```

每新增一条命令都要修改 `Game` 并增加分支，违反开闭原则；参数校验、执行逻辑与输出都集中在 `Game` 中，使主控类不断膨胀；命令也无法脱离主循环单独测试。

### 3.2 重构实现

1. `Command` 改为抽象基类，仅保留第二个单词相关方法，并声明抽象方法 `execute(Game game)`（返回 `true` 表示游戏继续，返回 `false` 表示退出）。
2. 每条命令独立成类：`GoCommand`、`BackCommand`、`LookCommand`、`TakeCommand`、`DropCommand`、`ItemsCommand`、`EatCommand`、`QuitCommand`、`HelpCommand`、`UnknownCommand`，将对应逻辑从 `Game` 移入各命令类。
3. `CommandWords` 改为注册表与工厂：使用 `LinkedHashMap<String, Function<String, Command>>` 保存“命令词 → 命令构造函数引用”的映射，`createCommand()` 根据命令词创建命令对象，命令词不合法时返回 `UnknownCommand`；`showAll()` 按注册顺序输出命令列表。
4. `Parser` 只负责读取输入和分词，并调用 `CommandWords.createCommand()`。
5. `Game.play()` 主循环简化为：

   ```java
   Command command = parser.getCommand();
   finished = !command.execute(this);
   ```

   同时删除 `processCommand()` 及旧的 `printHelp()`、`goRoom()`、`quit()` 方法，净减少约 85 行分派代码。

重构分三步提交并逐步验证：先引入 `Command` 抽象、具体命令类和命令工厂并暂时保留旧分派逻辑；再将 `Game` 切换为 `command.execute(this)` 并删除 if-else 分支；最后清理 `getCommandWord()`、`isUnknown()` 等过渡接口，统一子类构造器。每一步都经过编译和冒烟测试，保持行为一致。

### 3.3 扩展新命令的方法

1. 新建继承 `Command` 的子类并实现 `execute(Game game)`；
2. 在 `CommandWords` 构造函数中增加一行注册，例如 `commands.put("look", LookCommand::new);`。

新增命令无需修改 `Game` 的任何分派代码，`help` 展示的命令列表也会自动更新。

## 四、功能扩充实现说明

### 4.1 物品系统与 `look` 命令

- 新增 `Item` 类，包含名称、描述、重量三个 `final` 字段及 getter，`toString()` 输出 `名称 - 描述 (weight 重量)`。
- `Room` 使用 `LinkedHashMap<String, Item>` 保存任意数量物品，提供 `addItem`、`removeItem`、`getItem`、`hasItem`、`getItems`、`getTotalWeight`；同名物品放入时替换原物品，遍历顺序与放入顺序一致。
- `Room.getLongDescription()` 在出口信息之后追加 `Items:` 区域，无物品时显示 `Items: none`，进入房间和 `look` 均可看到物品清单。
- 新增 `LookCommand` 并注册 `look`；`Game.createRooms()` 放置初始物品：theater 的 `script`（重 2）、pub 的 `mug`（重 3）、lab 的 `key`（重 1）。

### 4.2 `back` 回退命令

- `Player` 内部维护 `Deque<Room> roomHistory`；每次通过 `go` 移动时，`moveTo(nextRoom)` 先将当前房间压栈再切换到目标房间。
- `goBack()` 在栈非空时弹出栈顶房间作为当前位置并返回，栈空时返回 `null`。
- `BackCommand` 成功时输出回退后房间的完整描述，栈空时提示 `You are at the start. You can't go back.`；连续使用 `back` 可逐层回退到起点，回退操作本身不会重复压栈。

### 4.3 `Player` 类与背包、负重

- 新增 `Player` 类，保存姓名、当前房间、房间历史栈、背包（`LinkedHashMap<String, Item>`）和负重上限 `maxWeight`（初始为 5）；提供 `getInventory`、`getItem`、`hasItem`、`addItem`、`removeItem`、`getTotalWeight`、`canCarry`、`increaseMaxWeight` 等方法。
- 原 `Game` 中的 `currentRoom` 和房间历史迁移到 `Player`，`Game` 只保留 `getPlayer()` 供命令访问玩家状态。
- `take <物品>`：检查参数、物品是否存在以及 `canCarry(item)`（当前总重量 + 物品重量 ≤ 负重上限），不满足时给出提示，否则从房间移除并放入背包。
- `drop <物品>`：将指定物品放回当前房间；`drop all`：将背包中全部物品放回当前房间。
- `items`：分别输出房间物品清单及总重量、背包物品清单及已负重和负重上限（“已负重 / 上限”）。

### 4.4 魔法饼干与 `eat cookie`

- `Game.createRooms()` 在 outside、theater、pub、lab、office 五个房间中随机选择一个，放入名为 `cookie`、描述为 `a magic cookie`、重量为 1 的魔法饼干。
- `EatCommand` 只接受 `cookie`：未指定物品提示 `Eat what?`，不是饼干提示 `You can't eat ...`，背包中没有提示 `You don't have cookie.`；成功时从背包移除饼干并调用 `player.increaseMaxWeight(5)`，负重上限由 5 提升到 10。

### 4.5 命令一览

| 命令 | 功能 |
| --- | --- |
| `go <方向>` | 沿指定方向移动到相邻房间，并记录房间历史 |
| `back` | 返回上一个访问过的房间，可逐层回退到起点 |
| `look` | 查看当前房间描述、出口与物品 |
| `take <物品>` | 拾取房间内物品，超重时提示 |
| `drop <物品>` | 将指定物品放回当前房间 |
| `drop all` | 将背包全部物品放回当前房间 |
| `items` | 列出房间与背包物品及总重量、负重与上限 |
| `eat cookie` | 吃掉魔法饼干，负重上限增加 5 |
| `quit` | 退出游戏 |
| `help` | 输出帮助信息与命令列表 |

## 五、代码注释与编码规范

- 为所有类、方法、构造器、参数和返回值补充中文 Javadoc 注释，包含 `@param`、`@return`、`@author`、`@version` 等标签，风格与样例工程中 `Game` 类一致；新增 `package-info.java` 提供包级说明。
- 源码使用 UTF-8 编码、4 空格缩进和统一的括号换行风格；类名大驼峰、方法与字段小驼峰、常量全大写加下划线；测试类以 `Test` 结尾，测试方法以 `test` 开头。

## 六、单元测试

- 测试框架使用 JUnit 5（`junit-jupiter` 5.14.4），工程新增 `pom.xml` 配置 `sourceDirectory=src`、`testSourceDirectory=test`，配置 `maven-surefire-plugin` 3.5.2；测试代码位于 `test/cn/edu/whut/sept/zuul/`，可执行 `mvn test` 或在 IDE 中运行。
- 共编写 6 个测试类、40 个测试用例：

| 测试类 | 用例数 | 覆盖内容 |
| --- | ---: | --- |
| `ItemTest` | 4 | 物品名称、描述、重量与 `toString()` |
| `RoomTest` | 7 | 出口、简短/完整描述、物品增删查、总重量、同名替换 |
| `PlayerTest` | 5 | 初始状态、移动与回退、背包增删查、总重量与负重判定、上限提升 |
| `CommandWordsTest` | 4 | 合法命令判断、各命令创建、未知命令、命令列表输出 |
| `ParserTest` | 5 | 带参数/无参数命令、未知命令、空行、多余单词 |
| `CommandTest` | 15 | 全部命令的正常与异常路径，含超重提示、`drop all` 等 |

- 测试策略：每个测试方法通过 `@BeforeEach` 创建全新对象，保证测试隔离；通过替换 `System.in`、捕获 `System.out` 并在 `@AfterEach` 中恢复验证提示文本；魔法饼干测试直接向玩家背包添加 `cookie`，不依赖随机位置。
- 测试结果：40 个用例全部通过，0 个失败、0 个跳过。

## 七、开发过程与版本管理

- 项目按 5 天分阶段完成，每天按功能节点多次提交并推送到 GitHub（`master` 分支）：Day 1 补全 Javadoc 注释；Day 2 完成命令模式重构；Day 3 完成物品系统、`look` 与 `back`；Day 4 完成 `Player`、`take/drop/items` 与魔法饼干、`eat cookie`；Day 5 配置 `pom.xml` 并编写 40 个单元测试。
- 提交信息采用 `类型: 中文描述` 格式（`feat:`、`refactor:`、`docs:`、`test:`、`chore:` 等）；`.gitignore` 忽略 `out/`、`target/`、`.idea/`、`*.iml`、`.DS_Store` 等构建产物与本地文件。
- 项目仓库为 `wutaise/world-of-zuul-1-template` 的 Fork，保留了原模板提交历史，并在此之上记录完整的个人开发过程。

## 八、总结

本次实践完成了样例工程的代码结构分析与 UML 建模、Javadoc 注释、命令模式重构、物品系统与 `look`、`back` 回退、`Player` 与背包负重、`take`/`drop`/`items`、随机魔法饼干与 `eat cookie`、JUnit 5 单元测试及 Git 版本管理。命令模式使 `Game` 与具体命令解耦，新增命令只需增加子类并注册一行；职责分离使房间、物品和玩家状态更加清晰；小步重构与自动化测试保证了每一步修改的正确性。后续可为 `Game` 注入固定种子的 `Random` 便于测试复现，增加输入大小写容错，将地图和物品配置外置，并引入静态检查工具持续约束代码规范。

## 参考文献

[1] 张海藩, 牟永敏. 软件工程导论（第6版）[M]. 北京: 清华大学出版社, 2013.

[2] 阎宏. Java与模式[M]. 北京: 电子工业出版社, 2002.

[3] 李刚. 疯狂Java讲义（第5版）[M]. 北京: 电子工业出版社, 2019.

[4] 朱少民. 软件测试方法和技术（第3版）[M]. 北京: 清华大学出版社, 2014.

[5] 廖雪峰. Git教程[EB/OL]. [2026-12-20]. https://www.liaoxuefeng.com/wiki/896043488029600.

[6] 许晓斌. Maven实战[M]. 北京: 机械工业出版社, 2011.
