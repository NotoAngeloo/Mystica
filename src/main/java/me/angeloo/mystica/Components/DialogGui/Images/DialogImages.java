package me.angeloo.mystica.Components.DialogGui.Images;

import java.util.HashMap;
import java.util.Map;

public class DialogImages {

    private static final Map<String, DialogImage> images = new HashMap<>();

    static {
        images.put("assassin_background", new DialogImage("\ue5d5", 398, 398));
    }

    public static DialogImage get(String identifier) {
        DialogImage image = images.get(identifier);

        if (image == null) {
            throw new IllegalArgumentException(
                    "Unknown dialog image: " + identifier
            );
        }

        return image;
    }

}
