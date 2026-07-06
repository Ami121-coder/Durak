package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.r5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0595r5 {
    public final String a;

    public C0595r5(String str) {
        this.a = str;
    }

    public static C0595r5 a(C0595r5 c0595r5, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = c0595r5.a;
        }
        c0595r5.getClass();
        return new C0595r5(str);
    }

    public final C0595r5 a(String str) {
        return new C0595r5(str);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0595r5) && kotlin.jvm.internal.p.e(this.a, ((C0595r5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return Application.s("ﳶ") + this.a + ')';
    }
}
