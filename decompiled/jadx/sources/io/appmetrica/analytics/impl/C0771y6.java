package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.y6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0771y6 {
    public final Sl a = new Sl();

    /* renamed from: b, reason: collision with root package name */
    public Map f12221b = kotlin.collections.c.j();

    /* renamed from: c, reason: collision with root package name */
    public Map f12222c = kotlin.collections.c.j();

    /* renamed from: d, reason: collision with root package name */
    public IdentifiersResult f12223d;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5 A[Catch: all -> 0x0009, TRY_ENTER, TryCatch #3 {all -> 0x0009, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000f, B:10:0x0016, B:12:0x001a, B:18:0x0022, B:22:0x0059, B:23:0x006e, B:25:0x0074, B:29:0x0093, B:30:0x008e, B:33:0x00a6, B:34:0x00bd, B:36:0x00c3, B:41:0x00e5, B:43:0x00e9, B:48:0x00ed, B:50:0x00a2, B:51:0x002a), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(io.appmetrica.analytics.internal.IdentifiersResult r9) {
        /*
            r8 = this;
            monitor-enter(r8)
            io.appmetrica.analytics.internal.IdentifiersResult r0 = r8.f12223d     // Catch: java.lang.Throwable -> L9
            r1 = 0
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.id     // Catch: java.lang.Throwable -> L9
            goto Ld
        L9:
            r9 = move-exception
            goto Lf1
        Lc:
            r0 = r1
        Ld:
            if (r0 == 0) goto L22
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L16
            goto L22
        L16:
            java.lang.String r0 = r9.id     // Catch: java.lang.Throwable -> L9
            if (r0 == 0) goto Lef
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L22
            goto Lef
        L22:
            r8.f12223d = r9     // Catch: java.lang.Throwable -> L9
            java.lang.String r0 = r9.id     // Catch: java.lang.Throwable -> L9
            if (r0 != 0) goto L2a
            r2 = r1
            goto L57
        L2a:
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L9
            r2.<init>()     // Catch: java.lang.Throwable -> L9
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L57
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L57
            java.util.Iterator r0 = r3.keys()     // Catch: java.lang.Throwable -> L57
        L38:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L57
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L57
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L57
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L38
            java.lang.String r6 = r3.optString(r4)     // Catch: java.lang.Throwable -> L38
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L38
            java.util.ArrayList r5 = io.appmetrica.analytics.impl.AbstractC0351hb.a(r5)     // Catch: java.lang.Throwable -> L38
            if (r5 == 0) goto L38
            r2.put(r4, r5)     // Catch: java.lang.Throwable -> L38
            goto L38
        L57:
            if (r2 == 0) goto La2
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L9
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L9
            int r3 = kotlin.collections.c.f(r3)     // Catch: java.lang.Throwable -> L9
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L9
            java.util.Set r2 = r2.entrySet()     // Catch: java.lang.Throwable -> L9
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L9
        L6e:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L9
            if (r3 == 0) goto La6
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L9
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L9
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L9
            io.appmetrica.analytics.internal.IdentifiersResult r5 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L9
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L9
            java.util.List r3 = (java.util.List) r3     // Catch: java.lang.Throwable -> L9
            boolean r6 = io.appmetrica.analytics.impl.ko.a(r3)     // Catch: java.lang.Throwable -> L9
            if (r6 == 0) goto L8e
            r6 = r1
            goto L93
        L8e:
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L9
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L9
        L93:
            java.lang.String r3 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> L9
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r6 = r9.status     // Catch: java.lang.Throwable -> L9
            java.lang.String r7 = r9.errorExplanation     // Catch: java.lang.Throwable -> L9
            r5.<init>(r3, r6, r7)     // Catch: java.lang.Throwable -> L9
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L9
            goto L6e
        La2:
            java.util.Map r0 = kotlin.collections.c.j()     // Catch: java.lang.Throwable -> L9
        La6:
            r8.f12222c = r0     // Catch: java.lang.Throwable -> L9
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L9
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L9
            int r2 = kotlin.collections.c.f(r2)     // Catch: java.lang.Throwable -> L9
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L9
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L9
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L9
        Lbd:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L9
            if (r2 == 0) goto Led
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L9
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L9
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L9
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L9
            io.appmetrica.analytics.internal.IdentifiersResult r2 = (io.appmetrica.analytics.internal.IdentifiersResult) r2     // Catch: java.lang.Throwable -> L9
            java.lang.String r2 = r2.id     // Catch: java.lang.Throwable -> L9
            if (r2 != 0) goto Ld8
            goto Le2
        Ld8:
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Le2
            r4.<init>(r2)     // Catch: java.lang.Throwable -> Le2
            java.util.ArrayList r2 = io.appmetrica.analytics.impl.AbstractC0351hb.a(r4)     // Catch: java.lang.Throwable -> Le2
            goto Le3
        Le2:
            r2 = r1
        Le3:
            if (r2 != 0) goto Le9
            java.util.List r2 = a7.r.j()     // Catch: java.lang.Throwable -> L9
        Le9:
            r9.put(r3, r2)     // Catch: java.lang.Throwable -> L9
            goto Lbd
        Led:
            r8.f12221b = r9     // Catch: java.lang.Throwable -> L9
        Lef:
            monitor-exit(r8)
            return
        Lf1:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L9
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C0771y6.a(io.appmetrica.analytics.internal.IdentifiersResult):void");
    }

    public final synchronized void a(List list, HashMap hashMap) {
        IdentifierStatus identifierStatus;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                List list2 = (List) this.f12221b.get(str);
                if (list2 != null && !list2.isEmpty()) {
                    linkedHashMap.put(str, list2);
                }
            }
            String s4 = Application.s("\ufde0");
            Sl sl = this.a;
            String a = AbstractC0351hb.a((Map) linkedHashMap);
            IdentifiersResult identifiersResult = this.f12223d;
            if (identifiersResult == null || (identifierStatus = identifiersResult.status) == null) {
                identifierStatus = IdentifierStatus.UNKNOWN;
            }
            hashMap.put(s4, sl.a(new IdentifiersResult(a, identifierStatus, identifiersResult != null ? identifiersResult.errorExplanation : null)));
        } catch (Throwable th) {
            throw th;
        }
    }
}
