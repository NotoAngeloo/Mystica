package me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Panels;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.CombatSystem.Classes.SubClass;
import me.angeloo.mystica.Components.DialogGui.Context.DialogRenderContext;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.ContainerCommand.CardStyle;
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.ClassSelectGui;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPanel;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderContext;
import me.angeloo.mystica.Utility.ShapeRenderer.Gradient.GradientDirection;
import me.angeloo.mystica.Utility.ShapeRenderer.Icon.ConstructedIcons;
import org.bukkit.entity.Player;

import java.awt.*;
import java.util.List;

public class ExecutionerPanel extends GuiPanel {

    private final ClassSelectGui gui;

    public ExecutionerPanel(ClassSelectGui gui){
        this.gui = gui;
    }

    @Override
    public boolean isVisible(Player player){

        if(gui.getSelectedSubclass() == null){
            return false;
        }

        return gui.getSelectedSubclass().equals(SubClass.EXECUTIONER);
    }

    @Override
    public void build(Player player, GuiRenderContext context){

        drawContent(context);

    }

    @Override
    public void build(Player player, DialogRenderContext context) {

    }

    private void drawContent(GuiRenderContext context){

        context.drawDescriptionCard(
                180,
                -32,

                ConstructedIcons.DEATH_GAZE,

                List.of(
                        SubClass.EXECUTIONER.getDisplayName(),
                        SubClass.EXECUTIONER.getRange().getDisplayName()
                                + " " +SubClass.EXECUTIONER.getRole().getDisplayName(),
                        SubClass.EXECUTIONER.getDamageType().getDisplayName()
                ),

                SubClass.EXECUTIONER.getDescription(),

                new CardStyle(
                        PlayerClass.WARRIOR.getColor(),
                        Color.BLACK,
                        GradientDirection.HORIZONTAL

                ));

    }

}
