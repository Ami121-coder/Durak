package androidx.core.graphics;

import android.graphics.Paint;

/* loaded from: classes.dex */
public abstract class c {
    private static final ThreadLocal a = new ThreadLocal();

    /* loaded from: classes.dex */
    static class a {
        static boolean a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean a(Paint paint, String str) {
        return a.a(paint, str);
    }
}
