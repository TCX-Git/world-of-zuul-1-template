package cn.edu.whut.sept.zuul;

/**
 * 移动命令，控制玩家沿指定方向进入相邻房间。
 *
 * @author TCX
 * @version 1.0
 */
public class GoCommand extends Command
{
    /**
     * 创建移动命令。
     *
     * @param secondWord 移动方向
     */
    public GoCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行移动操作。未指定方向或出口不存在时打印提示信息，
     * 否则进入目标房间并输出房间描述。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        if (!hasSecondWord()) {
            System.out.println("Go where?");
            return true;
        }

        Player player = game.getPlayer();
        Room nextRoom = player.getCurrentRoom().getExit(getSecondWord());
        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            player.moveTo(nextRoom);
            System.out.println(nextRoom.getLongDescription());
        }
        return true;
    }
}
