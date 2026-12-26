# 软件工程实践（一）实验报告

| 项目 | 内容 |
| --- | --- |
| 学院 | 人工智能学院 |
| 专业 | 软件工程 |
| 班级 | 软件工程2402 |
| 姓名 | 田传玺 |
| 学号 | 1024005001 |
| 指导教师 | 唐祖锴 |
| 日期 | 2026 年 12 月 24 日 |
| 项目仓库 | https://github.com/TCX-Git/world-of-zuul-1-template |

## 1 任务概述

本次软件工程实践（一）以 Java 语言实现的文本冒险游戏 World-of-Zuul 样例工程为对象，围绕个人软件过程完成一个完整的软件维护与扩展项目。项目仓库位于 GitHub（https://github.com/TCX-Git/world-of-zuul-1-template），本地工程目录为 tproject，核心代码位于 cn.edu.whut.sept.zuul 包中。

项目主要内容包括：阅读并分析样例工程结构与设计，绘制 UML 类图；按 Javadoc 规范补全全部类的注释与包说明；针对样例工程中 Game.processCommand() 的 if-else 命令分派缺陷，引入命令模式进行重构；在保持原有玩法的基础上完成三项功能扩展——房间物品系统与 look 命令、可逐层回退的 back 命令、Player 玩家类与背包/负重/take/drop/items 命令及随机魔法饼干与 eat cookie 功能；编写 JUnit 5 单元测试；按阶段将代码提交并推送到 GitHub，保留开发过程记录。

任务目的：通过本次实践理解代码规范与文档注释的重要性，掌握通过设计模式改进软件结构的方法，体验面向对象分析、设计与实现的过程，掌握单元测试的基本方法和工具，熟悉使用 Git 进行个人代码版本管理与过程记录，提升个人软件工程能力。同时，在原有示例基础上扩展出更具可玩性的游戏功能，使工程从仅能演示基本流程的样例发展为结构清晰、功能完整、测试充分的小型软件系统[1]。

## 2 任务分析

### 1. 工作重点

本次任务的工作重点主要有四个方面：（1）理解样例工程中 Game、Parser、CommandWords、Command、Room 等类的职责及调用关系，准确描述并绘制 UML 类图；（2）识别原设计中命令分派与主控类耦合的问题，设计并实现基于命令模式的重构方案，同时保证重构前后行为一致；（3）建立合理的对象模型，将房间物品、玩家位置与历史、背包和负重等状态合理分配职责；（4）建立自动化测试体系，覆盖核心模型类与全部命令的正常和异常路径，并通过 Git 提交记录体现开发过程。

### 2. 技术方案

采用 Java 语言与面向对象方法实现。命令模式部分[2]：定义抽象基类 Command，封装可选的第二个单词和抽象方法 execute(Game game)；为每条命令实现独立子类（GoCommand、BackCommand、LookCommand、TakeCommand、DropCommand、ItemsCommand、EatCommand、QuitCommand、HelpCommand、UnknownCommand）；CommandWords 使用 LinkedHashMap&lt;String, Function&lt;String, Command&gt;&gt; 建立命令词到命令构造方法的注册表，由 Parser 调用 createCommand() 创建命令对象，Game 只负责循环调用 execute()。

对象模型部分：Item 保存名称、描述、重量；Room 使用 LinkedHashMap 管理出口与物品，提供 addItem、removeItem、getItem、getItems、getTotalWeight 等操作；Player 保存姓名、当前房间、房间历史栈（Deque&lt;Room&gt;）、背包（LinkedHashMap&lt;String, Item&gt;）和负重上限 maxWeight；Game 作为组合根创建房间、物品、玩家和解析器，并暴露 getPlayer() 供命令访问玩家状态。

