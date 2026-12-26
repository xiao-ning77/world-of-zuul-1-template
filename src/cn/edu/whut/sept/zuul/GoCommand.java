package cn.edu.whut.sept.zuul;

/**
 * 执行 go 命令，把玩家移动到指定方向的邻接房间，并记录移动前的房间以供 back 命令回退。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class GoCommand implements CommandAction
{
    /**
     * 创建 GoCommand 实例。
     */
    public GoCommand()
    {
    }

    /**
     * 按方向切换当前房间；若方向不存在则输出提示。
     *
     * @param game 当前游戏实例
     * @param command 包含方向作为第二个词的命令
     * @return 始终返回 false，go 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        String direction = command.getSecondWord();
        Room nextRoom = game.getCurrentRoom().getExit(direction);

        if(nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            game.getHistory().push(game.getCurrentRoom());
            game.setCurrentRoom(nextRoom);
            game.getPlayer().setCurrentRoom(nextRoom);
            System.out.println(nextRoom.getLongDescription());
        }
        return false;
    }
}
