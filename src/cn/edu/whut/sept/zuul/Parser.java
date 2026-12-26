package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 命令解析器。
 * 从标准输入读取一行文本，按空白切出前两个词，经 CommandWords 校验后生成 Command 对象。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class Parser
{
    private CommandWords commands;
    private Scanner reader;

    /**
     * 创建解析器，初始化合法命令表并绑定标准输入。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 读取并解析一行用户输入。仅取前两个词，多余的词忽略。
     *
     * @return 解析得到的命令对象；第一个词不是合法命令时命令字为 null
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        inputLine = reader.nextLine();

        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 返回命令词表，供游戏注册与查询命令执行对象。
     * @return 命令词表
     */
    public CommandWords getCommands()
    {
        return commands;
    }

    /**
     * 输出所有合法命令字。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
