package me.angeloo.mystica.Components.Items;


import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;

import java.util.HashMap;
import java.util.Map;

public abstract class MysticaItem {

    private final String identifier;
    private final String name;
    private final ItemRarity rarity;
    private final ConstructedIcon icon;

    protected MysticaItem(
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon
    ){
        this.identifier = identifier;
        this.name = name;
        this.rarity = rarity;
        this.icon = icon;
    }

    public String getIdentifier() {
        return identifier;
    }

    public String getName() {
        return name;
    }

    public ItemRarity getRarity() {
        return rarity;
    }

    public ConstructedIcon getIcon() {
        return icon;
    }

    public Map<String, Object> serialize(){

        Map<String, Object> map = new HashMap<>();

        map.put("identifier", identifier);

        /*

        rest of data derived from itentifer, saved in registry. for example "soul_stone" rarity = epic, icon = icon etc

         */

        return map;
    }
}

