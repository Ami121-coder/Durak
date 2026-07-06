package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class Ck {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final Tk f10049b;

    /* renamed from: c, reason: collision with root package name */
    public final Fk f10050c;

    /* renamed from: d, reason: collision with root package name */
    public long f10051d;

    /* renamed from: e, reason: collision with root package name */
    public long f10052e;

    /* renamed from: f, reason: collision with root package name */
    public AtomicLong f10053f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10054g;

    /* renamed from: h, reason: collision with root package name */
    public volatile Rk f10055h;

    /* renamed from: i, reason: collision with root package name */
    public long f10056i;

    /* renamed from: j, reason: collision with root package name */
    public long f10057j;

    /* renamed from: k, reason: collision with root package name */
    public final SystemTimeProvider f10058k;

    public Ck(Y4 y4, Tk tk, Fk fk, SystemTimeProvider systemTimeProvider) {
        this.a = y4;
        this.f10049b = tk;
        this.f10050c = fk;
        this.f10058k = systemTimeProvider;
        a();
    }

    public final void a() {
        Fk fk = this.f10050c;
        long elapsedRealtime = this.f10058k.elapsedRealtime();
        Long l4 = fk.f10128c;
        if (l4 != null) {
            elapsedRealtime = l4.longValue();
        }
        this.f10052e = elapsedRealtime;
        Long l5 = this.f10050c.f10127b;
        this.f10051d = l5 == null ? -1L : l5.longValue();
        Long l6 = this.f10050c.f10130e;
        this.f10053f = new AtomicLong(l6 == null ? 0L : l6.longValue());
        Boolean bool = this.f10050c.f10131f;
        this.f10054g = bool == null ? true : bool.booleanValue();
        Long l7 = this.f10050c.f10132g;
        long longValue = l7 != null ? l7.longValue() : 0L;
        this.f10056i = longValue;
        Fk fk2 = this.f10050c;
        long j2 = longValue - this.f10052e;
        Long l8 = fk2.f10133h;
        if (l8 != null) {
            j2 = l8.longValue();
        }
        this.f10057j = j2;
    }

    public final String toString() {
        return Application.s("\uf72b") + this.f10051d + Application.s("\uf72c") + this.f10052e + Application.s("\uf72d") + this.f10053f + Application.s("\uf72e") + this.f10055h + Application.s("\uf72f") + this.f10056i + '}';
    }
}
