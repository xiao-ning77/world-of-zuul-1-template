package cn.edu.whut.sept.zuul;

public class EatCookieCommand implements CommandAction
{
    private static final int BONUS_WEIGHT = 10;

    @Override
    public boolean execute(Game game, Command command)
    {
        if(!command.hasSecondWord() || !command.getSecondWord().equals("cookie")) {
            System.out.println("Eat what? (try 'eat cookie')");
            return false;
        }

        Player player = game.getPlayer();
        if(!player.hasItem("cookie")) {
            System.out.println("You do not have a magic cookie.");
            return false;
        }

        player.removeItem("cookie");
        player.increaseWeightLimit(BONUS_WEIGHT);
        System.out.println("You ate the magic cookie. Your weight limit is now "
                + player.getWeightLimit() + ".");
        return false;
    }
}
