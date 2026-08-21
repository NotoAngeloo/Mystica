package me.angeloo.mystica.Utility;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.Items.Equipment.GearReader;
import me.angeloo.mystica.Components.Items.Equipment.MysticaEquipment;
import me.angeloo.mystica.Components.Items.ItemRarity;
import me.angeloo.mystica.Components.Items.MysticaItemFactory;
import me.angeloo.mystica.Components.ProfileComponents.Profile;
import me.angeloo.mystica.Components.ProfileComponents.ClassStatCalculator;
import me.angeloo.mystica.Components.ProfileComponents.Stats;
import me.angeloo.mystica.CustomEvents.HudUpdateEvent;

import me.angeloo.mystica.CustomEvents.MaxHealthChangeOutOfCombatEvent;
import me.angeloo.mystica.Components.ProfileComponents.ProfileManager;
import me.angeloo.mystica.Mystica;
import me.angeloo.mystica.Utility.Enums.BarType;
import org.bukkit.Bukkit;

import org.bukkit.entity.Player;



public class ClassSetter {

    private final ClassStatCalculator classStatCalculator;
    private final ProfileManager profileManager;
    private final MysticaItemFactory mysticaItemFactory;
    //private final DisplayWeapons displayWeapons;
    private final GearReader gearReader;

    public ClassSetter(Mystica main){
        classStatCalculator = main.getStatCalculator();
        profileManager = main.getProfileManager();
        mysticaItemFactory = main.getMysticaItemFactory();
        //displayWeapons = main.getDisplayWeapons();
        gearReader = new GearReader(main);
    }

    public void setClass(Player player, PlayerClass playerClass){


        Profile playerProfile = profileManager.getAnyProfile(player);

        if(playerProfile.getPlayerClass().equals(playerClass)){
            player.sendMessage("you are already this class");
            return;
        }


        playerProfile.setPlayerClass(playerClass);

        playerProfile.setPlayerSubclass(null);
        //Stats stats = profileManager.getAnyProfile(player).getStats();
        Stats stats = classStatCalculator.calculate(profileManager.getAnyProfile(player).getStats().getLevel(), playerClass, null);
        profileManager.getAnyProfile(player).setStats(stats);
        //profileManager.getAnyProfile(player).getStats().setLevelStats(profileManager.getAnyProfile(player).getStats().getLevel(), playerClass, null);
        player.sendMessage("You are now a(n) " + playerClass.name());


        //give equipment here temporarily

        MysticaEquipment weapon = mysticaItemFactory.createDefaultEquipment("COMMON_ASSASSIN_WEAPON");
        playerProfile.getPlayerEquipment().setWeapon(weapon);

        /*MysticaEquipment weapon = profileManager.getAnyProfile(player).getPlayerEquipment().getWeapon();
        MysticaEquipment helmet = profileManager.getAnyProfile(player).getPlayerEquipment().getHelmet();
        MysticaEquipment chest = profileManager.getAnyProfile(player).getPlayerEquipment().getChestPlate();
        MysticaEquipment legs = profileManager.getAnyProfile(player).getPlayerEquipment().getLeggings();
        MysticaEquipment boots = profileManager.getAnyProfile(player).getPlayerEquipment().getBoots();*/

        /*if(weapon != null){
            weapon.setPlayerClass(playerClass);
        }

        if(helmet != null){
            helmet.setPlayerClass(playerClass);
        }

        if(chest != null){
            chest.setPlayerClass(playerClass);
        }

        if(legs != null){
            legs.setPlayerClass(playerClass);
        }

        if(boots != null){
            boots.setPlayerClass(playerClass);
        }*/



        //displayWeapons.displayArmor(player);
        gearReader.setGearStats(player);
        Bukkit.getServer().getPluginManager().callEvent(new MaxHealthChangeOutOfCombatEvent(player));
        Bukkit.getServer().getPluginManager().callEvent(new HudUpdateEvent(player, BarType.Resource));

    }


}
