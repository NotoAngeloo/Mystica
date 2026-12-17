package me.angeloo.mystica.Components.ProfileComponents;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Creatures.CreaturesAndCharactersManager;
import me.angeloo.mystica.Components.Items.Equipment.EquipmentType;
import me.angeloo.mystica.Components.OldGuis.Storage.MysticaBagCollection;
import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipment;
import me.angeloo.mystica.Components.Items.MysticaItem;
import me.angeloo.mystica.Components.ProfileComponents.NonPlayerStuff.Yield;
import me.angeloo.mystica.Components.Quests.Progress.KillObjectiveProgress;
import me.angeloo.mystica.Components.Quests.Progress.ObjectiveProgress;
import me.angeloo.mystica.Components.Quests.Progress.QuestProgress;
import me.angeloo.mystica.Components.Quests.Progress.SpeakObjectiveProgress;
import me.angeloo.mystica.Components.Quests.QuestManager;
import me.angeloo.mystica.CustomEvents.HudUpdateEvent;
import me.angeloo.mystica.CustomEvents.UpdateMysticaPartyEvent;
import me.angeloo.mystica.Components.Parties.MysticaPartyManager;
import me.angeloo.mystica.Utility.BossManager;
import me.angeloo.mystica.Utility.Enums.BarType;
import me.angeloo.mystica.Utility.PathingManager;
import me.angeloo.mystica.Mystica;
import me.angeloo.mystica.Utility.ProfileFileWriter;
import me.angeloo.mystica.Components.CombatSystem.Classes.SubClass;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.util.*;

public class ProfileManager {

    private final Mystica main;
    private final BossManager bossManager;

    private final QuestManager questManager;

    private final ClassStatCalculator classStatCalculator;


    private final MysticaPartyManager mysticaPartyManager;
    private final CreaturesAndCharactersManager creaturesAndCharactersManager;

    private final File subFolder;
    private final ProfileFileWriter profileFileWriter;
    //private final PathingManager pathingManager;

    private final Map<UUID, PlayerProfile> playerProfiles = new HashMap<>();
    private final Map<UUID, FakePlayerProfile> fakePlayerProfileMap = new HashMap<>();
    private final Map<UUID, NonPlayerProfile> nonPlayerProfiles = new HashMap<>();

    private final Map<UUID, BossBar> playerTargetBar = new HashMap<>();
    private final Map<UUID, BossBar> playerTargetTargetBar = new HashMap<>();
    private final Map<UUID, BossBar> playerTeamBar = new HashMap<>();

    private final Map<UUID, BossBar> playerStatusBar = new HashMap<>();

    private final Map<UUID, Boolean> companionCombatMap = new HashMap<>();
    private final Map<Player, List<UUID>> companionMap = new HashMap<>();
    private final Map<UUID, Player> companionsPlayer = new HashMap<>();

    private final Map<UUID, String> companionFace = new HashMap<>();
    private final Map<UUID, String> companionFace0 = new HashMap<>();
    private final Map<UUID, String> companionFace1 = new HashMap<>();
    private final Map<UUID, String> companionFace2 = new HashMap<>();
    private final Map<UUID, String> companionFace3 = new HashMap<>();

    private final Map<UUID, String> bossIcons = new HashMap<>();

    private final Map<String, Player> playerNameMap = new HashMap<>();
    private final Map<UUID, String> nonPlayerNameMap = new HashMap<>();


    public ProfileManager(Mystica main) {
        this.main = main;
        classStatCalculator = main.getStatCalculator();
        bossManager = new BossManager(main, this);
        this.questManager = main.getQuestManager();
        mysticaPartyManager = new MysticaPartyManager(this);
        creaturesAndCharactersManager = new CreaturesAndCharactersManager(main, this, mysticaPartyManager);


        File dataFolder = main.getDataFolder();
        String subfolderName = "playerdata"; // Subfolder name
        File subfolder = new File(dataFolder, subfolderName); // Path to the subfolder
        if (!subfolder.exists()) {
            subfolder.mkdirs(); // Create the subfolder if it doesn't exist
        }
        this.subFolder = subfolder;
        profileFileWriter = main.getProfileFileWriter();
        //pathingManager = main.getPathingManager();
    }

