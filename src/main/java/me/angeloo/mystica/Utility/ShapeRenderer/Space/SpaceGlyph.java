package me.angeloo.mystica.Utility.ShapeRenderer.Space;

public final class SpaceGlyph {

    public static String width(int pixels){

        //combine if too big or small in the future

        if(pixels < -8192 || pixels > 8192){
            throw new IllegalArgumentException("width out of range");
        }

        return new String(Character.toChars(0xD0000 + pixels));
    }

}
