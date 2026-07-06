package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.JsonParser;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class L implements JsonParser {
    public final Y a;

    /* renamed from: b, reason: collision with root package name */
    public final X f12441b;

    /* JADX WARN: Multi-variable type inference failed */
    public L() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public L(Y y4, X x4) {
        this.a = y4;
        this.f12441b = x4;
    }

    public /* synthetic */ L(Y y4, X x4, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new Y(null, null, null, 7, null) : y4, (i4 & 2) != 0 ? new X() : x4);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final J parse(JSONObject jSONObject) {
        N n4;
        P p4;
        Q q4;
        boolean z4 = AbstractC0828o.a;
        String s4 = Application.s("ｽ");
        boolean extractFeature = RemoteConfigJsonUtils.extractFeature(jSONObject, s4, z4);
        Y y4 = this.a;
        X x4 = this.f12441b;
        x4.getClass();
        JSONObject optJSONObject = jSONObject.optJSONObject(s4);
        if (optJSONObject == null) {
            q4 = new Q();
            q4.a = new N();
            q4.f12449b = new P();
            O o2 = new O();
            o2.f12445c = AbstractC0828o.f12483b;
            q4.f12450c = o2;
        } else {
            Q q5 = new Q();
            x4.a.getClass();
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(Application.s("ｾ"));
            String s5 = Application.s("ｿ");
            O o4 = null;
            if (optJSONObject2 == null) {
                n4 = null;
            } else {
                n4 = new N();
                Boolean optBooleanOrNull = JsonUtils.optBooleanOrNull(optJSONObject2, s5);
                if (optBooleanOrNull != null) {
                    n4.a = optBooleanOrNull.booleanValue();
                }
            }
            if (n4 != null) {
                q5.a = n4;
            }
            x4.f12455b.getClass();
            JSONObject optJSONObject3 = optJSONObject.optJSONObject(Application.s("ﾀ"));
            if (optJSONObject3 == null) {
                p4 = null;
            } else {
                p4 = new P();
                Boolean optBooleanOrNull2 = JsonUtils.optBooleanOrNull(optJSONObject3, s5);
                if (optBooleanOrNull2 != null) {
                    p4.a = optBooleanOrNull2.booleanValue();
                }
                Long optLongOrNull = JsonUtils.optLongOrNull(optJSONObject3, Application.s("ﾁ"));
                if (optLongOrNull != null) {
                    p4.f12447b = optLongOrNull.longValue();
                }
            }
            if (p4 != null) {
                q5.f12449b = p4;
            }
            x4.f12456c.getClass();
            JSONObject optJSONObject4 = optJSONObject.optJSONObject(Application.s("ﾂ"));
            if (optJSONObject4 != null) {
                o4 = new O();
                Boolean optBooleanOrNull3 = JsonUtils.optBooleanOrNull(optJSONObject4, s5);
                if (optBooleanOrNull3 != null) {
                    o4.a = optBooleanOrNull3.booleanValue();
                }
                JSONArray optJSONArray = optJSONObject4.optJSONArray(Application.s("ﾃ"));
                if (optJSONArray != null) {
                    r7.h p5 = r7.i.p(0, optJSONArray.length());
                    ArrayList arrayList = new ArrayList(a7.r.u(p5, 10));
                    a7.h0 it = p5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(optJSONArray.getString(it.a()));
                    }
                    Object[] array = arrayList.toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException(Application.s("ﾄ"));
                    }
                    o4.f12445c = (String[]) array;
                }
                Long optLongOrNull2 = JsonUtils.optLongOrNull(optJSONObject4, Application.s("ﾅ"));
                if (optLongOrNull2 != null) {
                    o4.f12444b = optLongOrNull2.longValue();
                }
            }
            if (o4 != null) {
                q5.f12450c = o4;
            }
            q4 = q5;
        }
        return new J(extractFeature, y4.toModel(q4));
    }

    public final J b(JSONObject jSONObject) {
        return (J) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Parser
    public final Object parseOrNull(JSONObject jSONObject) {
        return (J) JsonParser.DefaultImpls.parseOrNull(this, jSONObject);
    }
}
