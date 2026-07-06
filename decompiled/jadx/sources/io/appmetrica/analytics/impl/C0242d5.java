package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.d5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0242d5 {
    public final C0190b5 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0216c5 f11109b;

    /* renamed from: c, reason: collision with root package name */
    protected final Context f11110c;

    /* renamed from: d, reason: collision with root package name */
    public final R4 f11111d;

    /* renamed from: e, reason: collision with root package name */
    public final C0545p4 f11112e;

    /* renamed from: f, reason: collision with root package name */
    public final W4 f11113f;

    /* renamed from: g, reason: collision with root package name */
    protected final C0284em f11114g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0331gh f11115h;

    /* renamed from: i, reason: collision with root package name */
    public final I8 f11116i;

    /* renamed from: j, reason: collision with root package name */
    public final ICommonExecutor f11117j;

    /* renamed from: k, reason: collision with root package name */
    public final Gb f11118k;

    /* renamed from: l, reason: collision with root package name */
    public final InterfaceC0649t9 f11119l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11120m;

    public C0242d5(Context context, R4 r4, C0545p4 c0545p4, W4 w4, C0284em c0284em, InterfaceC0331gh interfaceC0331gh, ICommonExecutor iCommonExecutor, int i4, Gb gb, InterfaceC0649t9 interfaceC0649t9) {
        this(context, r4, c0545p4, w4, c0284em, interfaceC0331gh, iCommonExecutor, new I8(), i4, new C0190b5(c0545p4.a), new C0216c5(context, r4), gb, interfaceC0649t9);
    }

    public C0242d5(Context context, R4 r4, C0545p4 c0545p4, W4 w4, C0284em c0284em, InterfaceC0331gh interfaceC0331gh, ICommonExecutor iCommonExecutor, I8 i8, int i4, C0190b5 c0190b5, C0216c5 c0216c5, Gb gb, InterfaceC0649t9 interfaceC0649t9) {
        this.f11110c = context;
        this.f11111d = r4;
        this.f11112e = c0545p4;
        this.f11113f = w4;
        this.f11114g = c0284em;
        this.f11115h = interfaceC0331gh;
        this.f11117j = iCommonExecutor;
        this.f11116i = i8;
        this.f11120m = i4;
        this.a = c0190b5;
        this.f11109b = c0216c5;
        this.f11118k = gb;
        this.f11119l = interfaceC0649t9;
    }

    public static Qk a(Y4 y4, wo woVar, X4 x4) {
        Pk pk = new Pk(woVar);
        return new Qk(y4, pk, x4, new C0376ia(y4, pk, new Tk(y4.h(), Application.s("ﭖ")), AbstractC0766y1.a(), new SystemTimeProvider()), new A2(y4, pk, new Tk(y4.h(), Application.s("ﭗ")), AbstractC0766y1.a(), new SystemTimeProvider()));
    }

    public static C0633si a(Y4 y4, Y8 y8) {
        return new C0633si(y8, y4);
    }

    public static T4 b() {
        return new T4();
    }

    public static Y8 c(Y4 y4) {
        return new Y8(y4);
    }

    public final N8 a() {
        Context context = this.f11110c;
        R4 r4 = this.f11111d;
        return new N8(new S8(context, r4), this.f11120m);
    }

    public final Pg a(Y4 y4) {
        return new Pg(new C0357hh(y4, this.f11115h, new D3()), this.f11114g, new C0279eh(this.f11112e));
    }

    public final C0450l9 a(Ve ve, wo woVar, Qk qk, M6 m6, C0391j0 c0391j0, Ik ik, C0683ui c0683ui) {
        return new C0450l9(ve, woVar, qk, m6, c0391j0, this.f11116i, ik, this.f11120m, new C0164a5(c0683ui), new SystemTimeProvider());
    }

    public final C0568q2 a(Ve ve) {
        return new C0568q2(this.f11111d, ve);
    }

    public InterfaceC0599r9 a(InterfaceC0724w9 interfaceC0724w9, M6 m6, Pg pg, C0545p4 c0545p4, R4 r4, Ve ve) {
        return this.f11119l.a(interfaceC0724w9, m6, pg, c0545p4, r4, ve).a();
    }

    public final M6 b(Y4 y4) {
        return new M6(y4, C0526oa.I.B().c(this.f11110c, this.f11111d), new I6(y4.c()), new C0321g7());
    }

    public final C0494n3 b(Ve ve) {
        Context context = this.f11110c;
        return new C0494n3(context, ve, context.getPackageName(), new SafePackageManager());
    }

    public final Ik c() {
        return new Ik(this.f11110c, this.f11111d);
    }

    public final C0190b5 d() {
        return this.a;
    }

    public final C0683ui d(Y4 y4) {
        C0683ui c0683ui = new C0683ui(y4, this.f11113f.a(), this.f11117j);
        Gb gb = this.f11118k;
        synchronized (gb) {
            gb.f10150c.add(c0683ui);
        }
        return c0683ui;
    }

    public final C0216c5 e() {
        return this.f11109b;
    }

    public final wo f() {
        wo woVar;
        Ao c0221ca;
        zo D = C0526oa.I.D();
        R4 r4 = this.f11111d;
        synchronized (D) {
            try {
                String valueOf = String.valueOf(r4);
                LinkedHashMap linkedHashMap = D.f12245b;
                Object obj = linkedHashMap.get(valueOf);
                if (obj == null) {
                    Ve ve = new Ve(C0526oa.I.B().b(D.a, r4));
                    if (r4.d()) {
                        String s4 = Application.s("ﭘ");
                        String str = Application.s("ﭙ") + r4.f10529b + Application.s("ﭚ");
                        c0221ca = new C0345h5(a7.r.m(new Pair[]{z6.g.a(str, new C0221ca(D.a, str)), z6.g.a(s4, new C0221ca(D.a, s4))}));
                    } else {
                        c0221ca = new C0221ca(D.a, Application.s("ﭙ") + r4.f10529b + Application.s("ﭚ"));
                    }
                    obj = new wo(ve, c0221ca, valueOf);
                    linkedHashMap.put(valueOf, obj);
                }
                woVar = (wo) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return woVar;
    }
}