    public void saveProfilesToConfig(){
        for(UUID uuid : playerProfiles.keySet()) {
            String id = uuid.toString();
            Profile profile = playerProfiles.get(uuid);
            Stats stats = profile.getStats();

            PlayerClass playerClass = profile.getPlayerClass();
            SubClass playerSubclass = profile.getPlayerSubclass();

            PlayerEquipment playerEquipment = profile.getPlayerEquipment();

            EquipSkills equipSkills = profile.getEquipSkills();

            PlayerBossLevel playerBossLevel = profile.getPlayerBossLevel();

            String playerName = Bukkit.getOfflinePlayer(uuid).getName();

            //MysticaBagCollection collection = profile.getMysticaBagCollection();

            YamlConfiguration config = profileFileWriter.createOrLoadProfileFile(uuid);

            config.set(id + ".name", playerName);

            config.set(id + ".stats.level", stats.getLevel());

            config.set(id + ".class", playerClass.toString());

            if(playerSubclass != null){
                config.set(id + ".subclass", playerSubclass.toString());
            }
            else{
                config.set(id + ".subclass", null);
            }


            ConfigurationSection equipmentSection = config.createSection(id + ".equipment");

            for(EquipmentType type : EquipmentType.values()){

                MysticaEquipment equipment = playerEquipment.getSlot(type);

                if(equipment == null){
                    equipmentSection.set(type.name(), null);
                    continue;
                }

                equipmentSection.createSection(type.name(), equipment.serialize());

            }


            for (int i = 0; i < equipSkills.size(); i++) {
                config.set(id + ".skill_slots." + i, equipSkills.getSkill(i));
            }

            /*config.set(id + ".skill_slots.0", equipSkills.getAnySlot()[0]);
            config.set(id + ".skill_slots.1", equipSkills.getAnySlot()[1]);
            config.set(id + ".skill_slots.2", equipSkills.getAnySlot()[2]);
            config.set(id + ".skill_slots.3", equipSkills.getAnySlot()[3]);
            config.set(id + ".skill_slots.4", equipSkills.getAnySlot()[4]);
            config.set(id + ".skill_slots.5", equipSkills.getAnySlot()[5]);
            config.set(id + ".skill_slots.6", equipSkills.getAnySlot()[6]);
            config.set(id + ".skill_slots.7", equipSkills.getAnySlot()[7]);*/

            config.set(id + ".boss_level", playerBossLevel.getBossLevel());


            /*for(int i = 0; i<collection.getMysticaBagAmount(); i++){
                MysticaBag bag = collection.getBag(i);

                config.createSection(id + ".bag." + i);

                List<Map<String, Object>> serializedItems = new ArrayList<>();
                for(MysticaItem item : bag.getBag()){
                    serializedItems.add(item.serialize());
                }

                config.set(id + ".bag." + i, serializedItems);

            }*/

            Map<String, QuestProgress> questProgressMap = profile.getQuestProgressMap();

            for(Map.Entry<String, QuestProgress> entry : questProgressMap.entrySet()){

                String questId = entry.getKey();
                QuestProgress progress = entry.getValue();

                ConfigurationSection questsSection = config.createSection(id + ".quests." + questId);

                List<ObjectiveProgress> objectives = progress.getObjectiveProgresses();
                ConfigurationSection objectiveSection = questsSection.createSection("objectives");

                for(ObjectiveProgress objectiveProgress : objectives){
                    //this gets the name of the quest??
                    String objId = objectiveProgress.getObjective().getId();
                    ConfigurationSection objSec = objectiveSection.createSection(objId);

                    if(objectiveProgress instanceof KillObjectiveProgress killProgress){
                        killProgress.serialize(objSec);
                    }

                    if(objectiveProgress instanceof SpeakObjectiveProgress speakProgress){
                        speakProgress.serialize(objSec);
                    }

                }

                questsSection.set("rewarded", progress.isRewarded());

            }

            profileFileWriter.saveProfileFile(uuid, config);
        }
    }

