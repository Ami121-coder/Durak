package androidx.work;

import java.util.List;

/* loaded from: classes.dex */
public abstract class h {
    private static final String a = k.f("InputMerger");

    public static h a(String str) {
        try {
            return (h) Class.forName(str).newInstance();
        } catch (Exception e4) {
            k.c().b(a, "Trouble instantiating + " + str, e4);
            return null;
        }
    }

    public abstract d b(List list);
}
