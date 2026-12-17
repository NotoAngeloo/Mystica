package me.angeloo.mystica.Components.DialogGui;

import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import me.angeloo.mystica.Components.DialogGui.Page.DialogPage;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPage;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import org.bukkit.entity.Player;
import io.papermc.paper.dialog.Dialog;

import java.util.ArrayList;
import java.util.List;

public abstract class DialogGui {



    /*
     * -----------------------------------------
     * Pages
     * -----------------------------------------
     */

    public void onOpen(Player player) {

    }

    public void onClose(Player player) {

    }

    /*public void open(Player player){



        /*ButtonPattern pattern = new ButtonPattern(50, 6);

        MysticaButton weapon = new MysticaButton(
                Component.text("Weapon"),
                p -> p.sendMessage("Weapon clicked!")
        );

        MysticaButton helmet = new MysticaButton(
                Component.text("\ue205"),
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


        Dialog dialog = Dialog.create(builder -> builder
                .empty()
                .base(DialogBase.builder(Component.text(title))
                        .body(List.of(
                                DialogBody.plainMessage(
                                        Component.text("")
                                )
                        ))
                        .build())
                .type(DialogType.multiAction(
                        pattern.toPaperButtons(),
                        null,
                        pattern.getColumns()
                ))
        );

        player.showDialog(dialog);


    }*/

    public abstract ButtonPattern getButtonPattern();

    public abstract DialogPage getInitialPage();









}
