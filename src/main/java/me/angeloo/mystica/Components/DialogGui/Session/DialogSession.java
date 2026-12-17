package me.angeloo.mystica.Components.DialogGui.Session;

import me.angeloo.mystica.Components.DialogGui.DialogGui;
import me.angeloo.mystica.Components.DialogGui.Page.DialogPage;
import me.angeloo.mystica.Components.MysticaGui.Gui;
import me.angeloo.mystica.Components.MysticaGui.Render.GuiRenderResult;

public class DialogSession {

    private final DialogGui gui;

    private DialogPage currentPage;

    private GuiRenderResult lastRender;

    private boolean dirty = true;

    public DialogSession(
            DialogGui gui,
            DialogPage currentPage
    ) {
        this.gui = gui;
        this.currentPage = currentPage;
    }

    public DialogGui getGui() {
        return gui;
    }

    public DialogPage getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(
            DialogPage currentPage
    ) {
        this.currentPage = currentPage;
        markDirty();
    }

    public GuiRenderResult getLastRender() {
        return lastRender;
    }

    public void setLastRender(
            GuiRenderResult lastRender
    ) {
        this.lastRender = lastRender;
    }

    public boolean isDirty() {
        return dirty;
    }

    public void markDirty() {
        dirty = true;
    }

    public void clearDirty() {
        dirty = false;
    }

}