测试方案：基于 JUnit 5（junit-jupiter 5.14.4）编写单元测试，工程新增 pom.xml 并配置 Maven 目录（sourceDirectory=src、testSourceDirectory=test），测试代码集中在 test/cn/edu/whut/sept/zuul 下；通过重定向标准输入输出验证交互命令的提示文本，通过独立构造对象验证模型类逻辑，避免测试之间相互影响。

### 3. 工程实施方案

采用“小步迭代、按天推进、持续自验证”的实施方案。整个实践分为 5 天：Day 1 完成代码阅读与 Javadoc 注释；Day 2 分三步完成命令模式重构（引入抽象与工厂、切换 Game 分派、清理过渡接口）；Day 3 完成物品系统、look 与 back 命令；Day 4 完成 Player、背包命令与魔法饼干；Day 5 配置测试并编写单元测试与报告。每天按功能节点进行多次提交，晚间统一推送到 GitHub，保证每个阶段均可编译、可运行。

### 4. 工具使用方案

开发工具：VS Code 编辑器、JDK 25（javac/java）、javadoc 文档生成工具；测试工具：JUnit 5.14.4、Maven 配置（pom.xml）及 JUnit Platform 运行器；版本管理工具：Git 与 GitHub 远程仓库（master 分支）；建模与文档工具：代码分析与绘图工具绘制 UML 类图，使用 Word 模板撰写实验报告。所有源码使用 UTF-8 编码。

### 5. 重难点分析

（1）重构的兼容性：命令模式重构涉及 Command、CommandWords、Parser 和 Game 多个类，必须保证每一步修改后都能编译并保持原有行为；为此采用“先引入、后切换、再清理”的三步提交策略，并通过连续冒烟测试对比输出。

（2）职责迁移：原工程将当前房间保存在 Game 中，扩展 Player 后需要把当前房间和房间历史迁移到 Player，并调整 GoCommand、LookCommand、BackCommand 的调用方式，保证所有命令只通过 Game.getPlayer() 访问玩家状态。

（3）负重系统的可演示性：需要合理设置初始负重上限和物品重量，使超重提示和魔法饼干提升上限的效果都能被触发和验证。

（4）随机因素的测试隔离：魔法饼干随机放置导致每次运行位置不同，测试需避免依赖随机结果。

（5）标准输入输出的测试：Parser 和命令类直接依赖 System.in 和 System.out，需要设计可恢复的重定向方式。

（6）过程管理：保持每天多次有意义的提交并及时推送，在网络异常时仍需保证本地历史完整并在恢复后同步。

## 3 开发计划

本项目计划历时 5 天完成，按阶段安排如下。所有阶段均在本地完成开发、编译与验证后提交到 Git 并推送至 GitHub。

### 1. 阶段计划

Day 1（2026-12-14）：阅读样例工程，理解业务与结构；补全 Command、CommandWords、Main、Parser、Room 的 Javadoc 并新增 package-info.java；使用 javac 编译、javadoc 生成文档并冒烟测试；提交“补全工程 Javadoc 注释”，并添加 .gitignore 忽略本地工具目录。

Day 2（2026-12-15）：命令模式重构。上午提交命令抽象、具体命令类、命令工厂及 Parser 接入；下午提交 Game 改用命令对象执行；晚间清理过渡接口。通过 3 次提交逐步替换 if-else 分派。

Day 3（2026-12-16）：物品系统与移动回退。中午提交 Item、Room 物品支持、look 命令与示例物品；晚上提交 back 回退命令及房间历史栈。

Day 4（2026-12-17）：玩家与背包系统。上午提交 Player 类、take/drop/items 命令；下午提交随机魔法饼干与 eat cookie 命令。

Day 5（2026-12-18）：测试与文档。上午添加 pom.xml 与 6 个 JUnit 5 测试类共 40 个用例；晚上整理实验报告并完成整体验证。

### 2. 阶段工具与管理策略

各阶段主要工具：需求分析与设计阶段使用 VS Code 阅读代码、使用绘图工具绘制 UML；编码阶段使用 VS Code 与 JDK 25 的 javac/java；文档阶段使用 javadoc；测试阶段使用 JUnit 5 与 pom.xml；版本管理使用 Git 命令行与 GitHub。

