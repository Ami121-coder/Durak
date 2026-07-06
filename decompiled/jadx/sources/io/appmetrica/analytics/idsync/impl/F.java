package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class F implements Converter {
    public final String a = Application.s("\uf672");

    /* renamed from: b, reason: collision with root package name */
    public final String f9842b = Application.s("\uf673");

    /* renamed from: c, reason: collision with root package name */
    public final String f9843c = Application.s("\uf674");

    /* renamed from: d, reason: collision with root package name */
    public final String f9844d = Application.s("\uf675");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String fromModel(List<E> list) {
        ?? j2;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        String str = this.a;
        if (list != null) {
            j2 = new ArrayList(a7.r.u(list, 10));
            for (E e4 : list) {
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put(this.f9842b, e4.a);
                    jSONObject.put(this.f9843c, e4.f9840b);
                    jSONObject.put(this.f9844d, z.a(e4.f9841c));
                } catch (Throwable unused) {
                    jSONObject = new JSONObject();
                }
                j2.add(jSONObject);
            }
        } else {
            j2 = a7.r.j();
        }
        jSONObject2.put(str, new JSONArray((Collection) j2));
        return jSONObject2.toString();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<E> toModel(String str) {
        JSONArray optJSONArray;
        E e4;
        int i4;
        try {
            ArrayList arrayList = new ArrayList();
            if (str == null || (optJSONArray = new JSONObject(str).optJSONArray(this.a)) == null) {
                return arrayList;
            }
            int length = optJSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
                if (optJSONObject != null) {
                    try {
                        String string = optJSONObject.getString(this.f9842b);
                        long j2 = optJSONObject.getLong(this.f9843c);
                        String string2 = optJSONObject.getString(this.f9844d);
                        int[] b2 = A.b(4);
                        int length2 = b2.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length2) {
                                i4 = 0;
                                break;
                            }
                            i4 = b2[i6];
                            if (kotlin.jvm.internal.p.e(z.a(i4), string2)) {
                                break;
                            }
                            i6++;
                        }
                        if (i4 == 0) {
                            i4 = 1;
                        }
                        e4 = new E(string, j2, i4);
                    } catch (Throwable unused) {
                        e4 = null;
                    }
                    if (e4 != null) {
                        arrayList.add(e4);
                    }
                }
            }
            return arrayList;
        } catch (Throwable unused2) {
            return a7.r.j();
        }
    }
}
