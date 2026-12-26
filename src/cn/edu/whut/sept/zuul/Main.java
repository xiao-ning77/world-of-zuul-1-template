package cn.edu.whut.sept.zuul;

/**
 * 程序入口类，负责创建 Game 实例并启动游戏主循环。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class Main {
    /**
     * 创建 Main 实例。
     */
    public Main()
    {
    }


    /**
     * 启动 World of Zuul 游戏。
     *
     * @param args 命令行参数，本程序未使用
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}
