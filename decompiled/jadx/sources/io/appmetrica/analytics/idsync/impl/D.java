package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* loaded from: classes4.dex */
public final class D {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9834b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9835c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9836d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9837e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f9838f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f9839g;

    public D(String str, boolean z4, String str2, boolean z5, int i4, byte[] bArr, Map map) {
        this.a = str;
        this.f9834b = z4;
        this.f9835c = str2;
        this.f9836d = z5;
        this.f9837e = i4;
        this.f9838f = bArr;
        this.f9839g = map;
    }

    public final String toString() {
        return Application.s("\uf668") + this.a + Application.s("\uf669") + this.f9834b + Application.s("\uf66a") + this.f9835c + Application.s("\uf66b") + this.f9836d + Application.s("\uf66c") + this.f9837e + Application.s("\uf66d") + this.f9838f + Application.s("\uf66e") + this.f9839g + ')';
    }
}
