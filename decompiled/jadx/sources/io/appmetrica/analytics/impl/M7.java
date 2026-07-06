package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public final class M7 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public DeferredDeeplinkListener f10355b;

    /* renamed from: c, reason: collision with root package name */
    public DeferredDeeplinkParametersListener f10356c;

    /* renamed from: d, reason: collision with root package name */
    public K7 f10357d;

    public M7(boolean z4) {
        this.a = z4;
    }

    public final void a() {
        K7 k7 = this.f10357d;
        if (k7 != null) {
            String str = k7.f10276b;
            if (str == null) {
                if (k7.f10277c != null) {
                    a(2);
                    return;
                } else {
                    a(3);
                    return;
                }
            }
            DeferredDeeplinkListener deferredDeeplinkListener = this.f10355b;
            if (deferredDeeplinkListener != null) {
                deferredDeeplinkListener.onDeeplinkLoaded(str);
                this.f10355b = null;
            }
            if (ko.a(this.f10357d.a)) {
                String str2 = this.f10357d.f10277c;
                DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f10356c;
                if (deferredDeeplinkParametersListener != null) {
                    deferredDeeplinkParametersListener.onError(DeferredDeeplinkParametersListener.Error.PARSE_ERROR, (String) WrapUtils.getOrDefault(str2, ""));
                    this.f10356c = null;
                    return;
                }
                return;
            }
            Map<String, String> map = this.f10357d.a;
            DeferredDeeplinkParametersListener deferredDeeplinkParametersListener2 = this.f10356c;
            if (deferredDeeplinkParametersListener2 != null) {
                deferredDeeplinkParametersListener2.onParametersLoaded(map);
                this.f10356c = null;
            }
        }
    }

    public final void a(int i4) {
        K7 k7 = this.f10357d;
        String str = k7 == null ? null : k7.f10277c;
        DeferredDeeplinkListener deferredDeeplinkListener = this.f10355b;
        if (deferredDeeplinkListener != null) {
            if (i4 == 0) {
                throw null;
            }
            int i5 = i4 - 1;
            deferredDeeplinkListener.onError(i5 != 0 ? i5 != 1 ? i5 != 2 ? DeferredDeeplinkListener.Error.UNKNOWN : DeferredDeeplinkListener.Error.NO_REFERRER : DeferredDeeplinkListener.Error.PARSE_ERROR : DeferredDeeplinkListener.Error.NOT_A_FIRST_LAUNCH, (String) WrapUtils.getOrDefault(str, ""));
            this.f10355b = null;
        }
        DeferredDeeplinkParametersListener deferredDeeplinkParametersListener = this.f10356c;
        if (deferredDeeplinkParametersListener != null) {
            if (i4 == 0) {
                throw null;
            }
            int i6 = i4 - 1;
            deferredDeeplinkParametersListener.onError(i6 != 0 ? i6 != 1 ? i6 != 2 ? DeferredDeeplinkParametersListener.Error.UNKNOWN : DeferredDeeplinkParametersListener.Error.NO_REFERRER : DeferredDeeplinkParametersListener.Error.PARSE_ERROR : DeferredDeeplinkParametersListener.Error.NOT_A_FIRST_LAUNCH, (String) WrapUtils.getOrDefault(str, ""));
            this.f10356c = null;
        }
    }
}
