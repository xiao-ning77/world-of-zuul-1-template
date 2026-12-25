package cn.edu.whut.sept.zuul;

public class HelpCommand implements CommandAction
{
    @Override
    public boolean execute(Game game, Command command)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.getParser().showCommands();
        return false;
    }
}
