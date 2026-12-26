package cn.edu.whut.sept.zuul;

import java.util.Deque;

/**
 * 执行 back 命令，把玩家带回上一个房间；重复使用可逐层回退直到游戏起点。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class BackCommand implements CommandAction
{
    /**
     * 创建 BackCommand 实例。
     */
    public BackCommand()
    {
    }

    /**
     * 从历史栈中弹出上一个房间并切换过去。
     *
     * @param game 当前游戏实例
     * @param command 待执行的命令
     * @return 始终返回 false，back 命令不结束游戏
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        Deque<Room> history = game.getHistory();
        if(history.isEmpty()) {
            System.out.println("You are already at the starting room.");
        }
        else {
            Room previousRoom = history.pop();
            game.setCurrentRoom(previousRoom);
            game.getPlayer().setCurrentRoom(previousRoom);
            if(previousRoom == game.getStartRoom()) {
                history.clear();
            }
            System.out.println(previousRoom.getLongDescription());
        }
        return false;
    }
}
