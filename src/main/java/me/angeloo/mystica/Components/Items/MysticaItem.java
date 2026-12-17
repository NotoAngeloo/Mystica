package me.angeloo.mystica.Components.Items;


import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipment;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import org.bukkit.configuration.ConfigurationSection;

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

        return map;
    }

    public static MysticaItem deserialize(ConfigurationSection section){

        String identifier = section.getString("identifier");

        if(identifier == null){
            throw new IllegalArgumentException("item missing identifier");
        }

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());

        MysticaItemType type = item.getType();

        switch (type){
            case EQUIPMENT -> {
                return MysticaEquipment.deserialize(section);
            }
            case STACKABLE -> {
                return StackableItem.deserialize(section);
            }
            case UNIDENTIFIED -> {
                return UnidentifedItem.deserialize(section);
            }
        }

        return null;
    }


}

