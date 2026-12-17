package cn.edu.whut.sept.zuul;

/**
 * 拾取命令，从当前房间拾取指定物品放入玩家背包。
 * 如果携带该物品后超过负重上限，则拒绝拾取并给出提示。
 *
 * @author TCX
 * @version 1.0
 */
public class TakeCommand extends Command
{
    /**
     * 创建拾取命令。
     *
     * @param secondWord 要拾取的物品名称
     */
    public TakeCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行拾取操作。未指定物品、物品不存在或超过负重时打印提示信息，
     * 否则把物品从房间移入玩家背包。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        if (!hasSecondWord()) {
            System.out.println("Take what?");
            return true;
        }

        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();
        String itemName = getSecondWord();
        Item item = room.getItem(itemName);

        if (item == null) {
            System.out.println("There is no " + itemName + " here.");
            return true;
        }
        if (!player.canCarry(item)) {
            System.out.println("You cannot carry " + itemName + ": it is too heavy.");
            return true;
        }

        room.removeItem(itemName);
        player.addItem(item);
        System.out.println("You took " + itemName + ".");
        return true;
    }
}
