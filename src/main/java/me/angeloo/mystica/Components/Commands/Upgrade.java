package me.angeloo.mystica.Components.Commands;

import me.angeloo.mystica.Components.DialogGui.ButtonPattern;
import me.angeloo.mystica.Components.DialogGui.DialogGui;
import me.angeloo.mystica.Components.DialogGui.MysticaButton;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class Upgrade implements CommandExecutor {

    //private final UpgradeInventory upgradeInventory;


    public Upgrade(){
        //upgradeInventory = main.getEquipmentUpgradeManager().getUpgradeInventory();

    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if(args.length == 0){

            if(!(sender instanceof Player player)){
                sender.sendMessage("only players");
                return true;
            }

            /*ButtonPattern pattern = new ButtonPattern(50, 6);
            MysticaButton weapon = new MysticaButton(
                    Component.text("Weapon"),
                    p -> p.sendMessage("Weapon clicked!")
            );

            MysticaButton helmet = new MysticaButton(
                    Component.text("Helmet"),
                    p -> p.sendMessage("Helmet clicked!")
            );

            MysticaButton armor = new MysticaButton(
                    Component.text("Armor"),
                    p -> p.sendMessage("Armor clicked!")
            );

// Row 0
            pattern.setButton(0, 0, weapon);

// Row 1
            pattern.setButton(1, 1, helmet);
            pattern.setButton(1, 2, armor);

            pattern.setButton(5, 3, weapon);



            DialogGui gui = new DialogGui("test", pattern);

           gui.open(player);*/

            //upgradeInventory.openUpgradeInventory(player);



            return true;
        }

        if(args.length == 1){

            Player player = Bukkit.getPlayer(args[0]);

            if(player == null){
                sender.sendMessage("player doesn't exist");
                return true;
            }

            if(!player.isOnline()){
                sender.sendMessage("player not online");
                return true;
            }

            //upgradeInventory.openUpgradeInventory(player);
            return true;
        }


        return true;
    }


}
