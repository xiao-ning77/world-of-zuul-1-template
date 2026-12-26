package cn.edu.whut.sept.zuul;

/**
 * 执行 look 命令，输出当前房间的描述、出口以及房间内全部物件信息。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class LookCommand implements CommandAction
{
    /**
     * 创建 LookCommand 实例。
     */
    public LookCommand()
    {
    }

    /**
     * 打印房间长描述及物品清单。
     *
     * @param game 当前游戏实例
     * @param command 待执行的命令
     * @return 始终返回 false，look 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Room room = game.getCurrentRoom();
        System.out.println(room.getLongDescription());
        if(room.getItemCount() == 0) {
            System.out.println("There is nothing here.");
        }
        else {
            System.out.println("Items in this room (total weight " + room.getTotalItemWeight() + "):");
            for(Item item : room.getItems()) {
                System.out.println(item.getLongDescription());
            }
        }
        return false;
    }
}
