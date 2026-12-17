package me.angeloo.mystica.Components.Items.Equipment;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Items.Equipment.Rolls.EquipmentRollGenerator;
import me.angeloo.mystica.Components.Items.Equipment.Rolls.SkillRoll;
import me.angeloo.mystica.Components.Items.ItemRarity;
import me.angeloo.mystica.Components.Items.MysticaItem;
import me.angeloo.mystica.Components.Items.MysticaItems;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;
import org.bukkit.configuration.ConfigurationSection;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class MysticaEquipment extends MysticaItem {


    private final PlayerClass playerClass;

    private final EquipmentType slot;

    private final int level;
    //tier for perhaps later season equipment
    private final int tier;

    private List<StatType> statRolls;
    private List<SkillRoll> skillRolls;

    //initialization
    public MysticaEquipment(
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon,
            PlayerClass playerClass,
            EquipmentType slot,
            int level,
            int tier
    ) {
        super(identifier, name, rarity, icon);

        this.playerClass = playerClass;
        this.slot = slot;
        this.level = level;
        this.tier = tier;

        //random
        this.statRolls = EquipmentRollGenerator.generateStatRolls(rarity);
        this.skillRolls = EquipmentRollGenerator.generateSkillRolls(rarity);

        //StatType first = statRolls.get(0);
        //first.calculate(StatRollType.HIGH, level)
    }

    //construction from template
    public MysticaEquipment(
            String identifier,
            String name,
            ItemRarity rarity,
            ConstructedIcon icon,
            PlayerClass playerClass,
            EquipmentType slot,
            int level,
            int tier,
            List<StatType> statRolls,
            List<SkillRoll> skillRolls
    ) {
        super(identifier, name, rarity, icon);

        this.playerClass = playerClass;
        this.slot = slot;
        this.level = level;
        this.tier = tier;
        this.statRolls = new ArrayList<>(statRolls);
        this.skillRolls = new ArrayList<>(skillRolls);
    }


    public PlayerClass getPlayerClass() {
        return playerClass;
    }

    public EquipmentType getSlot() {
        return slot;
    }

    public int getLevel() {
        return level;
    }

    public List<StatType> getStatRolls() {
        return statRolls;
    }

    public List<SkillRoll> getSkillRolls() {
        return skillRolls;
    }

    public void rerollStats(){
        this.statRolls = EquipmentRollGenerator.generateStatRolls(getRarity());
    }

    public void rerollSkillLevels(){
        this.skillRolls = EquipmentRollGenerator.generateSkillRolls(getRarity());
    }

    @Override
    public Map<String, Object> serialize(){

        Map<String, Object> map = super.serialize();

        //slot and class derived from identifier

        map.put("level", level);
        map.put("tier", tier);

        if(!getStatRolls().isEmpty()){
            map.put("high_stat", getStatRolls().get(0).name());
            map.put("low_stat",getStatRolls().get(1).name());
        }

        if(!getSkillRolls().isEmpty()){
            map.put("skill_" + getSkillRolls().get(0).skillId(), getSkillRolls().get(0).amount());
            map.put("skill_"+ getSkillRolls().get(1).skillId(), getSkillRolls().get(1).amount());
        }

        return map;
    }

    public static MysticaEquipment deserialize(ConfigurationSection section){

        String identifier = section.getString("identifier");

        if(identifier == null){
            throw new IllegalArgumentException("equipment missing identifier");
        }

        MysticaItems item = MysticaItems.valueOf(identifier.toUpperCase());

        int level = section.getInt("level");
        int tier = section.getInt("tier");

        List<StatType> statRolls = new ArrayList<>();

        String highStat = section.getString("high_stat");
        String lowStat = section.getString("low_stat");

        if(highStat != null){
            statRolls.add(StatType.valueOf(highStat));
        }

        if(lowStat != null){
            statRolls.add(StatType.valueOf(lowStat));
        }

        List<SkillRoll> skillRolls = new ArrayList<>();

        for (int skillId = 1; skillId <= 8; skillId++) {

            String key = "skill_" + skillId;

            if (!section.contains(key)) {
                continue;
            }

            skillRolls.add(
                    new SkillRoll(
                            skillId,
                            section.getInt(key)
                    )
            );
        }

        return new MysticaEquipment(
                item.getIdentifier(),
                item.getName(),
                item.getItemRarity(),
                item.getIcon(),
                item.getPlayerClass(),
                item.getEquipmentType(),
                level,
                tier,
                statRolls,
                skillRolls
        );

    }
}



