package me.angeloo.mystica.Components.Items.Equipment;

import me.angeloo.mystica.Components.Items.Equipment.Rolls.SkillRoll;

import me.angeloo.mystica.Components.ProfileComponents.PlayerEquipment;
import me.angeloo.mystica.Components.ProfileComponents.PlayerProfile;
import me.angeloo.mystica.Components.ProfileComponents.Profile;
import me.angeloo.mystica.Components.ProfileComponents.ProfileManager;
import me.angeloo.mystica.Mystica;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class GearReader {

    private final ProfileManager profileManager;
    private final EquipmentStatCalculator equipmentStatCalculator;

    public GearReader(Mystica main){
        profileManager = main.getProfileManager();
        equipmentStatCalculator = new EquipmentStatCalculator(main);

    }

    public void setGearStats(Player player) {

        Profile profile = profileManager.getAnyProfile(player);

        EquipmentStatResult result = equipmentStatCalculator.allEquipmentStats(player);

        profile.getGearStats().setAllGearStats(
                result.getStat(StatType.ATTACK),
                result.getStat(StatType.HEALTH),
                result.getStat(StatType.DEFENSE),
                result.getStat(StatType.MAGIC_DEFENSE),
                result.getStat(StatType.CRIT)
        );

        profile.getSkillLevels().setAllSkillLevelBonus(
                result.getSkill(1),
                result.getSkill(2),
                result.getSkill(3),
                result.getSkill(4),
                result.getSkill(5),
                result.getSkill(6),
                result.getSkill(7),
                result.getSkill(8)
        );
    }



}
