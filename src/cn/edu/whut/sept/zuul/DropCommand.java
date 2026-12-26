package cn.edu.whut.sept.zuul;

/**
 * 执行 drop 命令，把玩家随身的一件或全部物件放回当前房间。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class DropCommand implements CommandAction
{
    /**
     * 创建 DropCommand 实例。
     */
    public DropCommand()
    {
    }

    /**
     * 按名称丢弃一件物品，或使用 all 丢弃全部物品。
     *
     * @param game 当前游戏实例
     * @param command 以物件名称或 all 作为第二个词的命令
     * @return 始终返回 false，drop 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Drop what?");
            return false;
        }

        String itemName = command.getSecondWord();
        Player player = game.getPlayer();
        Room room = game.getCurrentRoom();

        if(itemName.equals("all")) {
            if(player.getItems().isEmpty()) {
                System.out.println("You are not carrying anything.");
                return false;
            }
            for(Item item : player.removeAllItems()) {
                room.addItem(item.getName(), item);
            }
            System.out.println("You dropped everything.");
            return false;
        }

        Item item = player.removeItem(itemName);
        if(item == null) {
            System.out.println("You do not have a " + itemName + ".");
        }
        else {
            room.addItem(item.getName(), item);
            System.out.println("You dropped the " + itemName + ".");
        }
        return false;
    }
}
