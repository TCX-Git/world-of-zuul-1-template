package cn.edu.whut.sept.zuul;

import java.util.Collection;

/**
 * 物品列表命令，打印当前房间内的所有物品及总重量，
 * 以及玩家随身携带的所有物品及总重量。
 *
 * @author TCX
 * @version 1.0
 */
public class ItemsCommand extends Command
{
    /**
     * 创建物品列表命令。
     *
     * @param secondWord 命令的第二个单词，本命令不使用
     */
    public ItemsCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行物品列表操作，分别输出房间物品和玩家背包物品的清单与总重量。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();

        System.out.println("Items in this room:");
        printItems(room.getItems());
        System.out.println("Total weight in room: " + room.getTotalWeight());

        System.out.println();
        System.out.println("Items you are carrying:");
        printItems(player.getInventory());
        System.out.println("Total weight carried: " + player.getTotalWeight()
                + " / " + player.getMaxWeight());
        return true;
    }

    /**
     * 逐行打印物品集合，集合为空时打印 none。
     *
     * @param items 待打印的物品集合
     */
    private void printItems(Collection<Item> items)
    {
        if (items.isEmpty()) {
            System.out.println("  none");
            return;
        }
        for (Item item : items) {
            System.out.println("  " + item);
        }
    }
}
