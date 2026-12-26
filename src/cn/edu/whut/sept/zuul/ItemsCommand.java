package cn.edu.whut.sept.zuul;

public class ItemsCommand implements CommandAction
{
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
