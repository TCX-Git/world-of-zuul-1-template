package cn.edu.whut.sept.zuul;

/**
 * 退出命令，用于结束游戏。
 * 如果命令带有额外的第二个单词，则提示用户并继续游戏。
 *
 * @author TCX
 * @version 1.0
 */
public class QuitCommand extends Command
{
    /**
     * 创建退出命令。
     *
     * @param secondWord 命令的第二个单词，存在时视为无效参数
     */
    public QuitCommand(String secondWord)
    {
        super("quit", secondWord);
    }

    /**
     * 执行退出操作。
     *
     * @param game 当前游戏对象
     * @return 没有额外参数时返回 false 表示结束游戏，否则返回 true
     */
    @Override
    public boolean execute(Game game)
    {
        if (hasSecondWord()) {
            System.out.println("Quit what?");
            return true;
        }
        return false;
    }
}
