package me.angeloo.mystica.Components.DialogGui.Guis.ClassSelect;

import me.angeloo.mystica.Components.CombatSystem.Classes.SubClass;
import me.angeloo.mystica.Components.DialogGui.ButtonPattern;
import me.angeloo.mystica.Components.DialogGui.DialogGui;
import me.angeloo.mystica.Components.DialogGui.Guis.ClassSelect.Pages.AssassinPage;
import me.angeloo.mystica.Components.DialogGui.MysticaButton;
import me.angeloo.mystica.Components.DialogGui.Page.DialogPage;
import me.angeloo.mystica.Components.MysticaGui.Gui;
import me.angeloo.mystica.Components.MysticaGui.GuiManager;
import me.angeloo.mystica.Components.MysticaGui.Guis.GuiPage;
import me.angeloo.mystica.Utility.ClassSetter;
import net.kyori.adventure.text.Component;

public class ClassSelectGui extends DialogGui {


    private final ClassSetter classSetter;

    private final AssassinPage assassinPage;

    private DialogPage activePage;

    public ClassSelectGui(ClassSetter classSetter, GuiManager guiManager){


        this.classSetter = classSetter;

        this.assassinPage = new AssassinPage(this, guiManager);
        activePage = assassinPage;



    }

    @Override
    public ButtonPattern getButtonPattern() {

        return activePage.getButtonPattern();
    }

    @Override
    public DialogPage getInitialPage() {
        return assassinPage;
    }

    public void setActivePage(DialogPage page){
        activePage = page;
    }
}
