package me.angeloo.mystica.Components.DialogGui;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;

import java.util.function.Consumer;

public class MysticaButton {

    private final Component title;
    private final Consumer<Player> action;

    public MysticaButton(Component title, Consumer<Player> action) {
        if (title == null) {
            throw new IllegalArgumentException("Button title cannot be null");
        }

        this.title = title;
        this.action = action;
    }

    public Component getTitle() {
        return title;
    }

    public Consumer<Player> getAction() {
        return action;
    }

    public void execute(Player player) {
        if (action != null) {
            action.accept(player);
        }
    }

}
