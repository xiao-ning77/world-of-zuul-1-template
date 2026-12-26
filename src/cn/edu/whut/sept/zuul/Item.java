package cn.edu.whut.sept.zuul;

/**
 * 表示一个可放置在房间中或由玩家携带的物件。
 * 每个物件具有名称、描述和重量三个属性。
 *
 * @author 实训扩充实现
 * @version 1.0
 */

public class Item
{
    private String name;
    private String description;
    private int weight;

    /**
     * 创建一个物件。
     *
     * @param name 物件名称，用于 take、drop、eat 等命令中指定物件
     * @param description 物件的文字描述
     * @param weight 物件重量，须为非负数
     */
    public Item(String name, String description, int weight)
    {
        this.name = name;
        this.description = description;
        this.weight = weight;
    }

    /**
     * 返回物件名称。
     * @return 物件名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回物件描述。
     * @return 物件描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 返回物件重量。
     * @return 物件重量
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 返回用于输出的描述文本，包含名称、说明与重量。
     * @return 用于输出的描述文本，包含名称、说明与重量
     */
    public String getLongDescription()
    {
        return "  " + name + ": " + description + " (weight " + weight + ")";
    }
}
