package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Player
{
    private String name;
    private Room currentRoom;
    private Map<String, Item> items;
    private int weightLimit;

    public Player(String name, Room startRoom)
    {
        this(name, startRoom, 20);
    }

    public Player(String name, Room startRoom, int weightLimit)
    {
        this.name = name;
        this.currentRoom = startRoom;
        this.items = new LinkedHashMap<>();
        this.weightLimit = weightLimit;
    }

    public String getName()
    {
        return name;
    }

    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    public void setCurrentRoom(Room room)
    {
        this.currentRoom = room;
    }

    public Collection<Item> getItems()
    {
        return items.values();
    }

    public int getWeightLimit()
    {
        return weightLimit;
    }

    public void increaseWeightLimit(int amount)
    {
        weightLimit += amount;
    }

    public int getTotalWeight()
    {
        int total = 0;
        for(Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    public boolean canCarry(Item item)
    {
        return getTotalWeight() + item.getWeight() <= weightLimit;
    }

    public void addItem(Item item)
    {
        items.put(item.getName(), item);
    }

    public Item removeItem(String itemName)
    {
        return items.remove(itemName);
    }

    public boolean hasItem(String itemName)
    {
        return items.containsKey(itemName);
    }

    public Collection<Item> removeAllItems()
    {
        Collection<Item> dropped = new LinkedHashMap<>(items).values();
        items.clear();
        return dropped;
    }
}
