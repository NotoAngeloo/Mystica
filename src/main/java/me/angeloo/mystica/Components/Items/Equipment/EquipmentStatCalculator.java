package me.angeloo.mystica.Components.Items.Equipment;

import me.angeloo.mystica.Components.Items.Equipment.Rolls.SkillRoll;
import me.angeloo.mystica.Components.ProfileComponents.PlayerEquipment;
import me.angeloo.mystica.Components.ProfileComponents.ProfileManager;
import me.angeloo.mystica.Mystica;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;

public class EquipmentStatCalculator {


    private final ProfileManager profileManager;

    public EquipmentStatCalculator(Mystica main){
        profileManager = main.getProfileManager();
    }

    public EquipmentStatResult allEquipmentStats(Player player) {

        EquipmentStatResult result = new EquipmentStatResult();

        PlayerEquipment playerEquipment =
                profileManager.getAnyProfile(player).getPlayerEquipment();

        for (MysticaEquipment piece : playerEquipment.getEquipment()) {

            if (piece == null) {
                continue;
            }

            result.add(calculateStatsOfThisEquipment(piece));
        }

        return result;
    }

    public EquipmentStatResult calculateStatsOfThisEquipment(
            MysticaEquipment equipment
    ) {

        EquipmentStatResult result = new EquipmentStatResult();

        int level = equipment.getLevel();

        EquipmentStats baseStats = equipment.getSlot().getBaseStats(level);

        for (StatType type : StatType.values()) {
            result.addStat(type, baseStats.get(type));
        }

        List<StatType> statRolls = equipment.getStatRolls();

        if(!statRolls.isEmpty()){

            StatType highStat = statRolls.get(0);
            StatType lowStat = statRolls.get(1);

            baseStats.add(highStat, highStat.getHighStatRollAmount(level));
            baseStats.add(lowStat, lowStat.getLowStatRollAmount(level));

        }

        List<SkillRoll> skillRolls = equipment.getSkillRolls();

        if(!skillRolls.isEmpty()){
            for (SkillRoll roll : equipment.getSkillRolls()) {
                result.addSkill(roll.skillId(), roll.amount());
            }
        }


        return result;
    }



}