    public void loadProfilesFromConfig(){

        File[] profileFiles = subFolder.listFiles();

        if(profileFiles != null){
            for(File file : profileFiles){

                if(file.isFile() && file.getName().endsWith(".yml")){
                    String fileName = file.getName();
                    String uuidString = fileName.replace(".yml", "");

                    UUID id;

                    try{
                        id = UUID.fromString(uuidString);
                    } catch (IllegalArgumentException exception){
                        continue;
                    }

                    YamlConfiguration config = profileFileWriter.createOrLoadProfileFile(id);


                    PlayerClass playerClass = PlayerClass.valueOf(config.getString(id + ".class"));

                    SubClass subClass = null;
                    String subClassName = config.getString(id + ".subclass");

                    if(subClassName != null){
                        subClass = SubClass.valueOf(config.getString(id + ".subclass"));
                    }

                    //stats
                    int level = config.getInt(id + ".stats.level");

                    //Stats stats = new Stats(level,50,100,50,50, 1);
                    //stats.setLevelStats(level, playerClass, playerSubclass);
                    Stats stats = classStatCalculator.calculate(level, playerClass, subClass);

                    int hp = stats.getHealth();

                    //equipment
                    PlayerEquipment playerEquipment = new PlayerEquipment(new MysticaEquipment[5]);


                    ConfigurationSection equipmentSection = config.getConfigurationSection(id + ".equipment");

                    if(equipmentSection != null){

                        for(String gearPiece : equipmentSection.getKeys(false)){

                            ConfigurationSection gearSection = config.getConfigurationSection(id + ".equipment." + gearPiece);

                            if(gearSection != null){

                                MysticaEquipment equipment = MysticaEquipment.deserialize(gearSection);

                                switch (equipment.getSlot()){
                                    case WEAPON -> {
                                        playerEquipment.setWeapon(equipment);
                                    }
                                    case BOOTS -> {
                                        playerEquipment.setBoots(equipment);
                                    }
                                    case CHEST -> {
                                        playerEquipment.setChestPlate(equipment);
                                    }
                                    case LEGS -> {
                                        playerEquipment.setLeggings(equipment);
                                    }
                                    case HEAD -> {
                                        playerEquipment.setHelmet(equipment);
                                    }
                                }
                            }

                        }
                    }

                    /*ConfigurationSection equipmentSection = config.getConfigurationSection(id + ".equipment");

                    if(equipmentSection != null){

                        for(String gearPiece : equipmentSection.getKeys(false)){

                            ConfigurationSection gearSection = config.getConfigurationSection(id + ".equipment." + gearPiece);
                            if(gearSection != null){
                                Map<String, Object> gearMap = new HashMap<>();

                                for(String key : gearSection.getKeys(false)){
                                    gearMap.put(key, gearSection.get(key));
                                }


                                MysticaEquipment mysticaEquipment = MysticaEquipment.deserialize(gearMap);

                                switch (mysticaEquipment.getSlot()){
                                    case WEAPON -> {
                                        playerEquipment.setWeapon(mysticaEquipment);
                                    }
                                    case HEAD -> {
                                        playerEquipment.setHelmet(mysticaEquipment);
                                    }
                                    case CHEST -> {
                                        playerEquipment.setChestPlate(mysticaEquipment);
                                    }
                                    case LEGS -> {
                                        playerEquipment.setLeggings(mysticaEquipment);
                                    }
                                    case BOOTS -> {
                                        playerEquipment.setBoots(mysticaEquipment);
                                    }
                                }

                            }


                        }

                    }*/



                    StatsFromGear gearStats = new StatsFromGear(0,  0,  0, 0, 0);


                    //instead of this, get every individual skill
                    int[]slots = new int[8];
                    slots[0] = config.getInt(id + ".skill_slots.0");
                    slots[1] = config.getInt(id + ".skill_slots.1");
                    slots[2] = config.getInt(id + ".skill_slots.2");
                    slots[3] = config.getInt(id + ".skill_slots.3");
                    slots[4] = config.getInt(id + ".skill_slots.4");
                    slots[5] = config.getInt(id + ".skill_slots.5");
                    slots[6] = config.getInt(id + ".skill_slots.6");
                    slots[7] = config.getInt(id + ".skill_slots.7");

                    EquipSkills equipSkills = new EquipSkills(slots);

                    int bossLevel = config.getInt(id + ".boss_level");

                    PlayerBossLevel playerBossLevel = new PlayerBossLevel(bossLevel);

                    MysticaBagCollection mysticaBagCollection = new MysticaBagCollection(new ArrayList<>());
                    //mysticaBagCollection.addBag();

                    //depending on the bags, add items???
                    /*ConfigurationSection allBagsSection = config.getConfigurationSection(id + ".bag");
                    if(allBagsSection != null){

                        for(String bagNumber : allBagsSection.getKeys(false)){

                            if(Integer.parseInt(bagNumber) > mysticaBagCollection.getMysticaBagAmount()-1){
                                mysticaBagCollection.addBag();
                            }

                            MysticaBag bag = mysticaBagCollection.getBag(Integer.parseInt(bagNumber));

                            List<Map<?,?>> serializedItems = config.getMapList(id + ".bag." + bagNumber);


                            for(Map<?,?> map : serializedItems){
                                Map<String, Object> data = new HashMap<>();
                                for(Map.Entry<?,?> entry :  map.entrySet()){
                                    data.put(entry.getKey().toString(), entry.getValue());
                                }

                                MysticaItem item = MysticaItem.deserialize(data);

                                bag.addItem(item);
                            }

                        }


                    }*/

                    Map<String, QuestProgress> questProgressMap = new HashMap<>();

                    ConfigurationSection questsSection = config.getConfigurationSection(id + ".quests");
                    if(questsSection != null){
                        for (String questId : questsSection.getKeys(false)){
                            ConfigurationSection questSection = questsSection.getConfigurationSection(questId);

                            if(questSection == null){
                                continue;
                            }

                            QuestProgress progress = QuestProgress.deserialize(questManager, questId, questSection);

                            questProgressMap.put(questId, progress);

                        }
                    }

                    PlayerProfile profile = new PlayerProfile(false, false, hp,
                            stats,
                            gearStats,
                            playerClass,
                            subClass,
                            mysticaBagCollection,
                            playerEquipment,
                            new Skill_Level(0,0,0,0,0,0,0,0),
                            equipSkills,
                            playerBossLevel) {

                        @Override
                        public Boolean getIsPassive() {
                            return false;
                        }

                        @Override
                        public Boolean canBeHardCCed() {
                            return true;
                        }

                        @Override
                        public Boolean getImmortality() {
                            return false;
                        }

                        @Override
                        public Boolean getIfObject() {
                            return false;
                        }

                        @Override
                        public Yield getYield() {
                            return null;
                        }

                        @Override
                        public Boolean fakePlayer() {
                            return false;
                        }

                        @Override
                        public void getVoidsOnDeath(Set<Player> players) {

                        }


                    };

                    profile.lazyInnitQuestProgress(questProgressMap);

                    playerProfiles.put(id, profile);

                }

            }
        }
    }

