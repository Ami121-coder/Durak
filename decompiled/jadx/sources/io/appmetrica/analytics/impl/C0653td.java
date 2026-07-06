package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.td, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0653td {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11987b;

    public C0653td(List list, long j2) {
        this.a = list;
        this.f11987b = j2;
    }

    public final String a() {
        JSONObject jSONObject;
        try {
            JSONObject jSONObject2 = new JSONObject();
            String s4 = Application.s("ﴥ");
            List<C0198bd> list = this.a;
            ArrayList arrayList = new ArrayList(a7.r.u(list, 10));
            for (C0198bd c0198bd : list) {
                c0198bd.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put(Application.s("ﴦ"), c0198bd.a);
                    jSONObject.put(Application.s("ﴧ"), c0198bd.f10977b);
                } catch (Throwable unused) {
                    jSONObject = new JSONObject();
                }
                arrayList.add(jSONObject);
            }
            jSONObject2.put(s4, new JSONArray((Collection) arrayList));
            jSONObject2.put(Application.s("ﴨ"), this.f11987b);
            return jSONObject2.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0653td)) {
            return false;
        }
        C0653td c0653td = (C0653td) obj;
        return kotlin.jvm.internal.p.e(this.a, c0653td.a) && this.f11987b == c0653td.f11987b;
    }

    public final int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f11987b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return Application.s("ﴩ") + this.a + Application.s("ﴪ") + this.f11987b + ')';
    }
}
