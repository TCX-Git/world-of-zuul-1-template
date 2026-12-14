package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 该类表示游戏地图中的一个房间，保存房间描述以及通向其他房间的出口。
 *
 * @author TCX
 * @version 1.0
 */
public class Room
{
    private String description;
    private HashMap<String, Room> exits;

    /**
     * 创建一个房间。
     *
     * @param description 房间的描述
     */
    public Room(String description)
    {
        this.description = description;
        exits = new HashMap<>();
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
     * 返回房间的完整描述，包括当前所处位置和所有出口。
     *
     * @return 完整描述文本
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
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
}
