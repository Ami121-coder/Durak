package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.h5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0345h5 implements Ao {
    public final List a;

    public C0345h5(List<? extends Pair<String, ? extends Ao>> list) {
        this.a = list;
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final String a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            String a = ((Ao) ((Pair) it.next()).d()).a();
            if (a != null && a.length() > 0) {
                return a;
            }
        }
        return null;
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final void a(String str) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ao) ((Pair) it.next()).d()).a(str);
        }
    }
}
