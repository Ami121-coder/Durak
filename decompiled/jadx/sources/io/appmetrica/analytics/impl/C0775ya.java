package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ya, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0775ya {
    public static final HashSet a;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add(Application.s("\ufde1"));
        hashSet.add(Application.s("\ufde2"));
        hashSet.add(Application.s("\ufde3"));
        hashSet.add(Application.s("\ufde4"));
        hashSet.add(Application.s("\ufde5"));
    }

    public static ArrayList a(JSONObject jSONObject, String str) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject(str);
            if (optJSONObject != null) {
                return AbstractC0351hb.a(optJSONObject.getJSONArray(Application.s("\ufde6")));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
