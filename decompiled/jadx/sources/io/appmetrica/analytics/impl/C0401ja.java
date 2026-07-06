package io.appmetrica.analytics.impl;

import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.ja, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0401ja implements O9 {
    public final K8 a = new K8();

    public final C0246d9[] a(byte[] bArr) {
        int i4 = 0;
        if (bArr == null) {
            return new C0246d9[0];
        }
        Map<String, byte[]> model = this.a.toModel(bArr);
        C0246d9[] c0246d9Arr = new C0246d9[model.size()];
        for (Object obj : model.entrySet()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a7.r.t();
            }
            Map.Entry entry = (Map.Entry) obj;
            C0246d9 c0246d9 = new C0246d9();
            c0246d9.a = ((String) entry.getKey()).getBytes(t7.a.b);
            c0246d9.f11129b = (byte[]) entry.getValue();
            c0246d9Arr[i4] = c0246d9;
            i4 = i5;
        }
        return c0246d9Arr;
    }
}
