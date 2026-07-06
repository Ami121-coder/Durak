package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.system.ActiveNetworkTypeProvider;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* renamed from: io.appmetrica.analytics.impl.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0390j implements ActiveNetworkTypeProvider {
    @Override // io.appmetrica.analytics.coreapi.internal.system.ActiveNetworkTypeProvider
    public final NetworkType getNetworkType(Context context) {
        Ce ce = Ge.a;
        return (NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService(Application.s("ﰛ")), Application.s("ﰜ"), Application.s("ﰝ"), NetworkType.UNDEFINED, new Fe());
    }
}
