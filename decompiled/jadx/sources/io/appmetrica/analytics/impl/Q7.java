package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class Q7 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final ProtobufStateStorage f10504b;

    /* renamed from: c, reason: collision with root package name */
    public final S7 f10505c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0183ao f10506d;

    /* renamed from: e, reason: collision with root package name */
    public final Hm f10507e;

    /* renamed from: f, reason: collision with root package name */
    public final Ti f10508f;

    /* renamed from: g, reason: collision with root package name */
    public final Ri f10509g;

    /* renamed from: h, reason: collision with root package name */
    public final A6 f10510h;

    /* renamed from: i, reason: collision with root package name */
    public R7 f10511i;

    public Q7(Context context, ProtobufStateStorage protobufStateStorage, S7 s7, InterfaceC0183ao interfaceC0183ao, Hm hm, Ti ti, Ri ri, A6 a6, R7 r7) {
        this.a = context;
        this.f10504b = protobufStateStorage;
        this.f10505c = s7;
        this.f10506d = interfaceC0183ao;
        this.f10507e = hm;
        this.f10508f = ti;
        this.f10509g = ri;
        this.f10510h = a6;
        this.f10511i = r7;
    }

    public final synchronized R7 a() {
        return this.f10511i;
    }

    public final U7 a(U7 u7) {
        U7 c2;
        this.f10510h.a(this.a);
        synchronized (this) {
            b(u7);
            c2 = c();
        }
        return c2;
    }

    public final U7 b() {
        this.f10510h.a(this.a);
        return c();
    }

    public final synchronized boolean b(U7 u7) {
        boolean z4;
        try {
            if (u7.a() == T7.f10592b) {
                return false;
            }
            if (kotlin.jvm.internal.p.e(u7, this.f10511i.b())) {
                return false;
            }
            List list = (List) this.f10506d.invoke(this.f10511i.a(), u7);
            boolean z5 = list != null;
            if (list == null) {
                list = this.f10511i.a();
            }
            if (this.f10505c.a(u7, this.f10511i.b())) {
                z4 = true;
            } else {
                u7 = (U7) this.f10511i.b();
                z4 = false;
            }
            if (z4 || z5) {
                R7 r7 = this.f10511i;
                R7 r72 = (R7) this.f10507e.invoke(u7, list);
                this.f10511i = r72;
                this.f10504b.save(r72);
                AbstractC0281ej.a(Application.s("\uf6be"), r7, this.f10511i);
            }
            return z4;
        } finally {
        }
    }

    public final synchronized U7 c() {
        try {
            if (!this.f10509g.a()) {
                U7 u7 = (U7) this.f10508f.invoke();
                this.f10509g.b();
                if (u7 != null) {
                    b(u7);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (U7) this.f10511i.b();
    }
}
