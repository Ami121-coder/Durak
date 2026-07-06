package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* loaded from: classes4.dex */
public final class i0 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12471b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12472c;

    public i0(C0829p c0829p) {
        this(c0829p.b(), c0829p.c(), c0829p.a());
    }

    public i0(boolean z4, List list, long j2) {
        this.a = z4;
        this.f12471b = list;
        this.f12472c = j2;
    }

    public final long a() {
        return this.f12472c;
    }

    public final boolean b() {
        return this.a;
    }

    public final List c() {
        return this.f12471b;
    }

    public final String toString() {
        return Application.s("ﾚ") + this.a + Application.s("ﾛ") + this.f12471b + Application.s("ﾜ") + this.f12472c + ')';
    }
}
