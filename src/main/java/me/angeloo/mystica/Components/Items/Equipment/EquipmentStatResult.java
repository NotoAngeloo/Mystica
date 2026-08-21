package me.angeloo.mystica.Components.Items.Equipment;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EquipmentStatResult {

    private final EnumMap<StatType, Integer> stats;
    private final Map<Integer, Integer> skillLevels;

    public EquipmentStatResult() {
        stats = new EnumMap<>(StatType.class);
        skillLevels = new HashMap<>();
    }

    public void addStat(StatType type, int amount) {
        stats.merge(type, amount, Integer::sum);
    }

    public void addSkill(int skillId, int amount) {
        skillLevels.merge(skillId, amount, Integer::sum);
    }

    public void add(EquipmentStatResult other) {

        for (Map.Entry<StatType, Integer> entry : other.stats.entrySet()) {
            addStat(entry.getKey(), entry.getValue());
        }

        for (Map.Entry<Integer, Integer> entry : other.skillLevels.entrySet()) {
            addSkill(entry.getKey(), entry.getValue());
        }
    }

    public int getStat(StatType type) {
        return stats.getOrDefault(type, 0);
    }

    public int getSkill(int skillId) {
        return skillLevels.getOrDefault(skillId, 0);
    }
}
