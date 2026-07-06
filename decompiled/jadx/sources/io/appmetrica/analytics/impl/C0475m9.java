package io.appmetrica.analytics.impl;

import java.util.LinkedList;

/* renamed from: io.appmetrica.analytics.impl.m9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0475m9 extends Ef {
    public final C0458lh a;

    /* renamed from: b, reason: collision with root package name */
    public final C0508nh f11663b;

    /* renamed from: c, reason: collision with root package name */
    public final Zg f11664c;

    public C0475m9(Y4 y4) {
        this.a = new C0458lh(y4);
        this.f11663b = new C0508nh(y4);
        this.f11664c = new Zg(y4);
    }

    @Override // io.appmetrica.analytics.impl.Ef
    public final X8 a(int i4) {
        LinkedList linkedList = new LinkedList();
        int ordinal = EnumC0222cb.a(i4).ordinal();
        if (ordinal == 1) {
            linkedList.add(this.a);
        } else if (ordinal == 3) {
            linkedList.add(this.f11664c);
        } else if (ordinal == 27) {
            linkedList.add(this.f11663b);
            linkedList.add(this.a);
        }
        return new W8(linkedList);
    }
}
