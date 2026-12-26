package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;

public class CommandWords
{
    private final Map<String, CommandAction> actions;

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

    public void register(String commandWord, CommandAction action)
    {
        actions.put(commandWord, action);
    }

    public boolean isCommand(String aString)
    {
        return actions.containsKey(aString);
    }

    public CommandAction getAction(String commandWord)
    {
        return actions.get(commandWord);
    }

    public void showAll()
    {
        for(String command : actions.keySet()) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
