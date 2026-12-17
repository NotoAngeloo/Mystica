package me.angeloo.mystica.Components.Items.Equipment;

public enum EquipmentType {

    HEAD{
        @Override
        public EquipmentStats getBaseStats(int level) {

            EquipmentStats stats = new EquipmentStats();

            stats.add(StatType.HEALTH, 50 * level);


            return stats;
        }
    },
    CHEST{
        @Override
        public EquipmentStats getBaseStats(int level) {

            EquipmentStats stats = new EquipmentStats();

            stats.add(StatType.HEALTH, 31 * level);
            stats.add(StatType.DEFENSE, 4 * level);
            stats.add(StatType.MAGIC_DEFENSE, 4 * level);

            return stats;
        }
    },
    LEGS{
        @Override
        public EquipmentStats getBaseStats(int level) {

            EquipmentStats stats = new EquipmentStats();
            stats.add(StatType.ATTACK, 4 * level);

            return stats;
        }
    },
    BOOTS{
        @Override
        public EquipmentStats getBaseStats(int level) {

            EquipmentStats stats = new EquipmentStats();
            stats.add(StatType.ATTACK, 2 * level);

            return stats;
        }
    },
    WEAPON {
        @Override
        public EquipmentStats getBaseStats(int level) {

            EquipmentStats stats = new EquipmentStats();

            stats.add(StatType.ATTACK, 3 * level);
            stats.add(StatType.HEALTH, 18 * level);
            stats.add(StatType.DEFENSE, 4 * level);
            stats.add(StatType.MAGIC_DEFENSE, 4 * level);

            return stats;
        }

    };

    public abstract EquipmentStats getBaseStats(
            int level
    );
}
