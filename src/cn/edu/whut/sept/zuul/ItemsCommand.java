package cn.edu.whut.sept.zuul;

/**
 * 执行 items 命令，打印当前房间内所有物件及总重量，以及玩家随身所有物件及总重量。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class ItemsCommand implements CommandAction
{
    /**
     * 创建 ItemsCommand 实例。
     */
    public ItemsCommand()
    {
    }

    /**
     * 分别输出房间物品与玩家随身物品的清单和重量统计。
     *
     * @param game 当前游戏实例
     * @param command 待执行的命令
     * @return 始终返回 false，items 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Room room = game.getCurrentRoom();
        Player player = game.getPlayer();

        System.out.println("Items in this room (total weight " + room.getTotalItemWeight() + "):");
        if(room.getItemCount() == 0) {
            System.out.println("  (none)");
        }
        else {
            for(Item item : room.getItems()) {
                System.out.println(item.getLongDescription());
            }
        }

        System.out.println("You are carrying (total weight " + player.getTotalWeight()
                + ", limit " + player.getWeightLimit() + "):");
        if(player.getItems().isEmpty()) {
            System.out.println("  (none)");
        }
        else {
            for(Item item : player.getItems()) {
                System.out.println(item.getLongDescription());
            }
        }
        return false;
    }
}
