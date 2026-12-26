package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * 表示一个房间，保存房间描述、各方向出口以及房间内的物件。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.0
 */

public class Room
{
    private String description;
    private Map<String, Room> exits;
    private Map<String, Item> items;

    /**
     * 创建一个不含出口与物件的房间。
     *
     * @param description 房间描述
     */
    public Room(String description)
    {
        this.description = description;
        exits = new LinkedHashMap<>();
        items = new LinkedHashMap<>();
    }

    /**
     * 设置一个方向的出口。
     *
     * @param direction 方向名称
     * @param neighbor 该方向连接的房间
     */
    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    /**
     * 向房间内添加一个物件。
     *
     * @param itemName 物件在房间中的名称
     * @param item 物件对象
     */
    public void addItem(String itemName, Item item)
    {
        items.put(itemName, item);
    }

    /**
     * 按名称获取房间内的物件。
     *
     * @param itemName 物件名称
     * @return 对应物件，不存在时返回 null
     */
    public Item getItem(String itemName)
    {
        return items.get(itemName);
    }

    /**
     * 从房间中移除一个物件。
     *
     * @param itemName 物件名称
     * @return 被移除的物件，不存在时返回 null
     */
    public Item removeItem(String itemName)
    {
        return items.remove(itemName);
    }

    /**
     * 返回房间内所有物件。
     * @return 房间内所有物件
     */
    public Collection<Item> getItems()
    {
        return items.values();
    }

    /**
     * 返回房间内物件数量。
     * @return 房间内物件数量
     */
    public int getItemCount()
    {
        return items.size();
    }

    /**
     * 返回房间内所有物件的总重量。
     * @return 房间内所有物件的总重量
     */
    public int getTotalItemWeight()
    {
        int total = 0;
        for(Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 返回房间的简短描述。
     * @return 房间的简短描述
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 返回房间的完整描述，包含出口列表。
     * @return 房间的完整描述，包含出口列表
     */
    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 返回由所有出口方向拼成的说明字符串。
     * @return 由所有出口方向拼成的说明字符串
     */
    private String getExitString()
    {
        StringBuilder returnString = new StringBuilder("Exits:");
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString.append(" ").append(exit);
        }
        return returnString.toString();
    }

    /**
     * 查询指定方向的出口房间。
     *
     * @param direction 方向名称
     * @return 邻接房间，该方向无出口时返回 null
     */
    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
