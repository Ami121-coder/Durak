package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.u3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0668u3 implements ProtobufConverter {
    public static C0618s3 a(C0693v3 c0693v3) {
        LinkedHashMap linkedHashMap;
        C0743x3 c0743x3 = c0693v3.a;
        if (c0743x3 != null) {
            C0718w3[] c0718w3Arr = c0743x3.a;
            linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(c0718w3Arr.length), 16));
            for (C0718w3 c0718w3 : c0718w3Arr) {
                Pair a = z6.g.a(c0718w3.a, c0718w3.f12121b);
                linkedHashMap.put(a.c(), a.d());
            }
        } else {
            linkedHashMap = null;
        }
        int i4 = c0693v3.f12049b;
        return new C0618s3(linkedHashMap, i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? T7.f10592b : T7.f10595e : T7.f10594d : T7.f10593c : T7.f10592b);
    }

    public static C0693v3 a(C0618s3 c0618s3) {
        C0743x3 c0743x3;
        C0693v3 c0693v3 = new C0693v3();
        Map map = c0618s3.a;
        int i4 = 0;
        if (map != null) {
            c0743x3 = new C0743x3();
            int size = map.size();
            C0718w3[] c0718w3Arr = new C0718w3[size];
            for (int i5 = 0; i5 < size; i5++) {
                c0718w3Arr[i5] = new C0718w3();
            }
            c0743x3.a = c0718w3Arr;
            int i6 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                C0718w3 c0718w3 = c0743x3.a[i6];
                c0718w3.a = str;
                c0718w3.f12121b = str2;
                i6++;
            }
        } else {
            c0743x3 = null;
        }
        c0693v3.a = c0743x3;
        int ordinal = c0618s3.f11943b.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                i4 = 2;
                if (ordinal != 2) {
                    i4 = 3;
                    if (ordinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } else {
                i4 = 1;
            }
        }
        c0693v3.f12049b = i4;
        return c0693v3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0643t3 toModel(C0768y3 c0768y3) {
        C0693v3 c0693v3 = c0768y3.a;
        if (c0693v3 == null) {
            c0693v3 = new C0693v3();
        }
        C0618s3 a = a(c0693v3);
        C0693v3[] c0693v3Arr = c0768y3.f12207b;
        ArrayList arrayList = new ArrayList(c0693v3Arr.length);
        for (C0693v3 c0693v32 : c0693v3Arr) {
            arrayList.add(a(c0693v32));
        }
        return new C0643t3(a, arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0768y3 fromModel(C0643t3 c0643t3) {
        C0768y3 c0768y3 = new C0768y3();
        c0768y3.a = a(c0643t3.a);
        int size = c0643t3.f11963b.size();
        C0693v3[] c0693v3Arr = new C0693v3[size];
        for (int i4 = 0; i4 < size; i4++) {
            c0693v3Arr[i4] = a((C0618s3) c0643t3.f11963b.get(i4));
        }
        c0768y3.f12207b = c0693v3Arr;
        return c0768y3;
    }
}
