package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class El {
    public final /* synthetic */ Gl a;

    public El(Gl gl) {
        this.a = gl;
    }

    public final void a(String str, Il il, C0284em c0284em) {
        ArrayList arrayList;
        synchronized (this.a.f10164b) {
            try {
                Collection collection = (Collection) this.a.a.a.get(str);
                arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Pl) it.next()).a(il, c0284em);
        }
    }
}
