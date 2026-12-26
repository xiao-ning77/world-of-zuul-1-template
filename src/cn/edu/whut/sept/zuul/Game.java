package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏；它通过命令表把命令分派给各个命令类执行。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class Game
{
    private Parser parser;
    private Room currentRoom;
    private Room startRoom;
    private Player player;
    private Deque<Room> history;

    /**
     * 创建游戏并初始化内部数据、房间、玩家、历史栈、解析器与命令表.
     */
    public Game()
    {
        createRooms();
        player = new Player("Player", currentRoom);
        history = new ArrayDeque<>();
        parser = new Parser();
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫，同时向房间中放置物件.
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

        // place items in rooms
        outside.addItem("key", new Item("key", "a brass key", 3));
        theater.addItem("book", new Item("book", "a heavy textbook", 8));
        pub.addItem("coin", new Item("coin", "a gold coin", 1));
        lab.addItem("laptop", new Item("laptop", "a laptop", 15));
        office.addItem("paper", new Item("paper", "a report paper", 2));

        // randomly place a magic cookie in one of the rooms
        // 可通过系统属性 zuul.seed 固定随机种子，便于测试与演示；默认每局随机
        List<Room> allRooms = new ArrayList<>();
        allRooms.add(outside);
        allRooms.add(theater);
        allRooms.add(pub);
        allRooms.add(lab);
        allRooms.add(office);
        String seedProperty = System.getProperty("zuul.seed");
        Random random = (seedProperty == null) ? new Random() : new Random(Long.parseLong(seedProperty));
        Room cookieRoom = allRooms.get(random.nextInt(allRooms.size()));
        cookieRoom.addItem("cookie", new Item("cookie", "a magic cookie", 1));

        currentRoom = outside;  // start game outside
        startRoom = outside;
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
            finished = processCommand(command);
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

    /**
     * 执行用户输入的游戏指令，通过命令表查表分派给对应的命令类.
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成.
     * @return 如果执行的是游戏结束指令，则返回true，否则返回false.
     */
    private boolean processCommand(Command command)
    {
        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        CommandAction action = parser.getCommands().getAction(command.getCommandWord());
        if(action == null) {
            System.out.println("I don't know what you mean...");
            return false;
        }
        return action.execute(this, command);
    }

    /**
     * 返回命令解析器。
     * @return 命令解析器
     */
    public Parser getParser()
    {
        return parser;
    }

    /**
     * 返回玩家当前所在房间。
     * @return 玩家当前所在房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 更新玩家当前所在房间.
     * @param room 新的当前房间
     */
    public void setCurrentRoom(Room room)
    {
        this.currentRoom = room;
    }

    /**
     * 返回游戏起点房间。
     * @return 游戏起点房间
     */
    public Room getStartRoom()
    {
        return startRoom;
    }

    /**
     * 返回玩家对象。
     * @return 玩家对象
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 返回保存移动历史的栈，栈顶为上一个房间。
     * @return 保存移动历史的栈，栈顶为上一个房间
     */
    public Deque<Room> getHistory()
    {
        return history;
    }
}