管理策略与方法：采用个人软件过程（PSP）思想，坚持小步提交、每日同步；每个功能点完成后即进行编译、运行冒烟测试并提交；重要重构先保证旧功能回归一致，再删除旧代码；提交信息使用中文清晰描述改动内容；远程仓库作为过程记录与备份，便于教师查看开发轨迹。

## 4 软件配置计划

为保证代码可读、可维护以及版本历史清晰，项目对源代码编码、命名、分支和提交做出如下约定。

### 1. 编码规范

所有源代码文件和文档统一使用 UTF-8 编码；Java 源码遵循统一的缩进（4 个空格）、大括号换行风格与空行分隔，延续样例工程的整体风格；源文件按类拆分为独立 .java 文件，包声明与导入语句规范排列；所有类、方法、参数和返回值使用中文 Javadoc 注释（/\*\* ... \*/），包含 @param、@return、@author、@version 等标签，并为包提供 package-info.java 说明[3]；避免无意义的逐行注释，保留原有英文注释；命令类和模型类职责单一，方法尽量短小。

### 2. 命名规范

包名采用反向域名形式 cn.edu.whut.sept.zuul；类名使用大驼峰命名法（如 CommandWords、LookCommand、Player、Room、Item）；方法名与字段名使用小驼峰（如 getCurrentRoom、moveTo、canCarry、increaseMaxWeight）；常量使用全大写加下划线（如 COOKIE_BONUS）；命令类统一以 Command 结尾，测试类统一以 Test 结尾，测试方法以 test 开头；命名含义清晰，能够直接表达职责。

### 3. 分支管理规范

本项目为个人仓库，采用单主干策略，以 master 作为主分支，所有开发均在 master 上进行并推送到 origin/master；不创建多人协作分支，避免不必要的合并冲突；每日多次本地提交后统一推送，保证远程历史与本地一致；已推送的提交原则上不改写历史，确需调整时仅在个人仓库中谨慎操作；.gitignore 配置忽略 out/、target/、.idea/、\*.iml、.DS_Store 以及本地工具目录 .zcode/，防止构建产物和私有文件进入版本库。

### 4. 提交规范

提交前执行 git status 与 git diff --check 检查改动范围与空白字符，确认只包含预期文件；提交信息使用简洁中文描述本次改动，例如“补全工程 Javadoc 注释”“引入命令抽象与命令工厂”“增加物品系统与 look 命令”“增加玩家背包与 take/drop/items 命令”“添加单元测试”，早期提交辅以 docs/refactor/feat 等前缀说明改动类别；每次提交保持代码可编译、功能自洽，做到一个提交对应一个清晰的开发节点；每天结束时执行 git push origin master 同步远程仓库[5]。

## 5 测试计划

为验证重构与扩展功能的正确性，项目规划并实施了以单元测试为主、辅以编译检查和交互冒烟测试的测试方案。

### 1. 测试范围与工具

测试范围为全部核心模型类（Item、Room、Player）、命令解析与创建（CommandWords、Parser）以及全部命令类（Go、Back、Look、Take、Drop、Items、Eat、Quit、Help、Unknown）。测试框架使用 JUnit 5（junit-jupiter 5.14.4）[4]，工程通过 pom.xml 引入测试依赖并配置 maven-surefire-plugin 3.5.2[6]；测试代码放在 test/cn/edu/whut/sept/zuul 目录，与源码目录 src 分开管理。可在 IDE 中直接运行测试，也可在安装 Maven 后执行 mvn test。

### 2. 测试策略与规范

