package me.angeloo.mystica.Components.DialogGui.Commands;

import me.angeloo.mystica.Components.DialogGui.Images.DialogImage;
import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawCommand;
import me.angeloo.mystica.Components.MysticaGui.Font.Glyph;

public class DialogBackgroundDrawCommand implements DrawCommand {

    private final int x;

    private final DialogImage image;


    public DialogBackgroundDrawCommand(int x, DialogImage image){
        this.x = x;
        this.image = image;
    }


    public int x() {
        return x;
    }

    public DialogImage image() {
        return image;
    }

}
