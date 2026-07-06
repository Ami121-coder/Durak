package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Eb implements InterfaceC0210c {
    public final InterfaceC0314g0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Cn f10093b = new Cn();

    public Eb(InterfaceC0314g0 interfaceC0314g0) {
        this.a = interfaceC0314g0;
    }

    public static final void a(Eb eb, V v4) {
        eb.a.a(v4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0210c
    public final void onAppNotResponding() {
        StackTraceElement[] stackTraceElementArr;
        Cn cn = this.f10093b;
        Thread a = cn.a.a();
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
        final V v4 = new V((C0713vn) cn.f10064b.apply(a, stackTraceElementArr), cn.a(a, null), cn.f10065c.a());
        ((A9) C0215c4.l().f11002c.a()).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.bp
            @Override // java.lang.Runnable
            public final void run() {
                Eb.a(Eb.this, v4);
            }
        });
    }
}
