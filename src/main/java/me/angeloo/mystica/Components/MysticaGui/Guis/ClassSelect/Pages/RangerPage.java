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
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Panels.ScoutPanel;
import me.angeloo.mystica.Components.MysticaGui.Guis.ClassSelect.Panels.TamerPanel;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPage;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderContext;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.List;
import java.util.Set;

public class RangerPage extends GuiPage {

    private final ClassSelectGui gui;

    private final GuiManager guiManager;

    private final ScoutPanel scoutPanel;
    private final TamerPanel tamerPanel;

    public RangerPage(
            ClassSelectGui gui,
            GuiManager guiManager
    ) {

        this.gui = gui;
        this.guiManager = guiManager;

        this.scoutPanel = new ScoutPanel(gui);
        this.tamerPanel = new TamerPanel(gui);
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

        context.drawIcon(0, -105, UiGlyphs.RANGER_TITLE);

        List<String> description = PlayerClass.RANGER.getDescription();
        context.drawTextContainer(-105, -16, description);

        /*
         * Decorative buttons
         */

        context.drawIcon(6, -108, UiGlyphs.ELEMENTALIST_ICON);

        context.drawIcon(6, -54, UiGlyphs.MYSTIC_ICON);

        context.drawIcon(6, 0, UiGlyphs.PALADIN_ICON);

        context.drawIcon(6, 54, UiGlyphs.RANGER_BUTTON_3x3);

        context.drawIcon(6, 126, UiGlyphs.SHADOW_KNIGHT_ICON);

        context.drawIcon(6, 180, UiGlyphs.WARRIOR_ICON);

        context.drawIcon(6, 234, UiGlyphs.ASSASSIN_ICON);

        /*
         * Character art
         */

        context.drawIcon(
                0,
                54,
                UiGlyphs.RANGER_CHARACTER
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

                        return UiGlyphs.SCOUT_ICON_2;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        if(gui.getSelectedSubclass() != SubClass.SCOUT){
                            gui.setSelectedSubclass(SubClass.SCOUT);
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

                        return UiGlyphs.TAMER_ICON_2;
                    }

                    @Override
                    public void click(
                            Player p,
                            GuiPage page,
                            InventoryClickEvent event
                    ) {

                        if(gui.getSelectedSubclass() != SubClass.TAMER){
                            gui.setSelectedSubclass(SubClass.TAMER);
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


                        session.setCurrentPage(gui.getPaladinPage());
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

                        session.setCurrentPage(gui.getShadowKnightPage());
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
                        gui.getClassSetter().setClass(p, PlayerClass.RANGER);

                        p.closeInventory();
                    }
                }
        );

        if(scoutPanel.isVisible(player)){
            scoutPanel.build(player, context);
        }

        if(tamerPanel.isVisible(player)){
            tamerPanel.build(player, context);
        }
    }

    @Override
    protected void build(Player player, DialogRenderContext context) {

    }

}
