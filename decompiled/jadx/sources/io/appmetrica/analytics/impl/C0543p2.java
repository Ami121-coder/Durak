package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Pair;
import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.p2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0543p2 {
    public static void a(C0233cm c0233cm, JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject(Application.s("ﲸ"));
        if (optJSONObject != null) {
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = optJSONObject.optJSONArray(Application.s("ﲹ"));
            if (optJSONArray != null) {
                for (int i4 = 0; i4 < optJSONArray.length(); i4++) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i4);
                    String optString = optJSONObject2.optString(Application.s("ﲺ"), null);
                    if (!TextUtils.isEmpty(optString)) {
                        String optString2 = optJSONObject2.optString(Application.s("ﲻ"), null);
                        arrayList.add(new Pair(optString, optString2 != null ? new C0468m2(optString2) : null));
                    }
                }
            }
            c0233cm.f11092s = new C0493n2(arrayList);
        }
    }
}
