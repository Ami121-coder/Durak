package com.badlogic.gdx.graphics;

import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public final class Colors {
    private static final ObjectMap<String, Color> map = new ObjectMap<>();

    static {
        reset();
    }

    private Colors() {
    }

    public static Color get(String str) {
        return map.get(str);
    }

    public static ObjectMap<String, Color> getColors() {
        return map;
    }

    public static Color put(String str, Color color) {
        return map.put(str, color);
    }

    public static void reset() {
        ObjectMap<String, Color> objectMap = map;
        objectMap.clear();
        objectMap.put(Application.s("ռ"), Color.CLEAR);
        objectMap.put(Application.s("ս"), Color.CLEAR_WHITE);
        objectMap.put(Application.s("վ"), Color.BLACK);
        objectMap.put(Application.s("տ"), Color.WHITE);
        objectMap.put(Application.s("ր"), Color.LIGHT_GRAY);
        objectMap.put(Application.s("ց"), Color.GRAY);
        objectMap.put(Application.s("ւ"), Color.DARK_GRAY);
        objectMap.put(Application.s("փ"), Color.BLUE);
        objectMap.put(Application.s("ք"), Color.NAVY);
        objectMap.put(Application.s("օ"), Color.ROYAL);
        objectMap.put(Application.s("ֆ"), Color.SLATE);
        objectMap.put(Application.s("և"), Color.SKY);
        objectMap.put(Application.s("ֈ"), Color.CYAN);
        objectMap.put(Application.s("։"), Color.TEAL);
        objectMap.put(Application.s("֊"), Color.GREEN);
        objectMap.put(Application.s("\u058b"), Color.CHARTREUSE);
        objectMap.put(Application.s("\u058c"), Color.LIME);
        objectMap.put(Application.s("֍"), Color.FOREST);
        objectMap.put(Application.s("֎"), Color.OLIVE);
        objectMap.put(Application.s("֏"), Color.YELLOW);
        objectMap.put(Application.s("\u0590"), Color.GOLD);
        objectMap.put(Application.s("֑"), Color.GOLDENROD);
        objectMap.put(Application.s("֒"), Color.ORANGE);
        objectMap.put(Application.s("֓"), Color.BROWN);
        objectMap.put(Application.s("֔"), Color.TAN);
        objectMap.put(Application.s("֕"), Color.FIREBRICK);
        objectMap.put(Application.s("֖"), Color.RED);
        objectMap.put(Application.s("֗"), Color.SCARLET);
        objectMap.put(Application.s("֘"), Color.CORAL);
        objectMap.put(Application.s("֙"), Color.SALMON);
        objectMap.put(Application.s("֚"), Color.PINK);
        objectMap.put(Application.s("֛"), Color.MAGENTA);
        objectMap.put(Application.s("֜"), Color.PURPLE);
        objectMap.put(Application.s("֝"), Color.VIOLET);
        objectMap.put(Application.s("֞"), Color.MAROON);
    }
}
