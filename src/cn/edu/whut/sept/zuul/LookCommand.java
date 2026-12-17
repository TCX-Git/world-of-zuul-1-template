package cn.edu.whut.sept.zuul;

/**
 * 查看命令，输出当前房间的描述、出口以及房间内的所有物品信息。
 *
 * @author TCX
 * @version 1.0
 */
public class LookCommand extends Command
{
    /**
     * 创建查看命令。
     *
     * @param secondWord 命令的第二个单词，本命令不使用
     */
    public LookCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行查看操作，打印当前房间的完整信息。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        System.out.println(game.getPlayer().getCurrentRoom().getLongDescription());
        return true;
    }
}
