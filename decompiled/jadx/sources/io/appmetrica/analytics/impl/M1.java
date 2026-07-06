package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes4.dex */
public final class M1 {

    /* renamed from: d, reason: collision with root package name */
    public static B1 f10338d;
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final A1 f10339b;

    /* renamed from: c, reason: collision with root package name */
    public BinderC0791z1 f10340c;

    public M1(Context context, A1 a12) {
        this.a = context;
        this.f10339b = a12;
    }

    public final int a(Intent intent, int i4, int i5) {
        B1 b12 = f10338d;
        if (b12 == null) {
            return 2;
        }
        ((C0665u0) ((C1) b12).f10020c).a.stopSelf(i5);
        return 2;
    }

    public final IBinder a(Intent intent) {
        B1 b12 = f10338d;
        if (b12 != null) {
            ((C1) b12).a(intent);
        }
        String action = intent.getAction();
        if (action != null && kotlin.text.g.N(action, Application.s("\uf850"), false, 2, (Object) null)) {
            return new Bo();
        }
        BinderC0791z1 binderC0791z1 = this.f10340c;
        if (binderC0791z1 != null) {
            return binderC0791z1;
        }
        kotlin.jvm.internal.p.w(Application.s("\uf851"));
        return null;
    }

    public final void a(Intent intent, int i4) {
        B1 b12 = f10338d;
        if (b12 != null) {
            ((C0665u0) ((C1) b12).f10020c).a.stopSelf(i4);
        }
    }

    public final void a(Configuration configuration) {
        if (f10338d != null) {
            C0526oa.I.v().a(configuration);
        }
    }

    public final void b() {
        C0526oa.a(this.a);
        PublicLogger.Companion.init(this.a);
        Context context = this.a;
        A1 a12 = this.f10339b;
        if (f10338d == null) {
            C1 c12 = new C1(context, a12, new C0267e5(context));
            C0257dk c0257dk = C0526oa.I.f11781v;
            F1 f12 = new F1(c12);
            LinkedHashMap linkedHashMap = c0257dk.a;
            Object obj = linkedHashMap.get(1);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(1, obj);
            }
            ((List) obj).add(f12);
            f10338d = c12;
        }
        B1 b12 = f10338d;
        if (b12 != null) {
            this.f10340c = new BinderC0791z1(b12);
            C0526oa c0526oa = C0526oa.I;
            c0526oa.f11765f = new C0460lj(c0526oa.a, new C0485mj(b12));
            ((C1) b12).onCreate();
        }
    }

    public final void b(Intent intent) {
        B1 b12 = f10338d;
        if (b12 != null) {
            ((C1) b12).c(intent);
        }
    }

    public final void c() {
        B1 b12 = f10338d;
        if (b12 != null) {
            ((C1) b12).onDestroy();
        }
    }

    public final boolean c(Intent intent) {
        B1 b12 = f10338d;
        if (b12 != null) {
            ((C1) b12).b(intent);
        }
        String action = intent.getAction();
        return (action == null || !kotlin.text.g.N(action, Application.s("\uf850"), false, 2, (Object) null)) && intent.getData() == null;
    }

    public final void d() {
        f10338d = null;
    }
}
