package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class C implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k fromModel(RequestConfig requestConfig) {
        k kVar = new k();
        String type = requestConfig.getType();
        Charset charset = t7.a.b;
        kVar.a = type.getBytes(charset);
        j jVar = new j();
        jVar.a = B.a[requestConfig.getPreconditions().getNetworkType().ordinal()] != 1 ? 0 : 1;
        kVar.f9873b = jVar;
        kVar.f9874c = requestConfig.getUrl().getBytes(charset);
        Map<String, List<String>> headers = requestConfig.getHeaders();
        ArrayList arrayList = new ArrayList(headers.size());
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            i iVar = new i();
            iVar.a = key.getBytes(t7.a.b);
            int size = value.size();
            byte[][] bArr = new byte[size];
            for (int i4 = 0; i4 < size; i4++) {
                bArr[i4] = value.get(i4).getBytes(t7.a.b);
            }
            iVar.f9870b = bArr;
            arrayList.add(iVar);
        }
        Object[] array = arrayList.toArray(new i[0]);
        if (array == null) {
            throw new NullPointerException(Application.s("\uf667"));
        }
        kVar.f9875d = (i[]) array;
        kVar.f9876e = requestConfig.getResendIntervalForValidResponse();
        kVar.f9877f = requestConfig.getResendIntervalForInvalidResponse();
        kVar.f9878g = a7.r.D0(requestConfig.getValidResponseCodes());
        kVar.f9879h = requestConfig.getReportEventEnabled();
        String reportUrl = requestConfig.getReportUrl();
        if (reportUrl == null) {
            reportUrl = "";
        }
        kVar.f9880i = reportUrl;
        return kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r2 == null) goto L9;
     */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.idsync.internal.model.RequestConfig toModel(io.appmetrica.analytics.idsync.impl.k r17) {
        /*
            r16 = this;
            r0 = r17
            java.lang.String r1 = new java.lang.String
            byte[] r2 = r0.a
            java.nio.charset.Charset r3 = t7.a.b
            r1.<init>(r2, r3)
            io.appmetrica.analytics.idsync.internal.model.Preconditions r4 = new io.appmetrica.analytics.idsync.internal.model.Preconditions
            io.appmetrica.analytics.idsync.impl.j r2 = r0.f9873b
            if (r2 == 0) goto L1d
            int r2 = r2.a
            r5 = 1
            if (r2 != r5) goto L19
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.CELL
            goto L1b
        L19:
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.ANY
        L1b:
            if (r2 != 0) goto L1f
        L1d:
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.ANY
        L1f:
            r4.<init>(r2)
            java.lang.String r2 = new java.lang.String
            byte[] r5 = r0.f9874c
            r2.<init>(r5, r3)
            io.appmetrica.analytics.idsync.impl.i[] r3 = r0.f9875d
            int r5 = r3.length
            int r5 = kotlin.collections.c.f(r5)
            r6 = 16
            int r5 = r7.i.d(r5, r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            int r5 = r3.length
            r8 = 0
        L3d:
            if (r8 >= r5) goto L77
            r9 = r3[r8]
            java.lang.String r10 = new java.lang.String
            byte[] r11 = r9.a
            java.nio.charset.Charset r12 = t7.a.b
            r10.<init>(r11, r12)
            byte[][] r9 = r9.f9870b
            java.util.ArrayList r11 = new java.util.ArrayList
            int r12 = r9.length
            r11.<init>(r12)
            int r12 = r9.length
            r13 = 0
        L54:
            if (r13 >= r12) goto L65
            r14 = r9[r13]
            java.lang.String r15 = new java.lang.String
            java.nio.charset.Charset r7 = t7.a.b
            r15.<init>(r14, r7)
            r11.add(r15)
            int r13 = r13 + 1
            goto L54
        L65:
            kotlin.Pair r7 = z6.g.a(r10, r11)
            java.lang.Object r9 = r7.c()
            java.lang.Object r7 = r7.d()
            r6.put(r9, r7)
            int r8 = r8 + 1
            goto L3d
        L77:
            long r7 = r0.f9876e
            long r9 = r0.f9877f
            int[] r3 = r0.f9878g
            java.util.List r11 = a7.j.k0(r3)
            boolean r12 = r0.f9879h
            java.lang.String r0 = r0.f9880i
            int r3 = r0.length()
            if (r3 <= 0) goto L8d
        L8b:
            r13 = r0
            goto L8f
        L8d:
            r0 = 0
            goto L8b
        L8f:
            io.appmetrica.analytics.idsync.internal.model.RequestConfig r14 = new io.appmetrica.analytics.idsync.internal.model.RequestConfig
            r0 = r14
            r3 = r4
            r4 = r6
            r5 = r7
            r7 = r9
            r9 = r11
            r10 = r12
            r11 = r13
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.idsync.impl.C.toModel(io.appmetrica.analytics.idsync.impl.k):io.appmetrica.analytics.idsync.internal.model.RequestConfig");
    }
}
