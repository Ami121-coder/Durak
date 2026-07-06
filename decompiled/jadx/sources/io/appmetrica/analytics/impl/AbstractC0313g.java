package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0313g {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final Pk f11319b;

    /* renamed from: c, reason: collision with root package name */
    public final Tk f11320c;

    /* renamed from: d, reason: collision with root package name */
    public final Ok f11321d;

    /* renamed from: e, reason: collision with root package name */
    public final Sa f11322e;

    /* renamed from: f, reason: collision with root package name */
    public final SystemTimeProvider f11323f;

    public AbstractC0313g(Y4 y4, Pk pk, Tk tk, Ok ok, Sa sa, SystemTimeProvider systemTimeProvider) {
        this.a = y4;
        this.f11319b = pk;
        this.f11320c = tk;
        this.f11321d = ok;
        this.f11322e = sa;
        this.f11323f = systemTimeProvider;
    }

    public final Ck a(Dk dk) {
        if (this.f11320c.h()) {
            this.f11322e.reportEvent(Application.s("\uf6b6"));
        }
        Y4 y4 = this.a;
        Tk tk = this.f11320c;
        long a = this.f11319b.a();
        Tk tk2 = this.f11320c;
        tk2.a(Application.s("\uf6b7"), Long.valueOf(a));
        tk2.a(Application.s("\uf6b8"), Long.valueOf(dk.a));
        tk2.a(Application.s("\uf6b9"), Long.valueOf(dk.a));
        tk2.a(Application.s("\uf6ba"), 0L);
        tk2.a(Application.s("\uf6bb"), Boolean.TRUE);
        tk2.b();
        this.a.f10814e.a(a, this.f11321d.a, TimeUnit.MILLISECONDS.toSeconds(dk.f10076b));
        return new Ck(y4, tk, a(), new SystemTimeProvider());
    }

    public final /* bridge */ Ck a(Object obj) {
        return a((Dk) obj);
    }

    public final Fk a() {
        Ek ek = new Ek(this.f11321d);
        ek.f10105g = this.f11320c.i();
        ek.f10104f = this.f11320c.f10618c.a(Application.s("\uf6ba"));
        ek.f10102d = this.f11320c.f10618c.a(Application.s("\uf6b9"));
        ek.f10101c = this.f11320c.f10618c.a(Application.s("\uf6b7"));
        ek.f10106h = this.f11320c.f10618c.a(Application.s("\uf6b8"));
        ek.a = this.f11320c.f10618c.a(Application.s("\uf6bc"));
        return new Fk(ek);
    }

    public final Ck b() {
        if (this.f11320c.h()) {
            return new Ck(this.a, this.f11320c, a(), this.f11323f);
        }
        return null;
    }
}