测试采用独立对象与测试隔离原则：每个测试方法通过 @BeforeEach 创建全新的 Room、Player 或 Game，避免测试间状态共享；每个测试只验证一个明确行为，采用“准备—执行—断言”结构，使用 JUnit 5 断言方法；对依赖标准输入的 Parser 使用 ByteArrayInputStream 替换 System.in，对输出使用 ByteArrayOutputStream 与 PrintStream 捕获 System.out，并在 @AfterEach 中恢复原始流；对含随机性的魔法饼干不依赖其随机位置，EatCommand 测试直接向 Player 背包加入 cookie，Game 初始化测试只断言与随机数无关的初始状态；重构每一步后先运行冒烟测试和单元测试，确认原有功能未受破坏。

### 3. 测试用例规划

计划编写 6 个测试类、40 个测试用例：ItemTest 4 个（名称、描述、重量、toString）；RoomTest 7 个（出口、简短/完整描述、物品增删查、总重量、同名替换）；PlayerTest 5 个（初始状态、移动与回退、背包操作、负重判定、上限提升）；CommandWordsTest 4 个（合法命令判断、已知/未知命令创建、命令列表输出）；ParserTest 5 个（带参数/无参数命令、未知命令、空行、多余单词）；CommandTest 15 个（go、back、look、take、drop、items、eat、quit、help、unknown 的正常与异常路径，包含超重提示、drop all 等）。

### 4. 测试计划执行标准

编译无错误、javadoc 生成无告警；交互冒烟测试覆盖主要命令流程并输出符合预期；单元测试全部通过（计划 40/40 通过，0 失败、0 跳过）；发现缺陷时先补充或修正测试用例，再修复代码并重新执行全部测试。

## 6 实施情况

### 1. 功能设计与完成情况

工程最终包含 18 个 Java 类及 package-info.java，结构如图 1 所示。其中 Main 为程序入口；Game 持有 Parser、Player 和 Random，负责游戏主循环与对象初始化；Parser 通过 CommandWords 创建 Command；Command 为抽象基类，10 个具体命令类实现 execute(Game)；Player、Room、Item 构成游戏数据模型。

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

*图 1  World-of-Zuul 工程 UML 类图*

各项功能完成情况：（1）命令模式重构完成，Game 中已无 if-else 命令分派，新增命令只需新建 Command 子类并在 CommandWords 中注册一行；（2）物品系统完成，Room 支持任意数量物品及增删查、总重量统计，look 命令可查看房间描述、出口和物品；（3）back 命令完成，基于 Player 的 roomHistory 栈实现逐层回退，起点提示合理；（4）Player 类完成，保存姓名、当前房间、历史、背包和负重上限，take、drop、drop all、items 命令工作正常；（5）魔法饼干与 eat cookie 完成，饼干随机放置，吃掉后负重上限由 5 提升至 10。

当前支持的全部命令包括：go &lt;方向&gt;、back、look、take &lt;物品&gt;、drop &lt;物品|all&gt;、items、eat cookie、quit、help。

### 2. 运行结果

编译运行方式：使用 javac -encoding UTF-8 -d out src/cn/edu/whut/sept/zuul/\*.java 编译后执行 java -cp out cn.edu.whut.sept.zuul.Main。交互冒烟测试结果如下：help 输出命令列表 go back look take drop items eat quit help；起点 items 显示房间 none、背包 none、负重 0 / 5；go east 进入 theater 显示 script（重 2），take script 成功；依次拾取 script 和 mug 后负重达到 5 / 5，在 lab 拾取 key（重 1）时提示 You cannot carry key: it is too heavy.；drop mug 与 drop all 能将物品正确放回房间；起点 back 提示 You are at the start. You can't go back.，按 east→west→south 移动后连续 back 可依次回到 outside、theater、outside；拾取 cookie 后 eat cookie 提示 Your carrying capacity is now 10.，items 显示 0 / 10；quit 正常输出告别语并退出。

上述运行过程的关键截图如图 2～图 4 所示，分别验证了物品拾取与负重上限、物品丢弃与回退命令、魔法饼干提升负重上限等功能。

![图 2 物品拾取与负重上限验证运行截图](images/run-items-weight.png)

