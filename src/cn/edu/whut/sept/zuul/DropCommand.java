package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collection;

/**
 * 丢弃命令，将玩家携带的指定物品或全部物品放回当前房间。
 *
 * @author TCX
 * @version 1.0
 */
public class DropCommand extends Command
{
    /**
     * 创建丢弃命令。
     *
     * @param secondWord 要丢弃的物品名称，或 all 表示全部丢弃
     */
    public DropCommand(String secondWord)
    {
        super(secondWord);
    }

    /**
     * 执行丢弃操作。未指定物品时打印提示，物品不在背包中时给出提示；
     * 指定 all 时把背包中的所有物品放回当前房间。
     *
     * @param game 当前游戏对象
     * @return 始终返回 true，游戏继续运行
     */
    @Override
    public boolean execute(Game game)
    {
        if (!hasSecondWord()) {
            System.out.println("Drop what?");
            return true;
        }

        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();
        String itemName = getSecondWord();

        if ("all".equals(itemName)) {
            dropAll(player, room);
            return true;
        }

        Item item = player.removeItem(itemName);
        if (item == null) {
            System.out.println("You are not carrying " + itemName + ".");
            return true;
        }
        room.addItem(item);
        System.out.println("You dropped " + itemName + ".");
        return true;
    }

    /**
     * 把玩家背包中的所有物品放回房间。
     *
     * @param player 玩家
     * @param room 当前房间
     */
    private void dropAll(Player player, Room room)
    {
        Collection<Item> items = new ArrayList<>(player.getInventory());
        if (items.isEmpty()) {
            System.out.println("You are not carrying anything.");
            return;
        }
        for (Item item : items) {
            player.removeItem(item.getName());
            room.addItem(item);
        }
        System.out.println("You dropped all your items.");
    }
}
