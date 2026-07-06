package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.EnumSet;

/* renamed from: io.appmetrica.analytics.impl.q5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0571q5 implements IExecutionPolicy {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final C0390j f11858b = C0526oa.k().b();

    /* renamed from: c, reason: collision with root package name */
    public final EnumSet f11859c = EnumSet.of(NetworkType.OFFLINE);

    /* renamed from: d, reason: collision with root package name */
    public final String f11860d = Application.s("ﳧ");

    public C0571q5(Context context) {
        this.a = context;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy
    public final boolean canBeExecuted() {
        C0390j c0390j = this.f11858b;
        Context context = this.a;
        c0390j.getClass();
        Ce ce = Ge.a;
        return !this.f11859c.contains((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService(Application.s("ﳨ")), Application.s("ﳩ"), Application.s("ﳪ"), NetworkType.UNDEFINED, new Fe()));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy
    public final String description() {
        return this.f11860d;
    }
}
