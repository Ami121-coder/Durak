package io.appmetrica.analytics.impl;

import android.util.Pair;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.j0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0391j0 {
    public Gc a;

    /* renamed from: b, reason: collision with root package name */
    public long f11478b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11479c;

    /* renamed from: d, reason: collision with root package name */
    public final C0587ql f11480d;

    public C0391j0(String str, long j2, C0587ql c0587ql) {
        this.f11478b = j2;
        try {
            this.a = new Gc(str);
        } catch (Throwable unused) {
            this.a = new Gc();
        }
        this.f11480d = c0587ql;
    }

    public final synchronized C0366i0 a() {
        try {
            if (this.f11479c) {
                this.f11478b++;
                this.f11479c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new C0366i0(AbstractC0351hb.b(this.a), this.f11478b);
    }

    public final synchronized void a(Pair pair) {
        if (this.f11480d.b(this.a, (String) pair.first, (String) pair.second)) {
            this.f11479c = true;
        }
    }

    public final synchronized String toString() {
        return Application.s("ﰐ") + this.a.size() + Application.s("ﰑ") + this.f11479c + Application.s("ﰒ") + this.f11478b;
    }
}