    public Profile getNonPlayerProfileFromUUID(UUID uuid){
        return nonPlayerProfiles.get(uuid);
    }

    public Profile getAnyProfile(LivingEntity entity){

        if(entity instanceof Player){
            return getPlayerProfile(entity.getUniqueId());
        }

        //check if its fake player as well
        if(nonPlayerProfiles.get(entity.getUniqueId()) == null && fakePlayerProfileMap.get(entity.getUniqueId()) == null){

            if(nonPlayerNameMap.containsKey(entity.getUniqueId())){
                String name = nonPlayerNameMap.get(entity.getUniqueId());

                creaturesAndCharactersManager.makeNonPlayerProfile(name, entity.getUniqueId());
            }
            else{
                createNewDefaultNonPlayerProfile(entity.getUniqueId());
                //Bukkit.getLogger().info("creating new default profile for " + entity.getName());
            }

            Bukkit.getPluginManager().callEvent(new HudUpdateEvent(entity, BarType.SelfInfo));
        }


        if(fakePlayerProfileMap.containsKey(entity.getUniqueId())){
            //Bukkit.getLogger().info("entity is fake player");
            return fakePlayerProfileMap.get(entity.getUniqueId());
        }

        return nonPlayerProfiles.get(entity.getUniqueId());
    }


    private Profile getPlayerProfile(UUID uuid){
        //returns null if doesnt exist

        if(playerProfiles.get(uuid) == null){
            createNewPlayerProfile(uuid);
        }

        return playerProfiles.getOrDefault(uuid, fallbackProfile());
    }

