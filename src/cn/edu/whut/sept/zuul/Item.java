package cn.edu.whut.sept.zuul;

/**
 * 物品类，表示游戏中可以放在房间内或由玩家携带的物件。
 * 每个物品包含名称、描述和重量三个属性。
 *
 * @author TCX
 * @version 1.0
 */
public class Item
{
    private final String name;
    private final String description;
    private final int weight;

    /**
     * 创建一个物品。
     *
     * @param name 物品名称
     * @param description 物品描述
     * @param weight 物品重量
     */
    public Item(String name, String description, int weight)
    {
        this.name = name;
        this.description = description;
        this.weight = weight;
    }

    /**
     * 返回物品名称。
     *
     * @return 物品名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回物品描述。
     *
     * @return 物品描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 返回物品重量。
     *
     * @return 物品重量
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 返回物品的文本表示，包含名称、描述和重量。
     *
     * @return 物品信息字符串
     */
    @Override
    public String toString()
    {
        return name + " - " + description + " (weight " + weight + ")";
    }
}
