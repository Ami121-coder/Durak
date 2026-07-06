package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* renamed from: io.appmetrica.analytics.screenshot.impl.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0829p {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12484b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12485c;

    public C0829p() {
        this(new O().a, a7.j.l0(new O().f12445c), new O().f12444b);
    }

    public C0829p(boolean z4, List list, long j2) {
        this.a = z4;
        this.f12484b = list;
        this.f12485c = j2;
    }

    public final long a() {
        return this.f12485c;
    }

    public final boolean b() {
        return this.a;
    }

    public final List c() {
        return this.f12484b;
    }

    public final String toString() {
        return Application.s("ﾶ") + this.a + Application.s("ﾷ") + this.f12484b + Application.s("ﾸ") + this.f12485c + ')';
    }
}
