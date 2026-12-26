package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 保存游戏中合法命令字与对应命令执行对象的映射。
 * 供解析器校验用户输入、输出帮助列表，以及 Game 按命令字查表分派。
 * 命令字与执行对象在同一处注册，避免命令词表与分派逻辑分离造成的隐性耦合。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class CommandWords
{
    private final Map<String, CommandAction> actions;

    /**
     * 创建命令表并注册全部合法命令字及其执行对象。
     * 新增命令时只需在此添加一行 register 调用，命令校验与命令分派共用此表。
     */
    public CommandWords()
    {
        actions = new LinkedHashMap<>();
        register("go", new GoCommand());
        register("quit", new QuitCommand());
        register("help", new HelpCommand());
        register("look", new LookCommand());
        register("back", new BackCommand());
        register("take", new TakeCommand());
        register("drop", new DropCommand());
        register("items", new ItemsCommand());
        register("eat", new EatCookieCommand());
    }

    /**
     * 注册一个命令字及其执行对象。
     *
     * @param commandWord 命令字
     * @param action 对应的命令执行对象
     */
    public void register(String commandWord, CommandAction action)
    {
        actions.put(commandWord, action);
    }

    /**
     * 判断字符串是否为合法命令字。
     *
     * @param aString 待判断的命令字
     * @return 是合法命令字时返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        return actions.containsKey(aString);
    }

    /**
     * 根据命令字取出对应的命令执行对象。
     *
     * @param commandWord 命令字
     * @return 命令执行对象，未注册时返回 null
     */
    public CommandAction getAction(String commandWord)
    {
        return actions.get(commandWord);
    }

    /**
     * 在一行内输出所有已注册的命令字。
     */
    public void showAll()
    {
        for(String command : actions.keySet()) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
