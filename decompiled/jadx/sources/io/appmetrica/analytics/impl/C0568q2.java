package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.q2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0568q2 {
    public final Ve a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11852b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11853c;

    /* renamed from: d, reason: collision with root package name */
    public final SystemTimeProvider f11854d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f11855e;

    public C0568q2(R4 r4, Ve ve) {
        this.a = ve;
        r4.b();
        this.f11852b = TimeUnit.MINUTES.toMillis(1L);
        this.f11853c = TimeUnit.DAYS.toMillis(7L);
        this.f11854d = new SystemTimeProvider();
        Map<String, Long> f4 = ve.f();
        a(f4);
        this.f11855e = f4;
    }

    public final void a(Map map) {
        long currentTimeMillis = this.f11854d.currentTimeMillis();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (((Number) entry.getValue()).longValue() < currentTimeMillis - this.f11853c) {
                linkedHashSet.add(str);
            }
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }
}
