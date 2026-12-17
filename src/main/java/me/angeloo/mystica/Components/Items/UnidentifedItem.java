package me.angeloo.mystica.Components.Items;

import me.angeloo.mystica.Components.Items.Equipment.EquipmentType;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import org.bukkit.configuration.ConfigurationSection;

import java.util.Map;

public final class UnidentifedItem extends MysticaItem{

    private final EquipmentType slot;
    private final int level;
    private final int tier;

    public UnidentifedItem(
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon,
            EquipmentType slot,
            int level,
            int tier
    ){
        super(identifier, name, rarity, icon);

        this.slot = slot;
        this.level = level;
        this.tier = tier;
    }


    public EquipmentType getSlot() {
        return slot;
    }

    public int getLevel() {
        return level;
    }

    public int getTier() {
        return tier;
    }

    @Override
    public Map<String, Object> serialize(){

        Map<String, Object> map = super.serialize();

        //slot and rarity derived from identifier

        map.put("level", level);
        map.put("tier", tier);


        return map;
    }

    public static UnidentifedItem deserialize(ConfigurationSection section){

        String identifier = section.getString("identifier");

        if(identifier == null){
            throw new IllegalArgumentException("unidentified missing identifier");
        }

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());

        int level = section.getInt("level");
        int tier = section.getInt("tier");

        return new UnidentifedItem(
                item.getIdentifier(),
                item.getName(),
                item.getItemRarity(),
                item.getIcon(),
                item.getEquipmentType(),
                level,
                tier
        );

    }

}


