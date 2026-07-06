package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.s6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0621s6 implements Bf {

    /* renamed from: b, reason: collision with root package name */
    public static final C0596r6 f11944b = new C0596r6();
    public final Bf a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0621s6() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0621s6.<init>():void");
    }

    public C0621s6(Bf bf) {
        this.a = bf;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C0621s6(io.appmetrica.analytics.impl.Bf r1, int r2, kotlin.jvm.internal.i r3) {
        /*
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto Ld
            io.appmetrica.analytics.impl.r6 r1 = io.appmetrica.analytics.impl.C0621s6.f11944b
            r1.getClass()
            io.appmetrica.analytics.impl.Bf r1 = io.appmetrica.analytics.impl.C0596r6.a()
        Ld:
            r0.<init>(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0621s6.<init>(io.appmetrica.analytics.impl.Bf, int, kotlin.jvm.internal.i):void");
    }

    @Override // io.appmetrica.analytics.impl.Bf
    public final String a() {
        return this.a.a();
    }

    public final boolean a(String str) {
        String s4 = Application.s("ﴊ");
        try {
            String a = this.a.a();
            if (a == null || a.length() <= 0) {
                return false;
            }
            StringBuilder sb = new StringBuilder(s4);
            sb.append(str);
            return kotlin.text.g.A(a, sb.toString(), false, 2, (Object) null);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean b() {
        try {
            String a = this.a.a();
            if (a != null && a.length() > 0) {
                return !kotlin.text.g.T(a, Application.s("ﴊ"), false, 2, (Object) null);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
