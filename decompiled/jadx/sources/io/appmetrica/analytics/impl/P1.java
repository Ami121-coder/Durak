package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class P1 implements Thread.UncaughtExceptionHandler {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f10461e = new AtomicBoolean();
    public final Ga a;

    /* renamed from: b, reason: collision with root package name */
    public final C0621s6 f10462b = C0215c4.l().n();

    /* renamed from: c, reason: collision with root package name */
    public final C0547p6 f10463c = new C0547p6();

    /* renamed from: d, reason: collision with root package name */
    public final Cn f10464d = new Cn();

    public P1(C0447l6 c0447l6) {
        this.a = c0447l6;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        StackTraceElement[] stackTraceElementArr;
        try {
            f10461e.set(true);
            Ga ga = this.a;
            C0713vn apply = this.f10463c.apply(thread);
            Cn cn = this.f10464d;
            Thread a = cn.a.a();
            ArrayList a3 = cn.a(a, thread);
            if (thread != a) {
                try {
                    stackTraceElementArr = cn.a.b();
                    if (stackTraceElementArr == null) {
                        try {
                            stackTraceElementArr = a.getStackTrace();
                        } catch (SecurityException unused) {
                        }
                    }
                } catch (SecurityException unused2) {
                    stackTraceElementArr = null;
                }
                a3.add(0, (C0713vn) cn.f10064b.apply(a, stackTraceElementArr));
            }
            ga.a(th, new V(apply, a3, this.f10462b.a.a()));
        } catch (Throwable th2) {
            LoggerStorage.getMainPublicOrAnonymousLogger().error(th2, th2.getMessage(), new Object[0]);
        }
    }
}
