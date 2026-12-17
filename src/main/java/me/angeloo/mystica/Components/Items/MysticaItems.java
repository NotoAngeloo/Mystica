package me.angeloo.mystica.Components.Items;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Items.Equipment.EquipmentType;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import me.angeloo.mystica.Utility.ShapeRenderer.Icon.ConstructedIcons;

import javax.annotation.Nullable;

public enum MysticaItems {

    COMMON_ASSASSIN_WEAPON(
            MysticaItemType.EQUIPMENT,
            "common_assassin_weapon",
            "dagger",
            ItemRarity.COMMON,
            ConstructedIcons.ASSASSIN_WEAPON_COMMON,
            PlayerClass.ASSASSIN,
            EquipmentType.WEAPON
    ),

    UNIDENTIFIED_COMMON_WEAPON(
            MysticaItemType.UNIDENTIFIED,
            "unidentified_common_weapon",
            "Unidentified Weapon",
            ItemRarity.COMMON,
            ConstructedIcons.ASSASSIN_WEAPON_COMMON,
            null,
            EquipmentType.WEAPON
    ),

    SOUL_STONE(
            MysticaItemType.STACKABLE,
            "soul_stone",
            "Soul Stone",
            ItemRarity.EPIC,
            ConstructedIcons.ASSASSIN_WEAPON_COMMON,
            null,
            null
    );

    private final MysticaItemType type;
    private final String identifier;
    private final String name;
    private final ItemRarity itemRarity;
    private final ConstructedIcon icon;
    private final PlayerClass playerClass;
    private final EquipmentType equipmentType;

    MysticaItems(
            MysticaItemType type,
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon,
            @Nullable PlayerClass playerClass,
            @Nullable EquipmentType equipmentType
    ){
        this.type = type;
        this.identifier = identifier;
        this.name = name;
        this.itemRarity = rarity;
        this.icon = icon;
        this.playerClass = playerClass;
        this.equipmentType = equipmentType;
    }

    public String getIdentifier() {
        return identifier;
    }

    public String getName() {
        return name;
    }

    public ConstructedIcon getIcon() {
        return icon;
    }

    public ItemRarity getItemRarity() {
        return itemRarity;
    }

    public PlayerClass getPlayerClass() {
        return playerClass;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public MysticaItemType getType() {
        return type;
    }
}
