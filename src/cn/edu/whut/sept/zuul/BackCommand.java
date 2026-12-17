package cn.edu.whut.sept.zuul;

/**
 * 回退命令，将玩家带回上一个访问过的房间。
 * 连续使用该命令可以逐层回退，直到返回游戏起点。
 *
 * @author TCX
 * @version 1.0
 */
public class BackCommand extends Command
{
    /**
     * 创建回退命令。
     *
     * @param secondWord 命令的第二个单词，本命令不使用
     */
    public BackCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行回退操作，返回上一个房间并输出其描述。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        Room previousRoom = game.getPlayer().goBack();
        if (previousRoom == null) {
            System.out.println("You are at the start. You can't go back.");
        }
        else {
            System.out.println(previousRoom.getLongDescription());
        }
        return true;
    }
}
