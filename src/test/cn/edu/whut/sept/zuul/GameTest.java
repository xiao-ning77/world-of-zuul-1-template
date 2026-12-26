package cn.edu.whut.sept.zuul;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

/**
 * World of Zuul 改进与扩充功能的单元测试。
 * 覆盖房间出口与物品管理、命令解析、命令模式重构、高级 back、
 * 玩家负重上限、look/items 以及 take/drop/eat cookie 等主要功能。
 *
 * @author 实训扩充实现
 * @version 1.0
 */
public class GameTest
{
    private InputStream originalIn;
    private PrintStream originalOut;
    private ByteArrayOutputStream capturedOut;

    /**
     * 保存原始标准输入输出，并把标准输出重定向到内存缓冲区以便断言。
     */
    @Before
    public void setUp()
    {
        originalIn = System.in;
        originalOut = System.out;
        capturedOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(capturedOut));
    }

    /**
     * 恢复原始标准输入输出。
     */
    @After
    public void tearDown()
    {
        System.setIn(originalIn);
        System.setOut(originalOut);
        System.clearProperty("zuul.seed");
    }

    /**
     * 为下一次 Game 构造准备固定的输入序列与随机种子。
     *
     * @param input 待输入的游戏命令，每行一条
     */
    private void prepareInput(String input)
    {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        System.setProperty("zuul.seed", "2026");
    }

    /**
     * @return 本次测试期间程序输出的文本
     */
    private String output()
    {
        return capturedOut.toString();
    }

    @Test
    public void testRoomExitsAndItems()
    {
        Room room = new Room("a test room");
        Room neighbor = new Room("a neighbor");
        room.setExit("east", neighbor);
        assertSame(neighbor, room.getExit("east"));
        assertNull(room.getExit("west"));
        assertTrue(room.getLongDescription().contains("Exits: east"));

        Item key = new Item("key", "a brass key", 3);
        Item coin = new Item("coin", "a gold coin", 1);
        room.addItem("key", key);
        room.addItem("coin", coin);
        assertEquals(2, room.getItemCount());
        assertEquals(4, room.getTotalItemWeight());
        assertSame(key, room.getItem("key"));
        assertSame(coin, room.removeItem("coin"));
        assertEquals(1, room.getItemCount());
        assertEquals(3, room.getTotalItemWeight());
    }

    @Test
    public void testParserWithValidAndUnknownCommands()
    {
        prepareInput("go east\nfly up\n\n");
        Parser parser = new Parser();
        Command go = parser.getCommand();
        assertFalse(go.isUnknown());
        assertEquals("go", go.getCommandWord());
        assertEquals("east", go.getSecondWord());
        assertTrue(go.hasSecondWord());

        Command unknown = parser.getCommand();
        assertTrue(unknown.isUnknown());
        assertEquals("up", unknown.getSecondWord());

        Command empty = parser.getCommand();
        assertTrue(empty.isUnknown());
        assertFalse(empty.hasSecondWord());
    }

    @Test
    public void testGoCommandUpdatesRoomAndHistory()
    {
        prepareInput("go east\nquit\n");
        Game game = new Game();
        Room start = game.getCurrentRoom();
        game.play();
        assertTrue(game.getCurrentRoom().getShortDescription().contains("lecture theater"));
        assertEquals(1, game.getHistory().size());
        assertSame(start, game.getHistory().peek());
        assertSame(game.getCurrentRoom(), game.getPlayer().getCurrentRoom());
    }

    @Test
    public void testBackCommandReturnsToStart()
    {
        prepareInput("go east\ngo west\ngo south\nback\nback\nback\nquit\n");
        Game game = new Game();
        Room start = game.getStartRoom();
        game.play();
        assertSame(start, game.getCurrentRoom());
        assertTrue(game.getHistory().isEmpty());
        assertTrue(output().contains("You are already at the starting room."));
    }

    @Test
    public void testPlayerWeightLimitAndOverweightTake()
    {
        prepareInput("take key\ngo east\ntake book\ngo west\ngo south\ntake laptop\nquit\n");
        Game game = new Game();
        game.play();
        assertEquals(11, game.getPlayer().getTotalWeight());
        assertFalse(game.getPlayer().hasItem("laptop"));
        assertTrue(output().contains("Too heavy! You are carrying 11 and the limit is 20."));
    }

    @Test
    public void testEatCookieRaisesWeightLimit()
    {
        // 种子 2026 下魔法饼干位于 office
        prepareInput("go south\ngo east\ntake cookie\neat cookie\nitems\nquit\n");
        Game game = new Game();
        game.play();
        assertEquals(30, game.getPlayer().getWeightLimit());
        assertFalse(game.getPlayer().hasItem("cookie"));
        assertTrue(output().contains("You ate the magic cookie. Your weight limit is now 30."));
    }

    @Test
    public void testDropAndDropAll()
    {
        prepareInput("take key\ndrop key\ntake key\ndrop all\nquit\n");
        Game game = new Game();
        game.play();
        assertTrue(game.getPlayer().getItems().isEmpty());
        assertTrue(output().contains("You dropped the key."));
        assertTrue(output().contains("You dropped everything."));
        assertEquals(3, game.getCurrentRoom().getTotalItemWeight());
    }

    /**
     * 验证命令字校验与命令执行对象来自同一张注册表，避免隐性耦合。
     */
    @Test
    public void testCommandWordsAndActionsShareOneRegistry()
    {
        prepareInput("");
        Game game = new Game();
        CommandWords words = game.getParser().getCommands();
        assertTrue(words.isCommand("look"));
        assertNotNull(words.getAction("look"));
        assertFalse(words.isCommand("unknown"));
        assertNull(words.getAction("unknown"));
    }

    /**
     * 验证 look 命令输出房间描述与房间内物件信息。
     */
    @Test
    public void testLookCommandListsRoomItems()
    {
        prepareInput("look\nquit\n");
        Game game = new Game();
        game.play();
        assertTrue(output().contains("Items in this room (total weight 3):"));
        assertTrue(output().contains("key: a brass key (weight 3)"));
    }

    /**
     * 验证 items 命令同时输出房间与玩家随身物件及总重量。
     */
    @Test
    public void testItemsCommandPrintsRoomAndPlayerWeights()
    {
        prepareInput("take key\nitems\nquit\n");
        Game game = new Game();
        game.play();
        assertTrue(output().contains("Items in this room (total weight 0):"));
        assertTrue(output().contains("You are carrying (total weight 3, limit 20):"));
    }
}
