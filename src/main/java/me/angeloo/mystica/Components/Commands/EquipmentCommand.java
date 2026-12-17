package me.angeloo.mystica.Components.Commands;

import me.angeloo.mystica.Components.MysticaGui.GuiManager;
//import me.angeloo.mystica.Components.MysticaGui.Guis.Equipment.EquipmentGui;
import me.angeloo.mystica.Components.ProfileComponents.ProfileManager;
import me.angeloo.mystica.Mystica;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class EquipmentCommand implements CommandExecutor {

    private final ProfileManager profileManager;
    private final GuiManager guiManager;

    public EquipmentCommand(Mystica main, GuiManager guiManager){
        this.profileManager = main.getProfileManager();
        this.guiManager = guiManager;
        //equipmentInventory = main.getEquipmentInventory();

    }
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args){

        if(!(sender instanceof Player player)){
            sender.sendMessage("only players");
            return true;
        }

        boolean combatStatus = profileManager.getAnyProfile(player).getIfInCombat();

        if(combatStatus){
            player.sendMessage("You can't do this right now");
            return true;
        }

        //equipmentInventory.openEquipmentInventory(player);
        //guiManager.open(player, new EquipmentGui(guiManager));


        return true;
    }
}