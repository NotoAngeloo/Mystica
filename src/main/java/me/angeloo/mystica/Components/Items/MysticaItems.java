package me.angeloo.mystica.Components.Items;

import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import me.angeloo.mystica.Utility.ShapeRenderer.Icon.ConstructedIcons;

public enum MysticaItems {

    COMMON_ASSASSIN_WEAPON(
            "common_assassin_weapon",
            "dagger",
            ConstructedIcons.ASSASSIN_WEAPON_COMMON
    );

    private final String identifier;
    private final String name;
    private final ConstructedIcon icon;

    MysticaItems(
            String identifier,
            String name,
            ConstructedIcon icon
    ){
        this.identifier = identifier;
        this.name = name;
        this.icon = icon;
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
}
