package me.angeloo.mystica.Components.Items.Equipment.Rolls;

import me.angeloo.mystica.Components.Items.Equipment.StatType;

import java.util.List;

public record EquipmentRolls(

        StatType highStat,
        StatType lowStat,
        List<SkillRoll> skillRolls

) {
}
