package cn.edu.whut.sept.zuul;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * 该类维护游戏中所有合法的命令词，并根据命令词创建对应的命令对象。
 * 新增命令时只需在构造函数中注册命令词与命令类的对应关系。
 *
 * @author TCX
 * @version 1.0
 */
public class CommandWords
{
    /** 命令词到命令构造函数的映射，保持注册顺序。 */
    private final Map<String, Function<String, Command>> commands;

    /**
     * 创建命令词集合，并注册当前支持的所有命令。
     */
    public CommandWords()
    {
        commands = new LinkedHashMap<>();
        commands.put("go", GoCommand::new);
        commands.put("back", BackCommand::new);
        commands.put("look", LookCommand::new);
        commands.put("take", TakeCommand::new);
        commands.put("drop", DropCommand::new);
        commands.put("items", ItemsCommand::new);
        commands.put("eat", EatCommand::new);
        commands.put("quit", QuitCommand::new);
        commands.put("help", HelpCommand::new);
    }

    /**
     * 判断给定单词是否为合法命令词。
     *
     * @param aString 待判断的单词
     * @return 是合法命令词时返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        return commands.containsKey(aString);
    }

    /**
     * 根据命令词和第二个单词创建对应的命令对象。
     * 命令词不合法时返回无法识别的命令。
     *
     * @param commandWord 命令词，可能为 null
     * @param secondWord 命令的第二个单词，可能为 null
     * @return 对应的命令对象
     */
    public Command createCommand(String commandWord, String secondWord)
    {
        Function<String, Command> factory = commands.get(commandWord);
        if (factory == null) {
            return new UnknownCommand(secondWord);
        }
        return factory.apply(secondWord);
    }

    /**
     * 在终端打印所有合法命令词。
     */
    public void showAll()
    {
        for (String command : commands.keySet()) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
