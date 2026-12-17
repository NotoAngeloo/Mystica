package me.angeloo.mystica.Components.DialogGui;

import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickCallback;
import org.bukkit.entity.Player;

import java.util.*;

public class ButtonPattern {

    private final int buttonWidth;
    private final int columns;

    private final Map<Integer, Map<Integer, MysticaButton>> buttons = new HashMap<>();

    public ButtonPattern(int buttonWidth, int columns) {
        if (buttonWidth <= 0 || columns <= 0) {
            throw new IllegalArgumentException(
                    "Button width and columns must be positive"
            );
        }

        this.buttonWidth = buttonWidth;
        this.columns = columns;
    }

    // Button placement

    public void setButton(int row, int column, MysticaButton button) {

        if (row < 0 || column < 0) {
            throw new IllegalArgumentException(
                    "Row and column must be non-negative"
            );
        }

        if (column >= columns) {
            throw new IllegalArgumentException(
                    "Column cannot exceed the pattern's column count"
            );
        }

        if (button == null) {
            throw new IllegalArgumentException(
                    "Button cannot be null"
            );
        }

        buttons.computeIfAbsent(row, r -> new HashMap<>())
                .put(column, button);
    }

    // Paper conversion

    public List<ActionButton> toPaperButtons() {

        List<ActionButton> result = new ArrayList<>();

        if (buttons.isEmpty()) {
            return result;
        }

        int maxRow = buttons.keySet().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(-1);

        for (int row = 0; row <= maxRow; row++) {

            Map<Integer, MysticaButton> rowButtons =
                    buttons.getOrDefault(row, Map.of());

            for (int column = 0; column < columns; column++) {

                MysticaButton button = rowButtons.get(column);

                if (button != null) {
                    result.add(createPaperButton(button));
                } else {
                    result.add(createPlaceholder());
                }
            }
        }

        return result;
    }

    private ActionButton createPlaceholder() {
        return ActionButton.builder(Component.text(""))
                .width(buttonWidth)
                .build();
    }

    private ActionButton createPaperButton(MysticaButton button) {

        ActionButton.Builder builder = ActionButton.builder(button.getTitle())
                .width(buttonWidth);

        if (button.getAction() != null) {
            builder.action(DialogAction.customClick(
                    (view, audience) -> {
                        if (audience instanceof Player player) {
                            button.execute(player);
                        }
                    },
                    ClickCallback.Options.builder()
                            .uses(1)
                            .build()
            ));
        }

        return builder.build();
    }

    // Getters

    public int getButtonWidth() {
        return buttonWidth;
    }

    public int getColumns() {
        return columns;
    }

    public int getRowCount() {
        if (buttons.isEmpty()) {
            return 0;
        }

        return buttons.keySet().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(-1) + 1;
    }

}
