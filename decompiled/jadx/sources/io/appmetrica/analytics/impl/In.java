package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public class In implements Fi {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10203b;

    /* renamed from: c, reason: collision with root package name */
    public int f10204c = 0;

    public In(int i4, int i5) {
        this.a = i4;
        this.f10203b = i5;
    }

    public final int a() {
        return this.f10203b;
    }

    public final boolean b() {
        int i4 = this.f10204c;
        this.f10204c = i4 + 1;
        return i4 < this.a;
    }

    public final void c() {
        this.f10204c = 0;
    }
}
