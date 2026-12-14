package cn.edu.whut.sept.zuul;

/**
 * 该类维护游戏中所有合法的命令词，并提供命令判断与命令列表打印功能。
 *
 * @author TCX
 * @version 1.0
 */
public class CommandWords
{
    /** 当前版本支持的所有命令词。 */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 创建一个命令词集合。
     */
    public CommandWords()
    {
        // nothing to do at the moment...
    }

    /**
     * 判断给定单词是否为合法命令词。
     *
     * @param aString 待判断的单词
     * @return 是合法命令词时返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        for(int i = 0; i < validCommands.length; i++) {
            if(validCommands[i].equals(aString))
                return true;
        }
        return false;
    }

    /**
     * 在终端打印所有合法命令词。
     */
    public void showAll()
    {
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
