package me.angeloo.mystica.Components.Items.Equipment.Rolls;

import io.lumine.mythic.api.skills.Skill;
import me.angeloo.mystica.Components.Items.Equipment.StatType;
import me.angeloo.mystica.Components.Items.ItemRarity;

import java.util.*;

public class EquipmentRollGenerator {



    //0 is high stat, 1 is low stat
    public static List<StatType> generateStatRolls(ItemRarity rarity){

        if(rarity.equals(ItemRarity.COMMON)){
            return new ArrayList<>();
        }

        List<StatType> availableStats = new ArrayList<>();
        availableStats.add(StatType.ATTACK);
        availableStats.add(StatType.HEALTH);
        availableStats.add(StatType.DEFENSE);
        availableStats.add(StatType.MAGIC_DEFENSE);
        availableStats.add(StatType.CRIT);
        Collections.shuffle(availableStats);

        List<StatType> rolls = new ArrayList<>();

        rolls.add(availableStats.get(0));
        rolls.add(availableStats.get(1));



        return rolls;
    }


    //0 is skill 1, 1 is skill 2
    public static List<SkillRoll> generateSkillRolls(ItemRarity rarity){
        if(rarity.equals(ItemRarity.COMMON)){
            return new ArrayList<>();
        }

        if(rarity.equals(ItemRarity.UNCOMMON)){
            return new ArrayList<>();
        }

        int statAmount = new Random().nextInt(5) + 1;
        int statAmount2 = new Random().nextInt(5) + 1;
        int skillNumber = new Random().nextInt(8) + 1;
        int skillNumber2 = new Random().nextInt(8) + 1;


        List<SkillRoll> rolls = new ArrayList<>();

        rolls.add(new SkillRoll(skillNumber, statAmount));
        rolls.add(new SkillRoll(skillNumber2, statAmount2));

        return rolls;
    }

}
