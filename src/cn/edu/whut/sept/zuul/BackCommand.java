package cn.edu.whut.sept.zuul;

import java.util.Deque;

public class BackCommand implements CommandAction
{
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