    private PlayerProfile fallbackProfile(){

        Stats stats = new Stats(1,1,1,1,1, 1);
        StatsFromGear gearStats = new StatsFromGear( 0, 0,0,0,0);

        int currentHealth = 1;


        MysticaBagCollection mysticaBagCollection = new MysticaBagCollection(new ArrayList<>());
        mysticaBagCollection.addBag();


        PlayerEquipment playerEquipment = new PlayerEquipment(new MysticaEquipment[5]);

        int[] defaultSkillSlots = new int[8];
        defaultSkillSlots[0] = 1;
        defaultSkillSlots[1] = 2;
        defaultSkillSlots[2] = 3;
        defaultSkillSlots[3] = 4;
        defaultSkillSlots[4] = 5;
        defaultSkillSlots[5] = 6;
        defaultSkillSlots[6] = 7;
        defaultSkillSlots[7] = 8;

        EquipSkills equipSkills = new EquipSkills(defaultSkillSlots);

        PlayerBossLevel playerBossLevel = new PlayerBossLevel(1);

        return new PlayerProfile(false, false, currentHealth,
                stats,
                gearStats,
                PlayerClass.NONE,
                null,
                mysticaBagCollection,
                playerEquipment,
                new Skill_Level(0,0,0,0,0,0,0,0),
                equipSkills,
                playerBossLevel) {


            @Override
            public Boolean getIsPassive() {
                return false;
            }

            @Override
            public Boolean canBeHardCCed() {
                return true;
            }

            @Override
            public Boolean getImmortality() {
                return false;
            }

            @Override
            public Boolean getIfObject() {
                return false;
            }

            @Override
            public Yield getYield() {
                return null;
            }

            @Override
            public Boolean fakePlayer() {
                return false;
            }

            @Override
            public void getVoidsOnDeath(Set<Player> players) {

            }


        };
    }

    private void createNewPlayerProfile(UUID uuid){

        Player newPlayer = Bukkit.getPlayer(uuid);

        if(newPlayer == null){
            return;
        }

        Stats stats = new Stats(1,50,100,50,50, 1);
        StatsFromGear gearStats = new StatsFromGear( 0, 0,0,0,0);

        int currentHealth = 20;

        MysticaBagCollection mysticaBagCollection = new MysticaBagCollection(new ArrayList<>());
        mysticaBagCollection.addBag();
        PlayerEquipment playerEquipment = new PlayerEquipment(new MysticaEquipment[5]);

        Skill_Level skillLevel = new Skill_Level(
                0,0,0,0,0,0,0,0);

        int[] defaultSkillSlots = new int[8];
        defaultSkillSlots[0] = 1;
        defaultSkillSlots[1] = 2;
        defaultSkillSlots[2] = 3;
        defaultSkillSlots[3] = 4;
        defaultSkillSlots[4] = 5;
        defaultSkillSlots[5] = 6;
        defaultSkillSlots[6] = 7;
        defaultSkillSlots[7] = 8;

        EquipSkills equipSkills = new EquipSkills(defaultSkillSlots);

        PlayerBossLevel playerBossLevel = new PlayerBossLevel(1);


        PlayerProfile profile = new PlayerProfile(false, false, currentHealth,
                stats,
                gearStats,
                PlayerClass.NONE,
                null,
                mysticaBagCollection,
                playerEquipment,
                skillLevel,
                equipSkills,
                playerBossLevel) {


            @Override
            public Boolean getIsPassive() {
                return false;
            }

            @Override
            public Boolean canBeHardCCed() {
                return true;
            }

            @Override
            public Boolean getImmortality() {
                return false;
            }

            @Override
            public Boolean getIfObject() {
                return false;
            }

            @Override
            public Yield getYield() {
                return null;
            }

            @Override
            public Boolean fakePlayer() {
                return false;
            }

            @Override
            public void getVoidsOnDeath(Set<Player> players) {

            }


        };
        playerProfiles.put(uuid, profile);

        newPlayer.setLevel(0);
        newPlayer.setExp(0);


        AttributeInstance maxHealthAttribute = newPlayer.getAttribute(Attribute.MAX_HEALTH);
        assert maxHealthAttribute != null;
        maxHealthAttribute.setBaseValue(20);


        World world = Bukkit.getWorld("world");
        Location spawnLoc = new Location(world,-11,127,-299,0,0);
        newPlayer.teleport(spawnLoc);
        newPlayer.getWorld().setSpawnLocation(spawnLoc);

        newPlayer.getInventory().clear();
        newPlayer.sendMessage("You are playing a pre-release\nYour items and progress are subjected to being removed");


        //pathingManager.calculatePath(newPlayer, new Location(newPlayer.getWorld(), 64, 99, -350));
    }

