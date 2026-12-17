package me.angeloo.mystica.Components.DialogGui.Page;

import me.angeloo.mystica.Components.DialogGui.ButtonPattern;
import me.angeloo.mystica.Components.DialogGui.Context.DialogRenderContext;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPanel;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderContext;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public abstract class DialogPage {

    protected final List<GuiPanel> panels = new ArrayList<>();

    /*
     * -----------------------------------------
     * Rendering
     * -----------------------------------------
     */

    public final void render(
            Player player,
            DialogRenderContext context
    ) {

        /*
         * Build page
         */

        build(player, context);

        /*
         * Build panels
         */

        for (GuiPanel panel : panels) {
            panel.build(player, context);
        }
    }

    protected abstract void build(
            Player player,
            DialogRenderContext context
    );


    /*
     * -----------------------------------------
     * Buttons
     * -----------------------------------------
     */

    public abstract ButtonPattern getButtonPattern();

}
