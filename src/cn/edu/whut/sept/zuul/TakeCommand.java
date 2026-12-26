package cn.edu.whut.sept.zuul;

/**
 * 执行 take 命令，拾取当前房间内指定名称的物件；超过玩家负重上限时给出提示。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class TakeCommand implements CommandAction
{
    /**
     * 创建 TakeCommand 实例。
     */
    public TakeCommand()
    {
    }

    /**
     * 把房间中的物件转移到玩家随身物品中。
     *
     * @param game 当前游戏实例
     * @param command 以物件名称作为第二个词的命令
     * @return 始终返回 false，take 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Take what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Room room = game.getCurrentRoom();
        Item item = room.getItem(itemName);
        if(item == null) {
            System.out.println("There is no " + itemName + " here.");
            return false;
        }

        Player player = game.getPlayer();
        if(!player.canCarry(item)) {
            System.out.println("Too heavy! You are carrying " + player.getTotalWeight()
                    + " and the limit is " + player.getWeightLimit() + ".");
            return false;
        }

        room.removeItem(itemName);
        player.addItem(item);
        System.out.println("You take the " + itemName + ".");
        return false;
    }
}
