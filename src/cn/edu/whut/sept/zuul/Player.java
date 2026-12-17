package cn.edu.whut.sept.zuul;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 玩家类，保存玩家姓名、当前所在房间、走过的房间历史以及随身携带的物品。
 * 玩家可以携带任意数量的物品，但物品总重量不能超过负重上限。
 *
 * @author TCX
 * @version 1.0
 */
public class Player
{
    private final String name;
    private Room currentRoom;
    private final Deque<Room> roomHistory = new ArrayDeque<>();
    private final Map<String, Item> inventory = new LinkedHashMap<>();
    private int maxWeight;

    /**
     * 创建玩家。
     *
     * @param name 玩家姓名
     * @param startRoom 玩家出发时所在的房间
     * @param maxWeight 玩家初始负重上限
     */
    public Player(String name, Room startRoom, int maxWeight)
    {
        this.name = name;
        this.currentRoom = startRoom;
        this.maxWeight = maxWeight;
    }

    /**
     * 返回玩家姓名。
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回玩家当前所在的房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 将玩家移动到指定房间，并把之前的房间记入历史记录。
     *
     * @param nextRoom 目标房间
     */
    public void moveTo(Room nextRoom)
    {
        roomHistory.push(currentRoom);
        currentRoom = nextRoom;
    }

    /**
     * 返回上一个访问过的房间。
     *
     * @return 回退到的房间；没有可回退的房间时返回 null
     */
    public Room goBack()
    {
        if (roomHistory.isEmpty()) {
            return null;
        }
        currentRoom = roomHistory.pop();
        return currentRoom;
    }

    /**
     * 返回玩家携带的所有物品。
     *
     * @return 按拾取顺序排列的物品集合
     */
    public Collection<Item> getInventory()
    {
        return Collections.unmodifiableCollection(inventory.values());
    }

    /**
     * 根据名称获取玩家携带的物品。
     *
     * @param name 物品名称
     * @return 对应的物品，不存在时返回 null
     */
    public Item getItem(String name)
    {
        return inventory.get(name);
    }

    /**
     * 判断玩家是否携带指定名称的物品。
     *
     * @param name 物品名称
     * @return 携带该物品时返回 true，否则返回 false
     */
    public boolean hasItem(String name)
    {
        return inventory.containsKey(name);
    }

    /**
     * 把物品放入玩家背包。
     *
     * @param item 待放入的物品
     */
    public void addItem(Item item)
    {
        inventory.put(item.getName(), item);
    }

    /**
     * 根据名称移除玩家携带的物品。
     *
     * @param name 物品名称
     * @return 被移除的物品，不存在时返回 null
     */
    public Item removeItem(String name)
    {
        return inventory.remove(name);
    }

    /**
     * 返回玩家携带物品的总重量。
     *
     * @return 背包总重量
     */
    public int getTotalWeight()
    {
        int total = 0;
        for (Item item : inventory.values()) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 判断玩家是否还能携带指定物品。
     *
     * @param item 待判断的物品
     * @return 携带后不超过负重上限时返回 true，否则返回 false
     */
    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= maxWeight;
    }

    /**
     * 返回玩家的负重上限。
     *
     * @return 负重上限
     */
    public int getMaxWeight()
    {
        return maxWeight;
    }

    /**
     * 增加玩家的负重上限。
     *
     * @param amount 增加的重量
     */
    public void increaseMaxWeight(int amount)
    {
        maxWeight += amount;
    }
}
