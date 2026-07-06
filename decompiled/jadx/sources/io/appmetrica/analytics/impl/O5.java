package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* loaded from: classes4.dex */
public class O5 extends BaseRequestConfig {
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f10427b;

    /* renamed from: c, reason: collision with root package name */
    public C0284em f10428c;

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f10427b;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig
    public String toString() {
        return Application.s("\uf8eb") + this.a + Application.s("\uf8ec") + this.f10427b + Application.s("\uf8ed") + this.f10428c + '}';
    }
}
