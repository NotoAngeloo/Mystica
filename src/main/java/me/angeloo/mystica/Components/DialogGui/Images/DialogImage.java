package me.angeloo.mystica.Components.DialogGui.Images;

public class DialogImage {

    private final String image;
    private final int width;
    private final int height;

    public DialogImage(String image, int width, int height){
        this.image = image;
        this.width = width;
        this.height = height;
    }

    public String getImage() {
        return image;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
