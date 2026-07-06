package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0515o extends A7 implements ActivityLifecycleRegistry {
    public Application a;

    /* renamed from: b, reason: collision with root package name */
    public volatile EnumC0490n f11736b = EnumC0490n.f11685d;

    /* renamed from: c, reason: collision with root package name */
    public final C0576qa f11737c = new C0576qa(true);

    public final EnumC0490n a() {
        return this.f11736b;
    }

    public final void a(Activity activity, ActivityEvent activityEvent) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f11737c.a.get(activityEvent);
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((ActivityLifecycleListener) it.next()).onEvent(activity, activityEvent);
            }
        }
    }

    public final synchronized void a(Application application) {
        try {
            if (this.a == null) {
                this.a = application;
            }
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(Context context) {
        if (this.a == null) {
            try {
                this.a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        b();
    }

    public final synchronized void b() {
        EnumC0490n enumC0490n = this.f11736b;
        EnumC0490n enumC0490n2 = EnumC0490n.f11683b;
        if (enumC0490n != enumC0490n2 && !this.f11737c.a.isEmpty()) {
            if (this.a == null) {
                this.f11736b = EnumC0490n.f11684c;
            } else {
                this.f11736b = enumC0490n2;
                this.a.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    public final synchronized void c() {
        if (this.f11736b == EnumC0490n.f11683b && this.f11737c.a.isEmpty()) {
            this.f11736b = EnumC0490n.f11685d;
            Application application = this.a;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(activity, ActivityEvent.CREATED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        a(activity, ActivityEvent.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        a(activity, ActivityEvent.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(activity, ActivityEvent.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        a(activity, ActivityEvent.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        a(activity, ActivityEvent.STOPPED);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[Catch: all -> 0x0007, LOOP:0: B:5:0x000f->B:6:0x0011, LOOP_END, TryCatch #0 {all -> 0x0007, blocks: (B:18:0x0003, B:4:0x000d, B:6:0x0011, B:8:0x001b, B:3:0x0009), top: B:17:0x0003 }] */
    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void registerListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener r5, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent... r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r6 == 0) goto L9
            int r0 = r6.length     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto Ld
            goto L9
        L7:
            r5 = move-exception
            goto L20
        L9:
            io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[] r6 = io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent.values()     // Catch: java.lang.Throwable -> L7
        Ld:
            int r0 = r6.length     // Catch: java.lang.Throwable -> L7
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1b
            r2 = r6[r1]     // Catch: java.lang.Throwable -> L7
            io.appmetrica.analytics.impl.qa r3 = r4.f11737c     // Catch: java.lang.Throwable -> L7
            r3.a(r2, r5)     // Catch: java.lang.Throwable -> L7
            int r1 = r1 + 1
            goto Lf
        L1b:
            r4.b()     // Catch: java.lang.Throwable -> L7
            monitor-exit(r4)
            return
        L20:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L7
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0515o.registerListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011 A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:31:0x0003, B:4:0x000d, B:6:0x0011, B:8:0x001f, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034, B:17:0x0039, B:21:0x003c, B:3:0x0009), top: B:30:0x0003 }] */
    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void unregisterListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener r7, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent... r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r8 == 0) goto L9
            int r0 = r8.length     // Catch: java.lang.Throwable -> L7
            if (r0 != 0) goto Ld
            goto L9
        L7:
            r7 = move-exception
            goto L41
        L9:
            io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[] r8 = io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent.values()     // Catch: java.lang.Throwable -> L7
        Ld:
            int r0 = r8.length     // Catch: java.lang.Throwable -> L7
            r1 = 0
        Lf:
            if (r1 >= r0) goto L3c
            r2 = r8[r1]     // Catch: java.lang.Throwable -> L7
            io.appmetrica.analytics.impl.qa r3 = r6.f11737c     // Catch: java.lang.Throwable -> L7
            java.util.HashMap r4 = r3.a     // Catch: java.lang.Throwable -> L7
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L7
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L7
            if (r4 == 0) goto L39
            boolean r5 = r4.remove(r7)     // Catch: java.lang.Throwable -> L7
            if (r5 == 0) goto L39
            boolean r5 = r4.isEmpty()     // Catch: java.lang.Throwable -> L7
            if (r5 == 0) goto L34
            boolean r5 = r3.f11864b     // Catch: java.lang.Throwable -> L7
            if (r5 == 0) goto L34
            java.util.HashMap r3 = r3.a     // Catch: java.lang.Throwable -> L7
            r3.remove(r2)     // Catch: java.lang.Throwable -> L7
        L34:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L7
        L39:
            int r1 = r1 + 1
            goto Lf
        L3c:
            r6.c()     // Catch: java.lang.Throwable -> L7
            monitor-exit(r6)
            return
        L41:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0515o.unregisterListener(io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener, io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent[]):void");
    }
}
