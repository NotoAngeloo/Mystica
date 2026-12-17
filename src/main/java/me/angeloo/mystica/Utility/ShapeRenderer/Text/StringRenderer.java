package me.angeloo.mystica.Utility.ShapeRenderer.Text;

import me.angeloo.mystica.Utility.ShapeRenderer.Space.SpaceGlyph;
import me.angeloo.mystica.Utility.ShapeRenderer.Text.CharGlyph;
import me.angeloo.mystica.Utility.ShapeRenderer.Text.RenderGlyph;
import me.angeloo.mystica.Utility.ShapeRenderer.Text.StringGlyph;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StringRenderer {

    private final Map<String, Integer> stringGlyphWidthMap = new HashMap<>();

    public StringRenderer() {
    }


    public String render(List<StringGlyph> lines, int baseAscent) {

        if (baseAscent > 1) {
            baseAscent = 1;
        }

        StringBuilder sb = new StringBuilder();

        int currentAscent = baseAscent;

        for (StringGlyph line : lines) {

            String activeFormatting = "";

            for (RenderGlyph renderGlyph : line.getGlyphs()) {

                CharGlyph glyph = renderGlyph.glyph();

                /*
                 * Only emit formatting when changed
                 */
                if (!renderGlyph.formatting().equals(activeFormatting)) {

                    sb.append(renderGlyph.formatting());

                    activeFormatting = renderGlyph.formatting();
                }

                if (glyph.getChar() == ' ') {

                    sb.append(SpaceGlyph.width(3));
                    continue;
                }

                sb.append(glyph.get(currentAscent));
            }

            int width = line.getWidth();

            stringGlyphWidthMap.put(sb.toString(), width);


            if (lines.getLast() != line) {

                /*
                 * Return cursor to beginning of next line
                 */
                sb.append(SpaceGlyph.width(-width));

                currentAscent -= line.getNextLineIn();
            }
        }

        return sb.toString();
    }


    public int getWidthStringGlyph(String text) {
        return stringGlyphWidthMap.getOrDefault(text, 0);
    }
}
