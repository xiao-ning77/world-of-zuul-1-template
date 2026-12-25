package cn.edu.whut.sept.zuul;

public interface CommandAction
{
    boolean execute(Game game, Command command);
}
