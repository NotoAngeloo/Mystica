package me.angeloo.mystica.Components.Items;


import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import org.bukkit.configuration.ConfigurationSection;

import java.util.Map;


public final class StackableItem extends MysticaItem{

    private final int amount;

    public StackableItem(
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon,
            int amount
    ){
        super(identifier, name, rarity, icon);

        this.amount = amount;

    }

    public int getAmount(){
        return amount;
    }


    @Override
    public Map<String, Object> serialize(){

        Map<String, Object> map = super.serialize();

        //slot and class derived from identifier

        map.put("amount", amount);

        return map;
    }

    public static StackableItem deserialize(ConfigurationSection section){
        String identifier =
                section.getString("identifier");

        if (identifier == null) {
            throw new IllegalArgumentException(
                    "Stackable item is missing an identifier"
            );
        }

        int amount = section.getInt("amount", 1);

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());

        return new StackableItem(
                item.getIdentifier(),
                item.getName(),
                item.getItemRarity(),
                item.getIcon(),
                amount
        );

    }

}
