/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */
package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.Deque;

public class Game
{
    private Parser parser;
    private Room currentRoom;
    /** 记录之前所在房间的栈，用于 back 回退。 */
    private final Deque<Room> roomHistory = new ArrayDeque<>();

    /**
     * 创建游戏并初始化内部数据和解析器.
     */
    public Game()
    {
        createRooms();
        parser = new Parser();
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫.
     */
    private void createRooms()
    {
        Room outside, theater, pub, lab, office;

        // create the rooms
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // initialise room exits
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // place some items in the rooms
        theater.addItem(new Item("script", "a worn theater script", 2));
        pub.addItem(new Item("mug", "a heavy beer mug", 3));
        lab.addItem(new Item("key", "a rusty lab key", 1));

        currentRoom = outside;  // start game outside
    }

    /**
     * 返回当前所在的房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 将当前位置切换到指定房间，并把之前的房间记入历史记录。
     *
     * @param nextRoom 目标房间
     */
    public void moveTo(Room nextRoom)
    {
        roomHistory.push(currentRoom);
        currentRoom = nextRoom;
    }

    /**
     * 返回上一个访问过的房间。
     * 没有可回退的房间时打印提示信息。
     *
     * @return 成功回退时返回 true，无法回退时返回 false
     */
    public boolean goBack()
    {
        if (roomHistory.isEmpty()) {
            System.out.println("You are at the start. You can't go back.");
            return false;
        }
        currentRoom = roomHistory.pop();
        System.out.println(currentRoom.getLongDescription());
        return true;
    }

    /**
     * 打印当前支持的所有命令词。
     */
    public void showCommands()
    {
        parser.showCommands();
    }

    /**
     *  游戏主控循环，直到用户输入退出命令后结束整个程序.
     */
    public void play()
    {
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.

        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = !command.execute(this);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(currentRoom.getLongDescription());
    }
}