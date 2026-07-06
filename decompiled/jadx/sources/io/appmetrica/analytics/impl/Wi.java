package io.appmetrica.analytics.impl;

import java.util.Map;

/* loaded from: classes4.dex */
public final class Wi extends Qg {
    public Wi(Y4 y4) {
        super(y4);
        y4.b().a();
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Object remove;
        for (Map.Entry entry : q5.f10503p.entrySet()) {
            Ik ik = this.a.f10830u;
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            if (bArr != null) {
                ik.getClass();
                if (bArr.length != 0) {
                    remove = ik.f10198b.put(str, bArr);
                    Mk mk = ik.a;
                    mk.f10378d.insert(mk.a, mk.f10377c.toByteArray((Lk) mk.f10376b.fromModel(ik.f10198b)));
                }
            }
            remove = ik.f10198b.remove(str);
            Mk mk2 = ik.a;
            mk2.f10378d.insert(mk2.a, mk2.f10377c.toByteArray((Lk) mk2.f10376b.fromModel(ik.f10198b)));
        }
        return true;
    }
}
