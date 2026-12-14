package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 该类负责从标准输入读取玩家输入，并将其解析为命令对象。
 *
 * @author TCX
 * @version 1.0
 */
public class Parser
{
    /** 合法命令词集合。 */
    private CommandWords commands;
    /** 标准输入读取器。 */
    private Scanner reader;

    /**
     * 创建解析器，并初始化命令词集合与输入读取器。
     */
    public Parser()
    {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 读取一行玩家输入，并解析为命令对象。
     * 输入的第一个单词作为命令词，第二个单词作为命令参数；
     * 若第一个单词不是合法命令，则返回一个无法识别的命令。
     *
     * @return 解析得到的命令
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        System.out.print("> ");

        inputLine = reader.nextLine();

        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            word1 = tokenizer.next();   
            if(tokenizer.hasNext()) {
                word2 = tokenizer.next();
            }
        }

        if(commands.isCommand(word1)) {
            return new Command(word1, word2);
        }
        else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印当前支持的所有命令词。
     */
    public void showCommands()
    {
        commands.showAll();
    }
}
