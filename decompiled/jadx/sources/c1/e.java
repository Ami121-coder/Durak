package c1;

import android.net.Uri;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static long a(f fVar) {
        return fVar.a("exo_len", -1L);
    }

    public static Uri b(f fVar) {
        String b2 = fVar.b("exo_redir", null);
        if (b2 == null) {
            return null;
        }
        return Uri.parse(b2);
    }
}
