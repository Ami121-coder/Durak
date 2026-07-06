package androidx.core.app;

import android.content.res.Configuration;

/* loaded from: classes.dex */
public final class m {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private Configuration f4445b;

    public m(boolean z4) {
        this.a = z4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(boolean z4, Configuration configuration) {
        this(z4);
        kotlin.jvm.internal.p.i(configuration, "newConfig");
        this.f4445b = configuration;
    }

    public final boolean a() {
        return this.a;
    }
}
