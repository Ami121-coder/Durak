package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ng extends Qg {
    public Ng(Y4 y4) {
        super(y4);
    }

    public static boolean a(String str, String str2, C0493n2 c0493n2) {
        Object obj;
        if (Application.s("\uf8b7").equals(str) && Application.s("\uf8b8").equals(str2)) {
            return true;
        }
        if (c0493n2 == null) {
            return false;
        }
        for (Pair pair : c0493n2.a) {
            if (ko.a(pair.first, str) && ((obj = pair.second) == null || ((C0468m2) obj).a.equals(str2))) {
                return true;
            }
        }
        return false;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        String value = q5.getValue();
        if (TextUtils.isEmpty(value)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            if (!Application.s("\uf8ba").equals(jSONObject.optString(Application.s("\uf8b9")))) {
                return false;
            }
            wo woVar = this.a.f10829t;
            synchronized (woVar) {
                woVar.c(woVar.b() + 1);
            }
            if (!a(jSONObject.optString(Application.s("\uf8bb")))) {
                return false;
            }
            q5.f10501n = Boolean.TRUE;
            b();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter(Application.s("\uf8bc"));
                if (!TextUtils.isEmpty(queryParameter)) {
                    C0493n2 c0493n2 = this.a.t().f11234y;
                    for (String str2 : Uri.decode(queryParameter).split(Application.s("\uf8bd"))) {
                        String decode = Uri.decode(str2);
                        int indexOf = decode.indexOf(Application.s("\uf8be"));
                        if (indexOf >= 0 && a(Uri.decode(decode.substring(0, indexOf)), Uri.decode(decode.substring(indexOf + 1)), c0493n2)) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public final void b() {
        wo woVar = this.a.f10829t;
        synchronized (woVar) {
            woVar.a(woVar.a() + 1);
        }
        this.a.z();
        N8 n8 = this.a.f10821l;
        if (n8.f10397c == null) {
            n8.a();
        }
        P8 p8 = n8.f10397c;
        p8.getClass();
        p8.f10469b = new HashSet();
        p8.f10471d = 0;
        P8 p82 = n8.f10397c;
        p82.a = true;
        S8 s8 = n8.f10396b;
        IBinaryDataHelper iBinaryDataHelper = s8.f10553c;
        R8 r82 = s8.f10552b;
        s8.a.getClass();
        iBinaryDataHelper.insert(Application.s("\uf8bf"), r82.toByteArray((R8) Q8.a(p82)));
    }
}