*图 2  物品拾取与负重上限验证运行截图*

![图 3 物品丢弃与 back 回退运行截图](images/run-drop-back.png)

*图 3  物品丢弃与 back 回退运行截图*

![图 4 魔法饼干与 eat cookie 运行截图](images/run-cookie-eat.png)

*图 4  魔法饼干与 eat cookie 运行截图*

### 3. 测试情况与修正结果

单元测试共 6 个测试类 40 个用例，实际运行结果为 40 个通过、0 个失败、0 个跳过，覆盖实体类、解析器、命令工厂及全部命令的正常和异常路径。测试过程中完成的修正包括：将初始负重上限由 10 调整为 5，使超重提示与饼干效果均可验证；调整魔法饼干相关测试，直接向背包添加 cookie 以消除随机位置影响；在测试中重定向并恢复 System.in 和 System.out，保证测试隔离；为包增加 package-info.java 后重新生成 Javadoc 无告警；重构阶段分三次提交并逐步验证，保证每次提交均可编译运行。

### 4. 软件代码提交情况

项目从 2026 年 12 月 14 日至 12 月 18 日按 5 天推进，每天在本地进行多次提交并在当天推送到 GitHub 远程仓库（https://github.com/TCX-Git/world-of-zuul-1-template，master 分支）。提交内容依次覆盖：Javadoc 注释补全；命令抽象与命令工厂、Game 命令分派切换、过渡接口清理；物品系统与 look 命令、back 命令；Player 与背包命令、魔法饼干与 eat 命令；pom.xml 与 40 个单元测试。每次提交信息清晰描述改动内容，远程仓库与本地保持一致，完整保留了个人开发过程痕迹；构建产物和本地工具文件通过 .gitignore 排除，未提交到仓库。

## 7 实施过程问题记录与分析

实施过程中遇到的主要问题、原因分析与解决方法记录如下：

（1）命令分派与主控类耦合。现象：原 Game.processCommand() 使用连续 if-else 判断命令词，新增命令需修改多处。分析：分派逻辑、参数校验和业务执行全集中在 Game，违反单一职责与开闭原则。解决：引入命令模式，为每条命令建立 Command 子类，CommandWords 用映射注册命令构造函数，Parser 负责创建命令，Game 只调用 execute()；重构后新增命令只需子类和一行注册。效果：Game 删除约 85 行分派代码，help 命令列表自动更新。

（2）重构过程的可编译性问题。现象：若一次性修改 Command 为抽象类并删除 Game 旧分派，中间步骤无法编译。分析：Command、CommandWords、Parser、Game 之间存在强依赖，改造需要过渡。解决：分三次提交——先引入抽象与工厂并保留旧分派，再切换 Game，最后删除 getCommandWord()、isUnknown() 等过渡接口；每步均编译和冒烟测试。效果：每次提交都可运行，便于定位问题。

（3）玩家状态职责不清。现象：原工程 currentRoom 由 Game 直接保存，加入背包后若继续放在 Game 中会导致主控类臃肿。分析：当前房间、历史、背包都属于玩家状态，应内聚到玩家对象。解决：新增 Player 类，将 currentRoom 和 roomHistory 从 Game 迁移到 Player，Game 只保留 getPlayer()；GoCommand、LookCommand、BackCommand 改用 player 方法。效果：职责清晰，扩展命令只需访问 Player 接口。

（4）负重超限难以触发。现象：初始负重上限为 10 时大于全部物品总重 6，无法演示超重提示。分析：物品重量与上限的数值组合不合理。解决：将初始上限调整为 5，使 script(2)+mug(3) 达到上限、key(1) 触发超重提示；eat cookie 提升 5 到 10，又可继续携带。效果：负重约束和饼干效果在交互中清晰可见。

