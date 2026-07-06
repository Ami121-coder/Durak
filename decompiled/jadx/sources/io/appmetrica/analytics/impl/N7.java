package io.appmetrica.analytics.impl;

import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* loaded from: classes4.dex */
public final class N7 {
    public final U a;

    /* renamed from: b, reason: collision with root package name */
    public final C0187b2 f10395b;

    public N7() {
        this(C0526oa.k().c(), C0526oa.k().d());
    }

    public N7(U u2, C0187b2 c0187b2) {
        this.a = u2;
        this.f10395b = c0187b2;
    }

    public final String a() {
        AdvertisingIdsHolder advertisingIdsHolder;
        byte[] bArr;
        U u2 = this.a;
        In in = new In(5, HttpStatus.SC_INTERNAL_SERVER_ERROR);
        synchronized (u2) {
            try {
                u2.a((Fi) in, true).get();
            } catch (InterruptedException | ExecutionException unused) {
            }
            advertisingIdsHolder = u2.f10628k;
        }
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        if (!yandex.isValid()) {
            String id = this.f10395b.getAppSetId().getId();
            if (id != null && id.length() != 0) {
                try {
                    UUID.fromString(id);
                    if (!kotlin.jvm.internal.p.e(id, Application.s("\uf8aa"))) {
                        return kotlin.text.g.J(id, Application.s("\uf8ab"), "", false, 4, (Object) null);
                    }
                } catch (Throwable unused2) {
                }
            }
            return kotlin.text.g.J(UUID.randomUUID().toString(), Application.s("\uf8ab"), "", false, 4, (Object) null).toLowerCase(Locale.US);
        }
        AdTrackingInfo adTrackingInfo = yandex.mAdTrackingInfo;
        kotlin.jvm.internal.p.f(adTrackingInfo);
        String str = adTrackingInfo.advId;
        kotlin.jvm.internal.p.f(str);
        try {
            bArr = MessageDigest.getInstance(Application.s("\uf8a9")).digest(str.getBytes(t7.a.b));
        } catch (NoSuchAlgorithmException unused3) {
            bArr = new byte[0];
        }
        return StringUtils.toHexString(bArr);
    }
}
