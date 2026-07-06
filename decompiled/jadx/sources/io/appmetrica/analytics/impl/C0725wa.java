package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.wa, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0725wa extends D2 {

    /* renamed from: b, reason: collision with root package name */
    public final C0650ta f12136b;

    /* renamed from: c, reason: collision with root package name */
    public final C0650ta f12137c;

    /* renamed from: d, reason: collision with root package name */
    public final C0700va f12138d;

    public C0725wa(int i4, int i5, int i6) {
        this(i4, new C0650ta(i5), new C0650ta(i6));
    }

    public C0725wa(int i4, C0650ta c0650ta, C0650ta c0650ta2) {
        super(i4);
        this.f12138d = new C0700va();
        this.f12136b = c0650ta;
        this.f12137c = c0650ta2;
    }

    @Override // io.appmetrica.analytics.impl.D2, io.appmetrica.analytics.impl.InterfaceC0675ua
    public final Ln a(Map<String, String> map) {
        HashMap hashMap;
        int i4;
        int i5 = 0;
        if (map != null) {
            hashMap = new HashMap();
            Set<Map.Entry<String, String>> entrySet = map.entrySet();
            Map.Entry[] entryArr = (Map.Entry[]) entrySet.toArray(new Map.Entry[entrySet.size()]);
            Arrays.sort(entryArr, this.f12138d);
            int length = entryArr.length;
            i4 = 0;
            int i6 = 0;
            boolean z4 = false;
            int i7 = 0;
            while (i5 < length) {
                Map.Entry entry = entryArr[i5];
                Ln a = this.f12136b.a((String) entry.getKey());
                Ln a3 = this.f12137c.a((String) entry.getValue());
                int utf8BytesLength = StringUtils.getUtf8BytesLength((String) entry.getValue()) + StringUtils.getUtf8BytesLength((String) entry.getKey());
                int utf8BytesLength2 = StringUtils.getUtf8BytesLength((String) a3.a) + StringUtils.getUtf8BytesLength((String) a.a);
                if (z4 || utf8BytesLength2 + i7 > this.a) {
                    i6++;
                    i4 += utf8BytesLength;
                    z4 = true;
                } else {
                    i4 = a3.f10334b.getBytesTruncated() + a.f10334b.getBytesTruncated() + i4;
                    int utf8BytesLength3 = StringUtils.getUtf8BytesLength((String) a3.a) + StringUtils.getUtf8BytesLength((String) a.a) + i7;
                    hashMap.put((String) a.a, (String) a3.a);
                    i7 = utf8BytesLength3;
                }
                i5++;
            }
            i5 = i6;
        } else {
            hashMap = null;
            i4 = 0;
        }
        return new Ln(hashMap, new C0520o4(i5, i4));
    }
}
