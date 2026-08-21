package me.angeloo.mystica.Components.Items.Equipment;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Items.ItemRarity;

public record ParsedEquipmentIdentifier(
        ItemRarity rarity,
        PlayerClass playerClass,
        EquipmentType type
) {
}
