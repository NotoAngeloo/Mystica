package me.angeloo.mystica.Components.Items.Equipment;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Items.ItemRarity;

public final class MysticaEquipmentIdentifier {

    private MysticaEquipmentIdentifier(){

    }

    /*

    rarity_class_slot"
     */

    public static ParsedEquipmentIdentifier parse(String identifier){
        String[] parts = identifier.split("_");

        if(parts.length != 3){
            throw new IllegalArgumentException(
                    "invalid equipment identifier"
            );
        }

        return new ParsedEquipmentIdentifier(
                ItemRarity.valueOf(parts[0].toUpperCase()),
                PlayerClass.valueOf(parts[1].toUpperCase()),
                EquipmentType.valueOf(parts[2].toUpperCase())
        );
    }



}
