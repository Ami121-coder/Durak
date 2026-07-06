package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class D4 extends Ef {
    public final C4 a;

    public D4(C0769y4 c0769y4) {
        this.a = new C4(c0769y4);
    }

    @Override // io.appmetrica.analytics.impl.Ef
    public final X8 a(int i4) {
        ArrayList arrayList = new ArrayList();
        int ordinal = EnumC0222cb.a(i4).ordinal();
        if (ordinal == 12) {
            arrayList.add(this.a.a);
        } else if (ordinal == 14) {
            arrayList.add(this.a.f10028b);
        } else if (ordinal == 34) {
            arrayList.add(this.a.f10029c);
        }
        return new W8(arrayList);
    }
}
