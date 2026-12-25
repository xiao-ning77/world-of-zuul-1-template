package cn.edu.whut.sept.zuul;

public class QuitCommand implements CommandAction
{
    @Override
    public boolean execute(Game game, Command command)
    {
        if(command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        return true;
    }
}
