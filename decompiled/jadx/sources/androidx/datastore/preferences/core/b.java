package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class b {
    private final AtomicBoolean a;

    public b(boolean z4) {
        this.a = new AtomicBoolean(z4);
    }

    public final boolean a() {
        return this.a.get();
    }

    public final void b(boolean z4) {
        this.a.set(z4);
    }
}
