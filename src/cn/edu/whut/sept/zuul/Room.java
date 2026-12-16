package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * 该类表示游戏地图中的一个房间，保存房间描述、通向其他房间的出口以及房间内的物品。
 *
 * @author TCX
 * @version 1.0
 */
public class Room
{
    private String description;
    private HashMap<String, Room> exits;
    private Map<String, Item> items;

    /**
     * 创建一个房间。
     *
     * @param description 房间的描述
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
        items = new LinkedHashMap<>();
    }

    /**
     * 为房间添加一个出口。
     *
     * @param direction 出口方向
     * @param neighbor 该方向上的相邻房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 返回房间的简短描述。
     *
     * @return 房间描述
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 返回房间的完整描述，包括当前所处位置、所有出口和房间内的物品。
     *
     * @return 完整描述文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString() + "\n" + getItemString();
    }

    /**
     * 生成房间所有出口的字符串表示。
     *
     * @return 以 "Exits:" 开头的出口列表
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 返回指定方向的相邻房间。
     *
     * @param direction 方向
     * @return 该方向的房间，不存在时返回 null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }

    /**
     * 向房间中添加一个物品。如果已存在同名物品，则替换原有物品。
     *
     * @param item 待添加的物品
     */
    public void addItem(Item item)
    {
        items.put(item.getName(), item);
    }

    /**
     * 根据名称从房间中移除物品。
     *
     * @param name 物品名称
     * @return 被移除的物品，不存在时返回 null
     */
    public Item removeItem(String name)
    {
        return items.remove(name);
    }

    /**
     * 根据名称获取房间中的物品。
     *
     * @param name 物品名称
     * @return 对应的物品，不存在时返回 null
     */
    public Item getItem(String name)
    {
        return items.get(name);
    }

    /**
     * 判断房间中是否存在指定名称的物品。
     *
     * @param name 物品名称
     * @return 存在时返回 true，否则返回 false
     */
    public boolean hasItem(String name)
    {
        return items.containsKey(name);
    }

    /**
     * 返回房间内的所有物品。
     *
     * @return 按放入顺序排列的物品集合
     */
    public Collection<Item> getItems()
    {
        return Collections.unmodifiableCollection(items.values());
    }

    /**
     * 返回房间内所有物品的总重量。
     *
     * @return 物品总重量
     */
    public int getTotalWeight()
    {
        int total = 0;
        for (Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 生成房间内所有物品的字符串表示。
     *
     * @return 物品列表，房间内没有物品时返回 "Items: none"
     */
    private String getItemString()
    {
        if (items.isEmpty()) {
            return "Items: none";
        }
        StringBuilder result = new StringBuilder("Items:");
        for (Item item : items.values()) {
            result.append("\n  ").append(item);
        }
        return result.toString();
    }
}
