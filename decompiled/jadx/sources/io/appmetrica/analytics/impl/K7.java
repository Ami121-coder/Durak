package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class K7 {
    public final Map a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10276b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10277c;

    public K7(String str, HashMap hashMap, String str2) {
        this.f10276b = str;
        this.a = hashMap;
        this.f10277c = str2;
    }

    public final String toString() {
        return Application.s("\uf831") + this.a + Application.s("\uf832") + this.f10276b + Application.s("\uf833") + this.f10277c + Application.s("\uf834");
    }
}
