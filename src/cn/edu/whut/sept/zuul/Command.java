package cn.edu.whut.sept.zuul;

/**
 * 表示一条解析后的游戏命令。
 * 该对象只保存命令字与第二个词，不包含具体执行逻辑，由 Game 查表分派给命令类执行。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class Command
{
    private String commandWord;
    private String secondWord;

    /**
     * 构造一条命令。
     *
     * @param firstWord 命令字；若第一个词不是合法命令，则传入 null
     * @param secondWord 命令的第二个词，没有时传入 null
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 返回命令字，未知命令返回 null。
     * @return 命令字，未知命令返回 null
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 返回命令的第二个词，不存在时返回 null。
     * @return 命令的第二个词，不存在时返回 null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断命令字是否未被识别。
     *
     * @return 命令字为 null 时返回 true
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
    }

    /**
     * 判断命令是否带有第二个词。
     *
     * @return 第二个词不为 null 时返回 true
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }
}
