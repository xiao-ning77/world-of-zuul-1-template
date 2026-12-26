package cn.edu.whut.sept.zuul;

/**
 * 命令执行接口。
 * 每条游戏命令由一个实现该接口的类负责执行，Game 通过命令字查表调用，
 * 从而避免在 Game 中使用冗长的 if-else 分派链。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public interface CommandAction
{
    /**
     * 执行一条游戏命令。
     *
     * @param game 当前游戏实例，提供房间、玩家及解析器等状态
     * @param command 由解析器生成的命令对象，包含命令字与第二个词
     * @return 如果游戏需要结束则返回 true，否则返回 false
     */
    boolean execute(Game game, Command command);
}
