package io.appmetrica.analytics.internal.js;

import android.webkit.JavascriptInterface;
import io.appmetrica.analytics.impl.C0666u1;

/* loaded from: classes4.dex */
public class AppMetricaInitializerJsInterface {
    private final C0666u1 a;

    public AppMetricaInitializerJsInterface(C0666u1 c0666u1) {
        this.a = c0666u1;
    }

    @JavascriptInterface
    public void init(String str) {
        this.a.c(str);
    }
}
