package me.angeloo.mystica.Components.DialogGui.Guis.ClassSelect.Pages;

import me.angeloo.mystica.Components.DialogGui.ButtonPattern;
import me.angeloo.mystica.Components.DialogGui.Context.DialogRenderContext;
import me.angeloo.mystica.Components.DialogGui.Guis.ClassSelect.ClassSelectGui;
import me.angeloo.mystica.Components.DialogGui.Guis.ClassSelect.Panels.DuelistPanel;
import me.angeloo.mystica.Components.DialogGui.Images.DialogImage;
import me.angeloo.mystica.Components.DialogGui.Images.DialogImages;
import me.angeloo.mystica.Components.DialogGui.MysticaButton;
import me.angeloo.mystica.Components.DialogGui.Page.DialogPage;
import me.angeloo.mystica.Components.MysticaGui.Font.UiGlyphs;
import me.angeloo.mystica.Components.MysticaGui.GuiManager;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPage;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderContext;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

public class AssassinPage extends DialogPage {

    private final ClassSelectGui gui;
    private final GuiManager guiManager;

    private final DuelistPanel duelistPanel;

    public AssassinPage(ClassSelectGui gui, GuiManager guiManager){

        this.gui = gui;
        this.guiManager = guiManager;

        this.duelistPanel = new DuelistPanel();
    }

    @Override
    public ButtonPattern getButtonPattern(){
        ButtonPattern pattern = new ButtonPattern(20, 18);

        MysticaButton weapon = new MysticaButton(
                Component.text(""),
                p -> p.sendMessage("")
        );




        pattern.setButton(10, 3, weapon);


        return pattern;
    }


    @Override
    protected void build(Player player, DialogRenderContext context) {

        context.drawBackground(
                -206,
                DialogImages.get("assassin_background")
        );

    }
}
