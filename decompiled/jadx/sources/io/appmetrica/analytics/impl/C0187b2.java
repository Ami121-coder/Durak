package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetId;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdScope;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.b2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0187b2 implements AppSetIdProvider {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final IAppSetIdRetriever f10958b;

    /* renamed from: c, reason: collision with root package name */
    public volatile AppSetId f10959c;

    /* renamed from: d, reason: collision with root package name */
    public CountDownLatch f10960d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10961e;

    /* renamed from: f, reason: collision with root package name */
    public final C0161a2 f10962f;

    public C0187b2(Context context) {
        this(context, AbstractC0213c2.a());
    }

    public C0187b2(Context context, IAppSetIdRetriever iAppSetIdRetriever) {
        this.a = context;
        this.f10958b = iAppSetIdRetriever;
        this.f10960d = new CountDownLatch(1);
        this.f10961e = 20L;
        this.f10962f = new C0161a2(this);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.AppSetIdProvider
    public final synchronized AppSetId getAppSetId() {
        AppSetId appSetId;
        if (this.f10959c == null) {
            try {
                this.f10960d = new CountDownLatch(1);
                this.f10958b.retrieveAppSetId(this.a, this.f10962f);
                this.f10960d.await(this.f10961e, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        appSetId = this.f10959c;
        if (appSetId == null) {
            appSetId = new AppSetId(null, AppSetIdScope.UNKNOWN);
            this.f10959c = appSetId;
        }
        return appSetId;
    }
}
