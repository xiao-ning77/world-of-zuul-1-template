package cn.edu.whut.sept.zuul;

public class TakeCommand implements CommandAction
{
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
