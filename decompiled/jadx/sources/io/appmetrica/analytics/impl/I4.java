package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class I4 implements Y6 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10187b;

    public I4(R4 r4) {
        this.a = String.format(Application.s("\uf7b0"), Arrays.copyOf(new Object[]{r4.d() ? Application.s("\uf7af") : r4.b()}, 1));
        this.f10187b = Application.s("\uf7b1") + r4;
    }

    @Override // io.appmetrica.analytics.impl.Y6
    public final String a() {
        return this.f10187b;
    }

    @Override // io.appmetrica.analytics.impl.Y6
    public final String b() {
        return this.a;
    }
}