    public void removePlayerProfile(Player player){

        if(player.isOnline()){
            player.kickPlayer("profile being removed");
        }

        new BukkitRunnable(){
            @Override
            public void run(){
                playerProfiles.remove(player.getUniqueId());
                playerNameMap.remove(player.getName());
            }
        }.runTaskLaterAsynchronously(main, 5);

    }

    public void createNewDefaultNonPlayerProfile(UUID uuid){
        Stats stats = new Stats(1,1,1,1,1,0);
        double currentHealth = 1;
        Yield yield = new Yield(0, null);
        NonPlayerProfile nonPlayerProfile = new NonPlayerProfile(false, currentHealth, stats, true, false, false, false, yield) {

            @Override
            public Boolean getIfDead() {

                //this throws error if profile called async. called when target a player/fake who targets a non-player
                Entity entity = Bukkit.getEntity(uuid);

                if(entity != null){
                    return entity.isDead();
                }

                return null;
            }

            @Override
            public Boolean getIfInCombat() {
                return null;
            }

            @Override
            public void setIfDead(Boolean ifDead) {

            }

            @Override
            public void setIfInCombat(Boolean ifInCombat) {

            }


            @Override
            public void setLevelStats(int level, String subclass) {

            }

            @Override
            public StatsFromGear getGearStats() {
                return null;
            }


            @Override
            public int getTotalHealth() {
                return getStats().getHealth();
            }

            @Override
            public int getTotalAttack() {
                return getStats().getAttack();
            }

            @Override
            public int getTotalDefense() {
                return getStats().getDefense();
            }

            @Override
            public int getTotalMagicDefense() {
                return getStats().getMagic_Defense();
            }

            @Override
            public int getTotalCrit() {
                return getStats().getCrit();
            }


            @Override
            public void setGearStats(StatsFromGear statsFromGear) {

            }

            @Override
            public PlayerClass getPlayerClass() {
                return PlayerClass.NONE;
            }

            @Override
            public void setPlayerClass(PlayerClass playerClass) {

            }

            @Override
            public SubClass getPlayerSubclass() {
                return null;
            }

            @Override
            public void setPlayerSubclass(SubClass playerSubclass) {

            }

            @Override
            public MysticaBagCollection getMysticaBagCollection() {
                return null;
            }

            @Override
            public PlayerEquipment getPlayerEquipment() {
                return null;
            }

            @Override
            public PlayerBossLevel getPlayerBossLevel() {
                return null;
            }

            @Override
            public Skill_Level getSkillLevels() {
                return null;
            }

            @Override
            public EquipSkills getEquipSkills() {
                return null;
            }

            @Override
            public Boolean fakePlayer() {
                return false;
            }

            @Override
            public void getVoidsOnDeath(Set<Player> players) {

            }

            @Override
            public Map<String, QuestProgress> getQuestProgressMap() {
                return null;
            }

            @Override
            public void addQuestProgress(QuestProgress progress) {

            }

            @Override
            public void removeQuestProgress(String questId) {

            }


        };
        addToNonPlayerProfiles(uuid, nonPlayerProfile);
    }

    public void addToNonPlayerProfiles(UUID uuid, NonPlayerProfile profile){
        nonPlayerProfiles.put(uuid, profile);
    }
    public void addToFakePlayerProfileMap(UUID uuid, FakePlayerProfile profile){fakePlayerProfileMap.put(uuid, profile);}

    public Map<String, Player> getPlayerNameMap(){
        return playerNameMap;
    }
    public void addToPlayerNameMap(Player player){
        playerNameMap.put(player.getName(), player);
    }

    public void addToNonPlayerNameMap(String name, UUID id){
        nonPlayerNameMap.put(id, name);
    }





