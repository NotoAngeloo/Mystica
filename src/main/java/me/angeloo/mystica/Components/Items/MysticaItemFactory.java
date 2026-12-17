package me.angeloo.mystica.Components.Items;


import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipment;

public class MysticaItemFactory {


    public MysticaEquipment createDefaultEquipment(String identifier){

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());


        return new MysticaEquipment(
                item.getIdentifier(),
                item.getName(),
                item.getItemRarity(),
                item.getIcon(),
                item.getPlayerClass(),
                item.getEquipmentType(),
                1,
                1

        );

    }

}
