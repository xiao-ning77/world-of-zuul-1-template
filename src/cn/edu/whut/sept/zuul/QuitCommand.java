package cn.edu.whut.sept.zuul;

/**
 * 执行 quit 命令，结束游戏。若附带额外参数则提示并不退出。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class QuitCommand implements CommandAction
{
    /**
     * 创建 QuitCommand 实例。
     */
    public QuitCommand()
    {
    }

    /**
     * 判断是否接受退出。
     *
     * @param game 当前游戏实例
     * @param command 待执行的命令
     * @return 无额外参数时返回 true，表示结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}
