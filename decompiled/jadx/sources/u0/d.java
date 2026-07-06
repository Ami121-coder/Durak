package u0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import u0.a;

/* loaded from: classes.dex */
public final class d extends a {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.d.<init>():void");
    }

    public d(a aVar) {
        p.i(aVar, "initialExtras");
        b().putAll(aVar.b());
    }

    public /* synthetic */ d(a aVar, int i4, i iVar) {
        this((i4 & 1) != 0 ? a.C0133a.f13734b : aVar);
    }

    @Override // u0.a
    public Object a(a.b bVar) {
        p.i(bVar, "key");
        return b().get(bVar);
    }

    public final void c(a.b bVar, Object obj) {
        p.i(bVar, "key");
        b().put(bVar, obj);
    }
}
