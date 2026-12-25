package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class Room
{
    private String description;
    private Map<String, Room> exits;
    private Map<String, Item> items;

    public Room(String description)
    {
        this.description = description;
        exits = new LinkedHashMap<>();
        items = new LinkedHashMap<>();
    }

    public void setExit(String direction, Room neighbor)
    {
        exits.put(direction, neighbor);
    }

    public void addItem(String itemName, Item item)
    {
        items.put(itemName, item);
    }

    public Item getItem(String itemName)
    {
        return items.get(itemName);
    }

    public Item removeItem(String itemName)
    {
        return items.remove(itemName);
    }

    public Collection<Item> getItems()
    {
        return items.values();
    }

    public int getItemCount()
    {
        return items.size();
    }

    public int getTotalItemWeight()
    {
        int total = 0;
        for(Item item : items.values()) {
            total += item.getWeight();
        }
        return total;
    }

    public String getShortDescription()
    {
        return description;
    }

    public String getLongDescription()
    {
        return "You are " + description + ".\n" + getExitString();
    }

    private String getExitString()
    {
        StringBuilder returnString = new StringBuilder("Exits:");
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString.append(" ").append(exit);
        }
        return returnString.toString();
    }

    public Room getExit(String direction)
    {
        return exits.get(direction);
    }
}
