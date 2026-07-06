package androidx.browser.trusted;

import android.os.IBinder;
import c.a;

/* loaded from: classes.dex */
public class c {
    private final c.a a;

    private c(c.a aVar) {
        this.a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(IBinder iBinder) {
        c.a N = iBinder == null ? null : a.AbstractBinderC0090a.N(iBinder);
        if (N == null) {
            return null;
        }
        return new c(N);
    }
}
