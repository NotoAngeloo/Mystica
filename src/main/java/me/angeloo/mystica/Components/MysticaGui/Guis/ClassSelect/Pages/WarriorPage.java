package me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Pages;

import me.angeloo.mystica.Components.CombatSystem.Classes.PlayerClass;
import me.angeloo.mystica.Components.CombatSystem.Classes.SubClass;
import me.angeloo.mystica.Components.DialogGui.Context.DialogRenderContext;
import me.angeloo.mystica.Components.MysticaGui.Font.Glyph;
import me.angeloo.mystica.Components.MysticaGui.Font.UiGlyphs;
import me.angeloo.mystica.Components.MysticaGui.GuiButton;
import me.angeloo.mystica.Components.MysticaGui.GuiManager;
import me.angeloo.mystica.Components.MysticaGui.GuiSession;
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.ClassSelectGui;
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Panels.ExecutionerPanel;
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Panels.GladiatorPanel;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPage;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderContext;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.List;
import java.util.Set;

public class WarriorPage extends GuiPage {

    private final ClassSelectGui gui;

    private final GuiManager guiManager;

    private final GladiatorPanel gladiatorPanel;
    private final ExecutionerPanel executionerPanel;

    public WarriorPage(
            ClassSelectGui gui,
            GuiManager guiManager
    ) {

        this.gui = gui;
        this.guiManager = guiManager;

        this.gladiatorPanel = new GladiatorPanel(gui);
        this.executionerPanel = new ExecutionerPanel(gui);
    }

    @Override
    protected void build(
            Player player,
            GuiRenderContext context
    ) {

        /*
         * Background
         */

        context.drawBackground(
                -305,
                UiGlyphs.DEFAULT_BACKGROUND
        );

        context.drawIcon(0, -105, UiGlyphs.WARRIOR_TITLE);

        List<String> description = PlayerClass.WARRIOR.getDescription();
        context.drawTextContainer(-105, -16, description);

        /*
         * Decorative buttons
         */

        context.drawIcon(6, -108, UiGlyphs.PALADIN_ICON);

        context.drawIcon(6, -54, UiGlyphs.RANGER_ICON);

        context.drawIcon(6, 0, UiGlyphs.SHADOW_KNIGHT_ICON);

        context.drawIcon(6, 54, UiGlyphs.WARRIOR_BUTTON_3x3);

        context.drawIcon(6, 126, UiGlyphs.ASSASSIN_ICON);

        context.drawIcon(6, 180, UiGlyphs.ELEMENTALIST_ICON);

        context.drawIcon(6, 234, UiGlyphs.MYSTIC_ICON);

        /*
         * Character art
         */

        context.drawIcon(
                0,
                54,
                UiGlyphs.WARRIOR_CHARACTER
        );

        button(
                context,
                new GuiButton() {

                    @Override
                    public int slot() {
                        return 7;
                    }

                    @Override
                    public Set<Integer> interactionSlots() {

                        return Set.of(
                                7, 8,
                                16, 17
                        );
                    }

                    @Override
                    public Glyph glyph() {

                        return UiGlyphs.GLADIATOR_ICON_2;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        if(gui.getSelectedSubclass() != SubClass.GLADIATOR){
                            gui.setSelectedSubclass(SubClass.GLADIATOR);
                            guiManager.refresh(p);
                            return;
                        }

                        gui.setSelectedSubclass(null);
                        guiManager.refresh(p);

                    }
                }
        );


        button(
                context,
                new GuiButton() {

                    @Override
                    public int slot() {
                        return 25;
                    }

                    @Override
                    public Set<Integer> interactionSlots() {

                        return Set.of(
                                25, 26,
                                34, 35
                        );
                    }

                    @Override
                    public Glyph glyph() {

                        return UiGlyphs.EXECUTIONER_ICON_2;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        if(gui.getSelectedSubclass() != SubClass.EXECUTIONER){
                            gui.setSelectedSubclass(SubClass.EXECUTIONER);
                            guiManager.refresh(p);
                            return;
                        }

                        gui.setSelectedSubclass(null);
                        guiManager.refresh(p);

                    }
                }
        );


        /*
         * Left Arrow
         */

        button(
                context,
                new GuiButton() {

                    @Override
                    public int slot() {
                        return 81;
                    }

                    @Override
                    public Set<Integer> interactionSlots() {

                        return Set.of(81);
                    }

                    @Override
                    public Glyph glyph() {

                        return UiGlyphs.LEFT_ARROW;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        GuiSession session = guiManager.getSession(p);


                        session.setCurrentPage(gui.getShadowKnightPage());
                        gui.setSelectedSubclass(null);
                        guiManager.refresh(p);

                    }
                }
        );

        /*
         * Right Arrow
         */

        button(
                context,
                new GuiButton() {

                    @Override
                    public int slot() {
                        return 89;
                    }

                    @Override
                    public Set<Integer> interactionSlots() {

                        return Set.of(89);
                    }

                    @Override
                    public Glyph glyph() {

                        return UiGlyphs.RIGHT_ARROW;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        GuiSession session =
                                guiManager.getSession(p);

                        session.setCurrentPage(gui.getAssassinPage());
                        gui.setSelectedSubclass(null);
                        guiManager.refresh(p);
                    }
                }
        );

        button(
                context,
                new GuiButton(){
                    @Override
                    public int slot(){return 85;}

                    @Override
                    public Set<Integer> interactionSlots(){
                        return Set.of(84,85,86);
                    }

                    @Override
                    public Glyph glyph(){
                        return UiGlyphs.BUTTON_1;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ){

                        //set class
                        gui.getClassSetter().setClass(p, PlayerClass.WARRIOR);

                        p.closeInventory();
                    }
                }
        );

        if(gladiatorPanel.isVisible(player)){
            gladiatorPanel.build(player, context);
        }

        if(executionerPanel.isVisible(player)){
            executionerPanel.build(player, context);
        }
    }

    @Override
    protected void build(Player player, DialogRenderContext context) {

    }

}
