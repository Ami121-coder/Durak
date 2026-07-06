package io.appmetrica.analytics.impl;

import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.ub, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0676ub implements Ia {
    public final Ia a;

    public C0676ub(Ia ia) {
        this.a = ia;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(int i4, String str) {
        this.a.a(i4, str);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, float f4) {
        this.a.a(str, f4);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, long j2) {
        this.a.a(str, j2);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, String str2) {
        this.a.a(str, str2);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia a(String str, boolean z4) {
        this.a.a(str, z4);
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Set a() {
        return this.a.a();
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final boolean a(String str) {
        return this.a.a(str);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final void b() {
        this.a.b();
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final boolean getBoolean(String str, boolean z4) {
        return this.a.getBoolean(str, z4);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final int getInt(String str, int i4) {
        return this.a.getInt(str, i4);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final long getLong(String str, long j2) {
        return this.a.getLong(str, j2);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final String getString(String str, String str2) {
        return this.a.getString(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Ia
    public final Ia remove(String str) {
        this.a.remove(str);
        return this;
    }
}
