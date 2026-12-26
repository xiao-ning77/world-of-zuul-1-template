package cn.edu.whut.sept.zuul;

/**
 * 执行 eat cookie 命令，吃掉随身携带的魔法饼干以提升负重上限。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class EatCookieCommand implements CommandAction
{
    private static final int BONUS_WEIGHT = 10;

    /**
     * 创建 EatCookieCommand 实例。
     */
    public EatCookieCommand()
    {
    }

    /**
     * 消耗一块魔法饼干并增加玩家的负重上限。
     *
     * @param game 当前游戏实例
     * @param command 第二个词应为 cookie 的命令
     * @return 始终返回 false，eat 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord() || !command.getSecondWord().equals("cookie")) {
            System.out.println("Eat what? (try 'eat cookie')");
            return false;
        }

        Player player = game.getPlayer();
        if(!player.hasItem("cookie")) {
            System.out.println("You do not have a magic cookie.");
            return false;
        }

        player.removeItem("cookie");
        player.increaseWeightLimit(BONUS_WEIGHT);
        System.out.println("You ate the magic cookie. Your weight limit is now "
                + player.getWeightLimit() + ".");
        return false;
    }
}