（5）随机魔法饼干导致测试不稳定。现象：饼干位置每次运行随机，测试断言若依赖位置会失败。分析：随机数未固定种子且测试不应依赖随机分布。解决：take/drop 测试使用固定放在 theater、pub、lab 的物品；EatCommand 测试通过 player.addItem(new Item("cookie", ...)) 直接构造场景；初始化测试只断言与随机数无关的状态。效果：40 个测试稳定通过。

（6）标准输入输出全局状态影响测试。现象：Parser 构造时绑定 System.in，命令直接打印 System.out，多个测试会互相干扰。分析：静态流属于全局状态。解决：测试中通过 System.setIn(ByteArrayInputStream) 提供输入，通过 System.setOut(PrintStream) 捕获输出，并在 @AfterEach 恢复原始流。效果：可以准确断言提示文本，测试相互隔离。

（7）Javadoc 告警与规范检查。现象：首次生成文档时发现缺少包级说明。分析：样例仅对 Game 类有注释，其余类和包未标注。解决：为所有类、方法、参数、返回值补充中文 Javadoc，新增 package-info.java，统一 @author、@version 风格。效果：javadoc 生成退出码 0 且无告警。

（8）远程推送网络异常。现象：一次 git push 报无法连接 github.com:443 超时。分析：本机网络未走代理，GitHub 直连不稳定。解决：确认本地提交已完成不受影响，开启代理后重试推送成功。效果：提醒在每天提交后检查远程同步状态，避免最后一次性推送。

## 8 任务总结

本次软件工程实践（一）完成了既定任务：基于 World-of-Zuul 样例工程，完成了代码结构分析与 UML 建模、全部类的 Javadoc 注释、命令模式重构、物品系统与 look/back 命令、Player 类及背包/负重/take/drop/items 命令、随机魔法饼干与 eat cookie 命令，编写了 6 个测试类 40 个 JUnit 5 单元测试，并按 5 天节奏将代码与测试提交、推送到 GitHub，保留了完整的个人软件过程记录。

通过本次实践，我加深了对面向对象设计与软件工程原则的理解：命令模式把“请求”封装为对象，使 Game 与具体命令解耦，体现了开闭原则和单一职责原则；将状态迁移到 Player、Room、Item 等对象中，使模型职责更加清晰；小步重构、每次编译与测试验证的做法降低了修改风险；单元测试和输出捕获技术为重构提供了可靠保障；按天多次提交并同步远程仓库，让开发过程可追溯，也养成了及时备份与检查的习惯。同时，在文档编写和 Javadoc 规范方面也得到了训练。

项目仍有可改进空间：例如可为 Game 注入固定种子的 Random 以便集成测试复现，支持输入命令大小写容错，将房间和物品配置外置为数据文件，增加存档/读档、玩家姓名、更多物品与命令等玩法，并引入 Checkstyle 等静态检查工具。总体而言，本次实践达到了课程要求，提升了个人在需求分析、设计改进、编码规范、测试与版本管理方面的综合能力。

## 9 参考文献

[1] Kölling M, Barnes D J. Objects First with Java: A Practical Introduction Using BlueJ[M]. 6th ed. Boston: Pearson, 2016.

[2] Gamma E, Helm R, Johnson R, Vlissides J. Design Patterns: Elements of Reusable Object-Oriented Software[M]. Reading: Addison-Wesley, 1994.

[3] Oracle Corporation. Javadoc Tool Documentation[EB/OL]. [2026-12-20]. https://docs.oracle.com/en/java/javase/25/javadoc/.

[4] JUnit Team. JUnit 5 User Guide[EB/OL]. [2026-12-20]. https://junit.org/junit5/docs/current/user-guide/.

[5] Chacon S, Straub B. Pro Git[M/OL]. 2nd ed. Apress, 2014[2026-12-20]. https://git-scm.com/book/zh/v2.

[6] Apache Software Foundation. Introduction to the POM[EB/OL]. [2026-12-20]. https://maven.apache.org/guides/introduction/introduction-to-the-pom.html.
