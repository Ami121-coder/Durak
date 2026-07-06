package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.fa, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0298fa {

    /* renamed from: d, reason: collision with root package name */
    public static final C0298fa f11288d = new C0298fa();
    public final C0628sd a = new C0628sd();

    /* renamed from: b, reason: collision with root package name */
    public final ServiceComponentsInitializer f11289b = AbstractC0179ak.a();

    /* renamed from: c, reason: collision with root package name */
    public boolean f11290c = false;

    public static C0224cd a() {
        C0411jk c0411jk = C0526oa.I.f11763d;
        if (c0411jk.f11526b == null) {
            synchronized (c0411jk) {
                try {
                    if (c0411jk.f11526b == null) {
                        c0411jk.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﭾ"));
                        c0411jk.f11526b = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return new C0224cd(c0411jk.f11526b, C0526oa.I.y(), Application.s("ﭿ"), new SystemTimeProvider());
    }

    public final void a(Context context) {
        C0198bd c0198bd;
        C0526oa.a(context);
        this.f11289b.onCreate(context);
        this.a.getClass();
        List<String> a = C0526oa.I.f11778s.a();
        ArrayList arrayList = new ArrayList(a7.r.u(a, 10));
        for (String str : a) {
            Object loadAndInstantiateClassWithDefaultConstructor = ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor(str, ModuleServiceEntryPoint.class);
            if (loadAndInstantiateClassWithDefaultConstructor == null) {
                c0198bd = new C0198bd(str, false);
            } else {
                C0526oa.I.p().a((ModuleServiceEntryPoint<Object>) loadAndInstantiateClassWithDefaultConstructor);
                c0198bd = new C0198bd(str, true);
            }
            arrayList.add(c0198bd);
        }
        new C0486mk(C0526oa.I.D().f12247d).a(context);
        vo voVar = C0526oa.I.D().f12246c;
        synchronized (voVar) {
            voVar.a.a();
        }
        C0526oa.I.q().a();
        a().a(arrayList);
    }

    public final void b(Context context) {
        if (this.f11290c) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.f11290c) {
                    a(context);
                    this.f11290c = true;
                }
            } finally {
            }
        }
    }
}
