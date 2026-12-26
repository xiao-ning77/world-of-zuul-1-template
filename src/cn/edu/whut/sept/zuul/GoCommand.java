package cn.edu.whut.sept.zuul;

public class GoCommand implements CommandAction
{
    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord()) {
            System.out.println("Go where?");
            return false;
        }

        String direction = command.getSecondWord();
        Room nextRoom = game.getCurrentRoom().getExit(direction);

        if(nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            game.getHistory().push(game.getCurrentRoom());
            game.setCurrentRoom(nextRoom);
            game.getPlayer().setCurrentRoom(nextRoom);
            System.out.println(nextRoom.getLongDescription());
        }
        return false;
    }
}
