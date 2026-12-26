package cn.edu.whut.sept.zuul;

/**
 * 执行 help 命令，输出帮助信息并列出所有可用命令。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class HelpCommand implements CommandAction
{
    /**
     * 创建 HelpCommand 实例。
     */
    public HelpCommand()
    {
    }

    /**
     * 打印帮助文字与命令列表。
     *
     * @param game 当前游戏实例
     * @param command 待执行的命令
     * @return 始终返回 false，help 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.getParser().showCommands();
        return false;
    }
}
