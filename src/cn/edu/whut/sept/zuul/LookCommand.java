package cn.edu.whut.sept.zuul;

public class LookCommand implements CommandAction
{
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
