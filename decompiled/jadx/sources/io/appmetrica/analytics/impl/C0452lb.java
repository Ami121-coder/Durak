package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.lb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0452lb {
    public final C0316g2 a = new C0316g2();

    /* renamed from: b, reason: collision with root package name */
    public final C0447l6 f11614b = new C0447l6();

    /* renamed from: c, reason: collision with root package name */
    public C0788yn f11615c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11616d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11617e;

    public final synchronized void a() {
        this.f11614b.a.clear();
        this.f11616d = false;
        this.f11617e = false;
    }

    public final synchronized void a(Context context, AppMetricaConfig appMetricaConfig, Ua ua) {
        if (this.f11617e) {
            return;
        }
        a7.r.C(this.f11614b.a, new Ga[]{this.a.a(context, appMetricaConfig, ua)});
        this.f11617e = true;
    }

    public final synchronized void b() {
        if (this.f11616d) {
            return;
        }
        C0447l6 c0447l6 = this.f11614b;
        ArrayList arrayList = C0215c4.l().f11008i.a;
        ArrayList arrayList2 = new ArrayList(a7.r.u(arrayList, 10));
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        c0447l6.a.addAll(arrayList2);
        this.f11616d = true;
    }

    public final synchronized void c() {
        try {
            if (this.f11615c != null) {
                return;
            }
            P1 p12 = new P1(this.f11614b);
            this.f11615c = new C0788yn(p12);
            C0763xn c0763xn = new C0763xn();
            c0763xn.a.add(p12);
            Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            if (defaultUncaughtExceptionHandler != null) {
                c0763xn.a.add(defaultUncaughtExceptionHandler);
            }
            Thread.setDefaultUncaughtExceptionHandler(c0763xn);
        } catch (Throwable th) {
            throw th;
        }
    }
}
