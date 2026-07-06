package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.l9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0450l9 {
    public final Ve a;

    /* renamed from: b, reason: collision with root package name */
    public final wo f11603b;

    /* renamed from: c, reason: collision with root package name */
    public final Qk f11604c;

    /* renamed from: d, reason: collision with root package name */
    public final M6 f11605d;

    /* renamed from: e, reason: collision with root package name */
    public final I8 f11606e;

    /* renamed from: f, reason: collision with root package name */
    public final Ik f11607f;

    /* renamed from: g, reason: collision with root package name */
    public final C0391j0 f11608g;

    /* renamed from: h, reason: collision with root package name */
    public final C0164a5 f11609h;

    /* renamed from: i, reason: collision with root package name */
    public final TimeProvider f11610i;

    /* renamed from: j, reason: collision with root package name */
    public final int f11611j;

    /* renamed from: k, reason: collision with root package name */
    public long f11612k;

    /* renamed from: l, reason: collision with root package name */
    public int f11613l;

    public C0450l9(Ve ve, wo woVar, Qk qk, M6 m6, C0391j0 c0391j0, I8 i8, Ik ik, int i4, C0164a5 c0164a5, SystemTimeProvider systemTimeProvider) {
        this.a = ve;
        this.f11603b = woVar;
        this.f11604c = qk;
        this.f11605d = m6;
        this.f11608g = c0391j0;
        this.f11606e = i8;
        this.f11607f = ik;
        this.f11611j = i4;
        this.f11610i = systemTimeProvider;
        this.f11609h = c0164a5;
        this.f11612k = ve.i();
        this.f11613l = ve.h();
    }

    public final void a(Q5 q5, Sk sk) {
        Map map = q5.f10503p;
        Ik ik = this.f11607f;
        ik.getClass();
        map.putAll(new HashMap(ik.f10198b));
        q5.c(this.a.j());
        q5.f10502o = Integer.valueOf(this.f11603b.b());
        C0366i0 a = this.f11608g.a();
        I8 i8 = this.f11606e;
        i8.getClass();
        H8 h8 = (H8) i8.f10188b.a(EnumC0222cb.a(q5.f10491d));
        M6 m6 = this.f11605d;
        A8 a3 = h8.a(q5);
        int i4 = q5.f10491d;
        wo woVar = this.f11603b;
        C0373i7 c0373i7 = new C0373i7(m6.f10349g, sk, i4, woVar, a3, (C0408jh) m6.f10350h.f10820k.a(), a);
        Long valueOf = Long.valueOf(sk.a);
        Uk uk = sk.f10570d;
        Long valueOf2 = Long.valueOf(sk.f10568b);
        EnumC0222cb a5 = EnumC0222cb.a(c0373i7.f11418h.f10491d);
        long j2 = 0;
        if (!AbstractC0749x9.f12163g.contains(EnumC0222cb.a(i4))) {
            synchronized (woVar) {
                JSONObject a6 = woVar.a.a();
                j2 = a6.optLong(Application.s("ﱓ"), 0L);
                woVar.a.a(a6.put(Application.s("ﱓ"), 1 + j2));
            }
        }
        m6.a(m6.f10354l.fromModel(new C0295f7(valueOf, uk, valueOf2, a5, Long.valueOf(j2), Long.valueOf(sk.f10569c), c0373i7.a())));
        this.f11609h.a.h();
    }
}
