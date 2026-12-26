package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 表示游戏中的玩家。
 * 玩家保存姓名、当前所在房间、随身物品以及可携带的重量上限；
 * 拾取物品时须检查总重量是否超过上限。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class Player
{
    private String name;
    private Room currentRoom;
    private Map<String, Item> items;
    private int weightLimit;

    /**
     * 创建玩家，初始重量上限为 20。
     *
     * @param name 玩家姓名
     * @param startRoom 玩家初始所在房间
     */
    public Player(String name, Room startRoom)
    {
        this(name, startRoom, 20);
    }

    /**
     * 创建玩家并指定负重上限。
     *
     * @param name 玩家姓名
     * @param startRoom 玩家初始所在房间
     * @param weightLimit 初始负重上限
     */
    public Player(String name, Room startRoom, int weightLimit)
    {
        this.name = name;
        this.currentRoom = startRoom;
        this.items = new LinkedHashMap<>();
        this.weightLimit = weightLimit;
    }

    /**
     * 返回玩家姓名。
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回玩家当前所在房间。
     * @return 玩家当前所在房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 更新玩家当前所在房间。
     *
     * @param room 新的当前房间
     */
    public void setCurrentRoom(Room room)
    {
        this.currentRoom = room;
    }

    /**
     * 返回玩家随身携带的所有物件。
     * @return 玩家随身携带的所有物件
     */
    public Collection<Item> getItems()
    {
        return items.values();
    }

    /**
     * 返回当前负重上限。
     * @return 当前负重上限
     */
    public int getWeightLimit()
    {
        return weightLimit;
    }

    /**
     * 提升负重上限，用于吃掉魔法饼干后的能力增长。
     *
     * @param amount 增加的重量上限
     */
    public void increaseWeightLimit(int amount)
    {
        weightLimit += amount;
    }

    /**
     * 返回随身物品总重量。
     * @return 随身物品总重量
     */
    public int getTotalWeight()
    {
        int total = 0;
        for(Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 判断再携带一个物件后是否超过负重上限。
     *
     * @param item 待拾取的物件
     * @return 不超过上限时返回 true，否则返回 false
     */
    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= weightLimit;
    }

    /**
     * 把一个物件加入随身物品。
     *
     * @param item 要加入的物件
     */
    public void addItem(Item item)
    {
        items.put(item.getName(), item);
    }

    /**
     * 按名称取出并移除一个随身物件。
     *
     * @param itemName 物件名称
     * @return 被移除的物件，若不存在则返回 null
     */
    public Item removeItem(String itemName)
    {
        return items.remove(itemName);
    }

    /**
     * 判断玩家是否携带指定物件。
     *
     * @param itemName 物件名称
     * @return 携带时返回 true，否则返回 false
     */
    public boolean hasItem(String itemName)
    {
        return items.containsKey(itemName);
    }

    /**
     * 丢弃随身携带的全部物品。
     *
     * @return 被丢弃的所有物件
     */
    public Collection<Item> removeAllItems()
    {
        Collection<Item> dropped = new LinkedHashMap<>(items).values();
        items.clear();
        return dropped;
    }
}
