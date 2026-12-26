package cn.edu.whut.sept.zuul;

public class DropCommand implements CommandAction
{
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
