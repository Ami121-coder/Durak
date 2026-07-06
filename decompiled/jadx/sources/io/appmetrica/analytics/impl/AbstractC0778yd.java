package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.yd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0778yd extends We implements InterfaceC0661tl {
    public AbstractC0778yd(Ia ia) {
        this(ia, null);
    }

    public AbstractC0778yd(Ia ia, String str) {
        super(ia, str);
    }

    public final int c(String str, int i4) {
        return this.a.getInt(f(str), i4);
    }

    public final long c(String str, long j2) {
        return this.a.getLong(f(str), j2);
    }

    public final String c(String str, String str2) {
        return this.a.getString(f(str), str2);
    }

    public final boolean c(String str, boolean z4) {
        return this.a.getBoolean(f(str), z4);
    }

    public final InterfaceC0661tl d(String str, int i4) {
        return (InterfaceC0661tl) b(f(str), i4);
    }

    public final InterfaceC0661tl d(String str, long j2) {
        return (InterfaceC0661tl) b(f(str), j2);
    }

    public final InterfaceC0661tl d(String str, String str2) {
        return (InterfaceC0661tl) b(f(str), str2);
    }

    public final InterfaceC0661tl d(String str, boolean z4) {
        return (InterfaceC0661tl) b(f(str), z4);
    }

    public final boolean e(String str) {
        return this.a.a(f(str));
    }

    public abstract String f(String str);

    public InterfaceC0661tl g(String str) {
        return (InterfaceC0661tl) d(f(str));
    }
}
