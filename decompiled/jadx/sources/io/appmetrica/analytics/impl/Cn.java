package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.BiFunction;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes4.dex */
public final class Cn {
    public final Bn a;

    /* renamed from: b, reason: collision with root package name */
    public final BiFunction f10064b;

    /* renamed from: c, reason: collision with root package name */
    public final Bf f10065c;

    public Cn() {
        this(new C0813zn(), new C0476ma(), C0215c4.l().n());
    }

    public Cn(Bn bn, C0476ma c0476ma, C0621s6 c0621s6) {
        this.a = bn;
        this.f10064b = c0476ma;
        this.f10065c = c0621s6;
    }

    public final ArrayList a(Thread thread, Thread thread2) {
        Map map;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new An());
        try {
            map = this.a.c();
        } catch (SecurityException unused) {
            map = null;
        }
        if (map != null) {
            treeMap.putAll(map);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add((C0713vn) this.f10064b.apply(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }
}
