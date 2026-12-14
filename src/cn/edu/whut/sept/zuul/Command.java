package cn.edu.whut.sept.zuul;

/**
 * 该类表示玩家输入的一条命令，保存命令词和可选的第二个单词。
 * 命令由解析器根据玩家输入生成，并由游戏主控类负责执行。
 *
 * @author TCX
 * @version 1.0
 */
public class Command
{
    private String commandWord;
    private String secondWord;

    /**
     * 创建一条命令。
     *
     * @param firstWord 命令词，输入无法识别时为空
     * @param secondWord 命令的第二个单词，没有时为空
     */
    public Command(String firstWord, String secondWord)
    {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 返回命令词。
     *
     * @return 命令词，输入无法识别时为 null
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
     * @return 命令词为空时返回 true，否则返回 false
     */
    public boolean isUnknown()
    {
        return (commandWord == null);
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
}