    public void addCompanion(Player player, UUID companion){
        //Bukkit.getLogger().info("adding");
        List<UUID> currentCompanions = getCompanions(player);
        currentCompanions.add(companion);
        companionMap.put(player, currentCompanions);
        companionsPlayer.put(companion, player);
        Entity cEntity = Bukkit.getEntity(companion);
        assert cEntity != null;

        /*if(cEntity instanceof LivingEntity livingEntity){

            Bukkit.getLogger().info(String.valueOf(MythicBukkit.inst().getAPIHelper().getMythicMobInstance(cEntity).getType()));


            Bukkit.getLogger().info("Attack: " + getAnyProfile(livingEntity).getStats().getAttack());
            Bukkit.getLogger().info("Health: " + getAnyProfile(livingEntity).getStats().getHealth());
            Bukkit.getLogger().info("Defense: " + getAnyProfile(livingEntity).getStats().getDefense());
            Bukkit.getLogger().info("Magic: " + getAnyProfile(livingEntity).getStats().getMagic_Defense());
            Bukkit.getLogger().info("Crit: " + getAnyProfile(livingEntity).getStats().getCrit());
        }*/


        Bukkit.getServer().getPluginManager().callEvent(new UpdateMysticaPartyEvent(player));

    }

    public List<UUID> getCompanions(Player player){
        return companionMap.getOrDefault(player, new ArrayList<>());
    }

    public Player getCompanionsPlayer(LivingEntity companion){
        return companionsPlayer.getOrDefault(companion.getUniqueId(), null);
    }


    public void removeCompanion(Player player, UUID companion){
        List<UUID> currentCompanions = getCompanions(player);
        currentCompanions.remove(companion);
        companionMap.put(player, currentCompanions);
        companionsPlayer.remove(companion);
        //Bukkit.getLogger().info("Companion " + companion + " removed from " + player.getName());

        if(currentCompanions.isEmpty()){
            companionMap.remove(player);
        }

        Bukkit.getServer().getPluginManager().callEvent(new UpdateMysticaPartyEvent(player));
    }

    public void removeAllCompanions(Player player){


        List<UUID> currentCompanions = getCompanions(player);

        for(UUID companionId : currentCompanions){

            LivingEntity companion = (LivingEntity) Bukkit.getEntity(companionId);

            if(companion != null){
                companion.remove();
                companionsPlayer.remove(companionId);
                //Bukkit.getLogger().info("Companion " + companion + " removed from " + player.getName());
            }

        }

        companionMap.remove(player);

        Bukkit.getServer().getPluginManager().callEvent(new UpdateMysticaPartyEvent(player));

    }

    /*public void transferCompanionsToLeader(Player player, Player newPlayer){
        List<UUID> companions = new ArrayList<>(getCompanions(player));

        if(!companions.isEmpty()){
            for(UUID companion : companions){
                addCompanion(newPlayer, companion);
                companionsPlayer.put(companion, newPlayer);
            }

            companionMap.remove(player);

        }

        Bukkit.getScheduler().runTask(main, () -> Bukkit.getServer().getPluginManager().callEvent(new UpdateMysticaPartyEvent(player)));
    }*/



    public void setPlayerTargetBar(Player player, BossBar targetBar){
        playerTargetBar.put(player.getUniqueId(), targetBar);
    }
    public BossBar getPlayerTargetBar(Player player){
        if(!playerTargetBar.containsKey(player.getUniqueId())){
            BossBar targetBar = Bukkit.createBossBar("",BarColor.WHITE,BarStyle.SOLID);
            setPlayerTargetBar(player, targetBar);
        }
        return playerTargetBar.get(player.getUniqueId());
    }

    public void setPlayerTargetTargetBar(Player player, BossBar targetTargetBar){
        playerTargetTargetBar.put(player.getUniqueId(), targetTargetBar);
    }
    public BossBar getPlayerTargetTargetBar(Player player){
        if(!playerTargetTargetBar.containsKey(player.getUniqueId())){
            BossBar targetTargetBar = Bukkit.createBossBar("",BarColor.WHITE,BarStyle.SOLID);
            setPlayerTargetTargetBar(player, targetTargetBar);
        }
        return playerTargetTargetBar.get(player.getUniqueId());
    }

    public void setPlayerTeamBar(Player player, BossBar teamBar){
        playerTeamBar.put(player.getUniqueId(), teamBar);
    }
    public BossBar getPlayerTeamBar(Player player){
        if(!playerTeamBar.containsKey(player.getUniqueId())){
            BossBar teamBar = Bukkit.createBossBar("",BarColor.WHITE,BarStyle.SOLID);
            setPlayerTeamBar(player, teamBar);
        }
        return playerTeamBar.get(player.getUniqueId());
    }


