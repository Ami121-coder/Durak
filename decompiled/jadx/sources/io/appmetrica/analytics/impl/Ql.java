package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ql implements NetworkResponseHandler {
    public final Xl a;

    /* renamed from: b, reason: collision with root package name */
    public final W2 f10522b;

    public Ql() {
        this(new Xl(), new W2());
    }

    public Ql(Xl xl, W2 w2) {
        this.a = xl;
        this.f10522b = w2;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkResponseHandler
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0233cm handle(ResponseDataHolder responseDataHolder) {
        String str;
        String str2;
        if (200 == responseDataHolder.getResponseCode()) {
            byte[] responseData = responseDataHolder.getResponseData();
            Map<String, List<String>> responseHeaders = responseDataHolder.getResponseHeaders();
            List list = responseHeaders != null ? (List) CollectionUtils.getFromMapIgnoreCase(responseHeaders, Application.s("籠")) : null;
            if (!ko.a((Collection) list)) {
                if (Application.s("聾").equals(list.get(0))) {
                    responseData = this.f10522b.a(responseDataHolder.getResponseData());
                }
            }
            if (responseData != null) {
                Xl xl = this.a;
                xl.getClass();
                C0233cm c0233cm = new C0233cm();
                try {
                    xl.f10801h.getClass();
                    C0325gb c0325gb = new C0325gb(new String(responseData, Application.s("牢")));
                    JSONObject optJSONObject = c0325gb.optJSONObject(Application.s("磊"));
                    if (optJSONObject != null) {
                        str = optJSONObject.optString(Application.s("賂"));
                        str2 = optJSONObject.optString(Application.s("雷"));
                    } else {
                        str = "";
                        str2 = "";
                    }
                    c0233cm.f11081h = str2;
                    c0233cm.f11082i = str;
                    xl.a(c0233cm, c0325gb);
                    c0233cm.a = TextUtils.isEmpty(c0233cm.f11082i) ? 1 : 2;
                } catch (Throwable unused) {
                    c0233cm = new C0233cm();
                    c0233cm.a = 1;
                }
                if (2 == c0233cm.a) {
                    return c0233cm;
                }
            }
        }
        return null;
    }
}
