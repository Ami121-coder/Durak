package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;

/* renamed from: io.appmetrica.analytics.impl.q0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0566q0 implements Ca {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f11845b;

    /* renamed from: c, reason: collision with root package name */
    public final C0292f4 f11846c = new C0292f4();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f11847d = f().getHandler();

    /* renamed from: e, reason: collision with root package name */
    public final T1 f11848e = new T1();

    /* renamed from: f, reason: collision with root package name */
    public final C0452lb f11849f = new C0452lb();

    public C0566q0(Context context, S3 s32) {
        this.a = context;
        this.f11845b = s32.a();
        BaseReleaseLogger.init(context);
        f().execute(new Runnable() { // from class: io.appmetrica.analytics.impl.qq
            @Override // java.lang.Runnable
            public final void run() {
                C0566q0.e();
            }
        });
        a().a();
        G3.a().onCreate();
    }

    public static final void e() {
        ImportantLogger.INSTANCE.info(Application.s("ﳣ"), Application.s("ﳟ") + StringUtils.capitalize(Application.s("ﳠ")) + Application.s("ﳡ") + AppMetrica.getLibraryApiLevel() + Application.s("ﳢ"), new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final C0292f4 a() {
        return this.f11846c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x000b, B:9:0x0010, B:12:0x0017, B:14:0x0032, B:16:0x0036, B:17:0x0038, B:20:0x003f, B:22:0x004c, B:24:0x0045, B:25:0x001d, B:27:0x0029), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x000b, B:9:0x0010, B:12:0x0017, B:14:0x0032, B:16:0x0036, B:17:0x0038, B:20:0x003f, B:22:0x004c, B:24:0x0045, B:25:0x001d, B:27:0x0029), top: B:2:0x0001 }] */
    @Override // io.appmetrica.analytics.impl.Ca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(io.appmetrica.analytics.AppMetricaConfig r3, io.appmetrica.analytics.impl.Ua r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = io.appmetrica.analytics.impl.C0765y0.f12197g     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L4f
            if (r3 == 0) goto L1d
            java.lang.Boolean r0 = r3.crashReporting     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L10
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Le
            goto L10
        Le:
            r3 = move-exception
            goto L51
        L10:
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L17
            goto L1d
        L17:
            io.appmetrica.analytics.impl.lb r4 = r2.f11849f     // Catch: java.lang.Throwable -> Le
            r4.a()     // Catch: java.lang.Throwable -> Le
            goto L30
        L1d:
            io.appmetrica.analytics.impl.lb r0 = r2.f11849f     // Catch: java.lang.Throwable -> Le
            r0.c()     // Catch: java.lang.Throwable -> Le
            io.appmetrica.analytics.impl.lb r0 = r2.f11849f     // Catch: java.lang.Throwable -> Le
            r0.b()     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L30
            io.appmetrica.analytics.impl.lb r0 = r2.f11849f     // Catch: java.lang.Throwable -> Le
            android.content.Context r1 = r2.a     // Catch: java.lang.Throwable -> Le
            r0.a(r1, r3, r4)     // Catch: java.lang.Throwable -> Le
        L30:
            if (r3 == 0) goto L45
            java.lang.Boolean r4 = r3.appOpenTrackingEnabled     // Catch: java.lang.Throwable -> Le
            if (r4 != 0) goto L38
            java.lang.Boolean r4 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Le
        L38:
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> Le
            if (r4 == 0) goto L3f
            goto L45
        L3f:
            io.appmetrica.analytics.impl.T1 r4 = r2.f11848e     // Catch: java.lang.Throwable -> Le
            r4.c()     // Catch: java.lang.Throwable -> Le
            goto L4a
        L45:
            io.appmetrica.analytics.impl.T1 r4 = r2.f11848e     // Catch: java.lang.Throwable -> Le
            r4.b()     // Catch: java.lang.Throwable -> Le
        L4a:
            if (r3 == 0) goto L4f
            r3 = 1
            io.appmetrica.analytics.impl.C0765y0.f12197g = r3     // Catch: java.lang.Throwable -> Le
        L4f:
            monitor-exit(r2)
            return
        L51:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0566q0.a(io.appmetrica.analytics.AppMetricaConfig, io.appmetrica.analytics.impl.Ua):void");
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final Handler b() {
        return this.f11847d;
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final T1 c() {
        return this.f11848e;
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final C0452lb d() {
        return this.f11849f;
    }

    public final IHandlerExecutor f() {
        return this.f11845b;
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final ICommonExecutor getDefaultExecutor() {
        return this.f11845b;
    }
}