    //something else later
    public void setPlayerStatusBar(Player player, BossBar statusBar){
        playerStatusBar.put(player.getUniqueId(), statusBar);
    }

    public BossBar getPlayerStatusBar(Player player){
        if(!playerStatusBar.containsKey(player.getUniqueId())){
            BossBar statusBar = Bukkit.createBossBar("",BarColor.WHITE,BarStyle.SOLID);
            setPlayerStatusBar(player, statusBar);
        }
        return playerStatusBar.get(player.getUniqueId());
    }


    public boolean getIfCompanionInCombat(UUID companion){return companionCombatMap.getOrDefault(companion, false);}
    public void setCompanionCombat(UUID companion){companionCombatMap.put(companion, true);}
    public void removeCompanionCombat(UUID companion){companionCombatMap.remove(companion);}

    public void setCompanionFaces(UUID uuid, String companion){

        switch (companion.toLowerCase()) {
            case "darwin" -> {
                companionFace.put(uuid, "\ue0b7");
                companionFace0.put(uuid, "\ue0b8");
                companionFace1.put(uuid, "\ue0b9");
                companionFace2.put(uuid, "\ue0ba");
                companionFace3.put(uuid, "\ue0bb");
                return;
            }
            case "luna" ->{
                companionFace.put(uuid, "\ue0bc");
                companionFace0.put(uuid, "\ue0bd");
                companionFace1.put(uuid, "\ue0be");
                companionFace2.put(uuid, "\ue0bf");
                companionFace3.put(uuid, "\ue0c0");
                return;
            }
            case "salmon" -> {
                companionFace.put(uuid, "\ue0c1");
                companionFace0.put(uuid, "\ue0c2");
                companionFace1.put(uuid, "\ue0c3");
                companionFace2.put(uuid, "\ue0c4");
                companionFace3.put(uuid, "\ue0c5");
                return;
            }
            case "slippy" -> {
                companionFace.put(uuid, "\ue0c6");
                companionFace0.put(uuid, "\ue0c7");
                companionFace1.put(uuid, "\ue0c8");
                companionFace2.put(uuid, "\ue0c9");
                companionFace3.put(uuid, "\ue0ca");
                return;
            }
            case "wings" -> {
                companionFace.put(uuid, "\ue0cb");
                companionFace0.put(uuid, "\ue0cc");
                companionFace1.put(uuid, "\ue0cd");
                companionFace2.put(uuid, "\ue0ce");
                companionFace3.put(uuid, "\ue0cf");
                return;
            }
        }

    }

    public String getCompanionFace(UUID uuid){
        return companionFace.getOrDefault(uuid, "\uE0B2");
    }

    public String getCompanionTeamFace(UUID uuid, int slot){

        switch (slot) {
            case 0 -> {
                if (!companionFace0.containsKey(uuid)) {
                    companionFace0.put(uuid, "\ue0b3");
                }

                return companionFace0.get(uuid);
            }
            case 1 -> {
                if (!companionFace1.containsKey(uuid)) {
                    companionFace1.put(uuid, "\ue0b4");
                }

                return companionFace1.get(uuid);
            }
            case 2 -> {
                if (!companionFace2.containsKey(uuid)) {
                    companionFace2.put(uuid, "\ue0b5");
                }

                return companionFace2.get(uuid);
            }
            case 3 -> {
                if (!companionFace3.containsKey(uuid)) {
                    companionFace3.put(uuid, "\ue0b6");
                }

                return companionFace3.get(uuid);
            }
        }

        return companionFace.getOrDefault(uuid, "\uE0B2");
    }

    public void clearCompanionFaces(UUID uuid){
        companionFace.remove(uuid);
        companionFace0.remove(uuid);
        companionFace1.remove(uuid);
        companionFace2.remove(uuid);
        companionFace3.remove(uuid);
    }


    public MysticaPartyManager getMysticaPartyManager(){return mysticaPartyManager;}

    public BossManager getBossManager(){
        return bossManager;
    }

    public CreaturesAndCharactersManager getCreaturesAndCharactersManager(){return creaturesAndCharactersManager;}
}
