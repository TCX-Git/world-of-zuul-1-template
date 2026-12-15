package cn.edu.whut.sept.zuul;

/**
 * 无法识别的命令，用于处理玩家输入了不存在的命令词的情况。
 *
 * @author TCX
 * @version 1.0
 */
public class UnknownCommand extends Command
{
    /**
     * 创建无法识别的命令。
     *
     * @param secondWord 命令的第二个单词，可能为 null
     */
    public UnknownCommand(String secondWord)
    {
        super(null, secondWord);
    }

    /**
     * 判断该命令是否无法识别。
     *
     * @return 始终返回 true
     */
    @Override
    public boolean isUnknown()
    {
        return true;
    }

    /**
     * 执行无法识别的命令，向玩家输出提示信息。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        System.out.println("I don't know what you mean...");
        return true;
    }
}
