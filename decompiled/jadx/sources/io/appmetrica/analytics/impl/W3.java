package io.appmetrica.analytics.impl;

import android.content.Context;
import android.util.SparseArray;

/* loaded from: classes4.dex */
public final class W3 extends Kc {
    public final Ue a;

    public W3(Context context) {
        this(new Ue(C0215c4.l().c(context).b(context)));
    }

    public W3(Ue ue) {
        this.a = ue;
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final void a(int i4) {
        this.a.c(i4);
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final int b() {
        return (int) this.a.a(-1L);
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final SparseArray<Jc> c() {
        return new SparseArray<>();
    }
}
