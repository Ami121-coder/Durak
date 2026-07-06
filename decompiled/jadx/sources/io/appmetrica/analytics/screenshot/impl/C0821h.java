package io.appmetrica.analytics.screenshot.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.client.BundleToServiceConfigConverter;

/* renamed from: io.appmetrica.analytics.screenshot.impl.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0821h implements BundleToServiceConfigConverter {
    @Override // io.appmetrica.analytics.modulesapi.internal.client.BundleToServiceConfigConverter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final D fromBundle(Bundle bundle) {
        bundle.setClassLoader(D.class.getClassLoader());
        D d3 = (D) bundle.getParcelable(Application.s("ﾙ"));
        return d3 == null ? new D(new j0()) : d3;
    }
}
