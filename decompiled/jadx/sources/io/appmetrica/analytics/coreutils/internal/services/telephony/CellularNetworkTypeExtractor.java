package io.appmetrica.analytics.coreutils.internal.services.telephony;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.google.android.play.core.common.Application;
import com.ironsource.fj;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class CellularNetworkTypeExtractor {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final FunctionWithThrowable f9793b;
    public static final String UNKNOWN_NETWORK_TYPE_VALUE = Application.s("\uf606");
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    @DoNotInline
    @TargetApi(24)
    /* loaded from: classes4.dex */
    public static final class a implements FunctionWithThrowable<TelephonyManager, Integer> {
        @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(TelephonyManager telephonyManager) {
            return Integer.valueOf(fj.a(telephonyManager));
        }
    }

    @DoNotInline
    /* loaded from: classes4.dex */
    public static final class b implements FunctionWithThrowable<TelephonyManager, Integer> {
        @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(TelephonyManager telephonyManager) {
            return Integer.valueOf(telephonyManager.getNetworkType());
        }
    }

    public CellularNetworkTypeExtractor(Context context) {
        this.a = context;
        this.f9793b = AndroidUtils.isApiAchieved(24) ? new a() : new b();
    }

    public final Context getContext() {
        return this.a;
    }

    public final String getNetworkType() {
        Context context = this.a;
        FunctionWithThrowable functionWithThrowable = this.f9793b;
        return CellularNetworkTypeConverter.convert((Integer) SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("\uf609"), Application.s("\uf607"), Application.s("\uf608"), functionWithThrowable));
    }
}
