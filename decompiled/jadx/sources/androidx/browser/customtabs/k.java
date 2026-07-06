package androidx.browser.customtabs;

import android.os.IBinder;
import b.c;

/* loaded from: classes.dex */
final class k implements j {
    private final b.c a;

    private k(b.c cVar) {
        this.a = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k a(IBinder iBinder) {
        return new k(c.a.N(iBinder));
    }
}
