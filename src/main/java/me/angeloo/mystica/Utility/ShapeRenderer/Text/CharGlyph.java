package me.angeloo.mystica.Utility.ShapeRenderer.Text;

import me.angeloo.mystica.Utility.ShapeRenderer.PixelGlyphRegistry;
import me.angeloo.mystica.Utility.ShapeRenderer.Space.SpaceGlyph;

import java.util.HashMap;
import java.util.Map;

public class CharGlyph {

    private final PixelMatrix matrix;
    private final int width;

    // cache per ascent
    private final Map<Integer, String> rendered = new HashMap<>();


    public CharGlyph(PixelMatrix matrix) {
        this.matrix = matrix;
        this.width = matrix.getWidth();
    }

    public int getWidth() {
        return width;
    }

    public void precompute(PixelGlyphRegistry registry, int startAscent, int endAscent) {
        for (int ascent = startAscent; ascent >= endAscent; ascent--) {
            rendered.put(ascent, render(matrix, registry, ascent));
        }
    }

    public String get(int ascent) {

        /*if(rendered.get(ascent)==null){
            Bukkit.getLogger().info("string for ascent " + ascent +" is null");
        }*/

        return rendered.getOrDefault(ascent, "");
    }


    private String render(PixelMatrix matrix, PixelGlyphRegistry registry, int baseAscent) {

        StringBuilder sb = new StringBuilder();

        int maxWidth = 0;

        for (int y = 0; y < 8; y++) {

            int lastFilled = -1;


            for (int x = 7; x >= 0; x--) {
                if (matrix.isFilled(x, y)) {
                    lastFilled = x;
                    break;
                }
            }



            int currentWidth = (lastFilled == -1) ? 0 : lastFilled + 1;
            maxWidth = Math.max(maxWidth, currentWidth);

            //  IMPORTANT: still handle empty rows for alignment later
            if (lastFilled == -1) {

                // still apply reverse spacing for empty rows
                /*if (y != 7) {
                    //sb.append(REVERSE_GLYPH[0]);
                    //sb.append(SpaceGlyph.width())
                }*/

                // still handle final row logic
                if (y == 7) {
                    if(maxWidth>0){
                        sb.append(SpaceGlyph.width(maxWidth));
                    }

                }

                continue;
            }

            int x = 0;
            int spaces = 0;

            while (x <= lastFilled) {

                if (!matrix.isFilled(x, y)) {
                    spaces++;
                    x++;
                    continue;
                }

                if (spaces > 0) {
                    //sb.append(ADVANCE_GLYPH[spaces]);
                    sb.append(SpaceGlyph.width(spaces));
                    spaces = 0;
                }

                int ascent = baseAscent - y;

                sb.append(registry.get(ascent).getUnicode());
                //-1
                //sb.append("\uF801");
                sb.append(SpaceGlyph.width(-1));

                x++;
            }

            if (y != 7) {
                //sb.append(REVERSE_GLYPH[currentWidth]);
                sb.append(SpaceGlyph.width(-currentWidth));
            }


            if (y == 7) {

                int adjustment = maxWidth - currentWidth;

                if (adjustment > 0) {
                    //sb.append(ADVANCE_GLYPH[adjustment]);
                    sb.append(SpaceGlyph.width(adjustment));
                }
            }
        }

        //characters need to have space between eachother
        //sb.append("\uF821");
        sb.append(SpaceGlyph.width(1));

        return sb.toString();
    }

    public char getChar(){
        return matrix.getChar();
    }
}
