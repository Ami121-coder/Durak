package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.system.SystemPropertiesHelper;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.c4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0215c4 {

    /* renamed from: w, reason: collision with root package name */
    public static volatile C0215c4 f11000w;
    public final C0621s6 a;

    /* renamed from: b, reason: collision with root package name */
    public final E7 f11001b;

    /* renamed from: c, reason: collision with root package name */
    public final S3 f11002c;

    /* renamed from: d, reason: collision with root package name */
    public final G1 f11003d;

    /* renamed from: e, reason: collision with root package name */
    public final C0515o f11004e;

    /* renamed from: f, reason: collision with root package name */
    public final Vk f11005f;

    /* renamed from: g, reason: collision with root package name */
    public final F5 f11006g;

    /* renamed from: h, reason: collision with root package name */
    public final C0465m f11007h;

    /* renamed from: i, reason: collision with root package name */
    public final C0464ln f11008i;

    /* renamed from: j, reason: collision with root package name */
    public C0703vd f11009j;

    /* renamed from: k, reason: collision with root package name */
    public final C0590r0 f11010k;

    /* renamed from: l, reason: collision with root package name */
    public volatile Z3 f11011l;

    /* renamed from: m, reason: collision with root package name */
    public final Sc f11012m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Ue f11013n;

    /* renamed from: o, reason: collision with root package name */
    public C0178aj f11014o;

    /* renamed from: p, reason: collision with root package name */
    public final C0790z0 f11015p;

    /* renamed from: q, reason: collision with root package name */
    public final L1 f11016q;

    /* renamed from: r, reason: collision with root package name */
    public final C0247da f11017r;

    /* renamed from: s, reason: collision with root package name */
    public volatile C0185b0 f11018s;

    /* renamed from: t, reason: collision with root package name */
    public volatile N9 f11019t;

    /* renamed from: u, reason: collision with root package name */
    public volatile H7 f11020u;

    /* renamed from: v, reason: collision with root package name */
    public volatile C0241d4 f11021v;

    public C0215c4(C0621s6 c0621s6, E7 e7, S3 s32, C0465m c0465m, G1 g12, C0515o c0515o, Vk vk, F5 f5, C0464ln c0464ln, C0590r0 c0590r0) {
        this.f11012m = new Sc();
        this.f11015p = new C0790z0();
        this.f11016q = new L1();
        this.f11017r = new C0247da();
        new D7();
        this.f11020u = new H7();
        this.a = c0621s6;
        this.f11001b = e7;
        this.f11002c = s32;
        this.f11007h = c0465m;
        this.f11003d = g12;
        this.f11004e = c0515o;
        this.f11005f = vk;
        this.f11006g = f5;
        this.f11008i = c0464ln;
        this.f11010k = c0590r0;
    }

    public C0215c4(C0621s6 c0621s6, C0515o c0515o, S3 s32) {
        this(c0621s6, c0515o, s32, new C0465m(c0515o));
    }

    public C0215c4(C0621s6 c0621s6, C0515o c0515o, S3 s32, C0465m c0465m) {
        this(c0621s6, new E7(), s32, c0465m, new G1(), c0515o, new Vk(c0515o, c0465m), new F5(c0515o), new C0464ln(), new C0590r0());
    }

    public static C0215c4 l() {
        if (f11000w == null) {
            synchronized (C0215c4.class) {
                try {
                    if (f11000w == null) {
                        f11000w = new C0215c4(new C0621s6(), new C0515o(), new S3());
                    }
                } finally {
                }
            }
        }
        return f11000w;
    }

    public final C0515o a() {
        return this.f11004e;
    }

    public final synchronized C0703vd a(Context context) {
        try {
            if (this.f11009j == null) {
                this.f11009j = new C0703vd(context, new lo());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11009j;
    }

    public final Ue b(Context context) {
        Ue ue = this.f11013n;
        if (ue == null) {
            synchronized (this) {
                try {
                    ue = this.f11013n;
                    if (ue == null) {
                        ue = new Ue(c(context).a(context));
                        this.f11013n = ue;
                    }
                } finally {
                }
            }
        }
        return ue;
    }

    public final C0185b0 b() {
        C0185b0 c0185b0 = this.f11018s;
        if (c0185b0 == null) {
            synchronized (this) {
                try {
                    c0185b0 = this.f11018s;
                    if (c0185b0 == null) {
                        c0185b0 = new C0185b0(this.f11015p, this.f11005f, this.f11002c);
                        this.f11018s = c0185b0;
                    }
                } finally {
                }
            }
        }
        return c0185b0;
    }

    public final C0241d4 c(Context context) {
        File file;
        C0241d4 c0241d4 = this.f11021v;
        if (c0241d4 == null) {
            synchronized (this) {
                c0241d4 = this.f11021v;
                if (c0241d4 == null) {
                    String readSystemProperty = SystemPropertiesHelper.readSystemProperty(Application.s("ﬁ"));
                    String readSystemProperty2 = SystemPropertiesHelper.readSystemProperty(Application.s("ﬂ"));
                    if (kotlin.text.g.f0(readSystemProperty)) {
                        readSystemProperty = readSystemProperty2;
                    }
                    if (!kotlin.text.g.f0(readSystemProperty)) {
                        file = new File(readSystemProperty, context.getPackageName());
                        try {
                            file.mkdirs();
                        } catch (Exception unused) {
                        }
                        c0241d4 = new C0241d4(file);
                        this.f11021v = c0241d4;
                    }
                    file = null;
                    c0241d4 = new C0241d4(file);
                    this.f11021v = c0241d4;
                }
            }
        }
        return c0241d4;
    }

    public final C0590r0 c() {
        return this.f11010k;
    }

    public final C0790z0 d() {
        return this.f11015p;
    }

    public final G1 e() {
        return this.f11003d;
    }

    public final L1 f() {
        return this.f11016q;
    }

    public final S3 g() {
        return this.f11002c;
    }

    public final F5 h() {
        return this.f11006g;
    }

    public final C0621s6 i() {
        return this.a;
    }

    public final E7 j() {
        return this.f11001b;
    }

    public final C0247da k() {
        return this.f11017r;
    }

    public final Z3 m() {
        Z3 z32 = this.f11011l;
        if (z32 == null) {
            synchronized (this) {
                try {
                    z32 = this.f11011l;
                    if (z32 == null) {
                        z32 = new Z3();
                        this.f11011l = z32;
                    }
                } finally {
                }
            }
        }
        return z32;
    }

    public final C0621s6 n() {
        return this.a;
    }

    public final Vk o() {
        return this.f11005f;
    }
}
