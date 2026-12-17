package me.angeloo.mystica.Components.Items.Equipment;


import me.angeloo.mystica.Components.Items.Equipment.Rolls.StatRollType;

//pass in tier later when i have it

public enum StatType{
    ATTACK{
        @Override
        public int getLowStatRollAmount(int level){
            return 10 * level;
        }
        @Override
        public int getHighStatRollAmount(int level){
            return 20 * level;
        }
    },
    HEALTH {
        @Override
        public int getLowStatRollAmount(int level){
            return 5 * level;
        }
        @Override
        public int getHighStatRollAmount(int level){
            return 10 * level;
        }
    },
    DEFENSE{
        @Override
        public int getLowStatRollAmount(int level){
            return 10 * level;
        }
        @Override
        public int getHighStatRollAmount(int level){
            return 20 * level;
        }
    },
    MAGIC_DEFENSE{
        @Override
        public int getLowStatRollAmount(int level){
            return 10 * level;
        }
        @Override
        public int getHighStatRollAmount(int level){
            return 20 * level;
        }
    },
    CRIT{
        @Override
        public int getLowStatRollAmount(int level){
            return 5;
        }
        @Override
        public int getHighStatRollAmount(int level){
            return 10;
        }
    };

    public abstract int getLowStatRollAmount(int level);
    public abstract int getHighStatRollAmount(int level);


}
