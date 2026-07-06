package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Dj implements Ra {
    public final /* synthetic */ Sj a;

    public Dj(Sj sj) {
        this.a = sj;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        Rj a = ((C0275ed) this.a).a();
        if (a != null) {
            sa.reportEvent(a.a, a.f10535b);
        }
    }
}
