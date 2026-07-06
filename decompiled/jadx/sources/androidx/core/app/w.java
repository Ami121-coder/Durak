package androidx.core.app;

import android.content.res.Configuration;

/* loaded from: classes.dex */
public final class w {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f4513b;

    public w(boolean z4) {
        this.a = z4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(boolean z4, Configuration configuration) {
        this(z4);
        kotlin.jvm.internal.p.i(configuration, "newConfig");
        this.f4513b = configuration;
    }

    public final boolean a() {
        return this.a;
    }
}
