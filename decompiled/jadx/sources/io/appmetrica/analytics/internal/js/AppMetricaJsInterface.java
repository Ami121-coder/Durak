package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0666u1;

/* loaded from: classes4.dex */
public class AppMetricaJsInterface {
    private final C0666u1 a;

    public AppMetricaJsInterface(C0666u1 c0666u1) {
        this.a = c0666u1;
    }

    @JavascriptInterface
    public void reportEvent(String str, String str2) {
        this.a.d(str, str2);
    }
}
