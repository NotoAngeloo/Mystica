package me.angeloo.mystica.Components.Items;

import me.angeloo.mystica.Components.Items.Equipment.EquipmentType;
import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipment;
import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipmentIdentifier;
import me.angeloo.mystica.Components.Items.Equipment.ParsedEquipmentIdentifier;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import me.angeloo.mystica.Utility.ShapeRenderer.Icon.ConstructedIcons;

import java.util.HashMap;
import java.util.Map;

public class MysticaItemFactory {


    public MysticaEquipment createDefaultEquipment(String identifier){

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());

        ParsedEquipmentIdentifier parsed = MysticaEquipmentIdentifier.parse(identifier);


        return new MysticaEquipment(
                item.getIdentifier(),
                item.getName(),
                parsed.rarity(),
                item.getIcon(),
                parsed.playerClass(),
                parsed.type(),
                1,
                1

        );

    }

}
