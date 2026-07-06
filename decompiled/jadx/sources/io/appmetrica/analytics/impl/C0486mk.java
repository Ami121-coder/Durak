package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.badlogic.gdx.Input;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.mk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0486mk extends Kc {
    public final vo a;

    public C0486mk() {
        this(C0526oa.k().D().b());
    }

    public C0486mk(vo voVar) {
        this.a = voVar;
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final void a(int i4) {
        vo voVar = this.a;
        synchronized (voVar) {
            xo xoVar = voVar.a;
            xoVar.a(xoVar.a().put(Application.s("ﲇ"), i4));
        }
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final int b() {
        int optInt;
        vo voVar = this.a;
        synchronized (voVar) {
            optInt = voVar.a.a().optInt(Application.s("ﲇ"), -1);
        }
        return optInt;
    }

    @Override // io.appmetrica.analytics.impl.Kc
    public final SparseArray<Jc> c() {
        SparseArray<Jc> sparseArray = new SparseArray<>(1);
        sparseArray.put(112, new C0511nk(this.a));
        sparseArray.put(Input.Keys.CAPS_LOCK, new C0536ok());
        sparseArray.put(116, new C0610rk());
        return sparseArray;
    }
}
