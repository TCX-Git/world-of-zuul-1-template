package cn.edu.whut.sept.zuul;

/**
 * 所有游戏命令的抽象基类。
 * 每条命令保存命令词和可选的第二个单词，并封装自身的执行逻辑。
 * 新增命令时继承本类并在 CommandWords 中注册即可，无需修改 Game 的命令分派代码。
 *
 * @author TCX
 * @version 1.0
 */
public abstract class Command
{
    private final String commandWord;
    private final String secondWord;

    /**
     * 创建一条命令。
     *
     * @param commandWord 命令词
     * @param secondWord 命令的第二个单词，没有时为 null
     */
    protected Command(String commandWord, String secondWord)
    {
        this.commandWord = commandWord;
        this.secondWord = secondWord;
    }

    /**
     * 返回命令词。
     *
     * @return 命令词
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 返回命令的第二个单词。
     *
     * @return 第二个单词，不存在时为 null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断该命令是否无法识别。
     *
     * @return 无法识别时返回 true，否则返回 false
     */
    public boolean isUnknown()
    {
        return false;
    }

    /**
     * 判断该命令是否带有第二个单词。
     *
     * @return 带有第二个单词时返回 true，否则返回 false
     */
    public boolean hasSecondWord()
    {
        return (secondWord != null);
    }

    /**
     * 执行该命令。
     *
     * @param game 当前游戏对象
     * @return 游戏是否继续运行；返回 false 表示结束游戏
     */
    public abstract boolean execute(Game game);
}
