package cn.edu.whut.sept.zuul;

/**
 * 帮助命令，打印游戏帮助信息和当前可用的命令词列表。
 *
 * @author TCX
 * @version 1.0
 */
public class HelpCommand extends Command
{
    /**
     * 创建帮助命令。
     *
     * @param secondWord 命令的第二个单词，本命令不使用
     */
    public HelpCommand(String secondWord)
    {
        super("help", secondWord);
    }

    /**
     * 执行帮助操作，在终端输出帮助说明和所有合法命令词。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        game.showCommands();
        return true;
    }
}
