package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes4.dex */
public final class U implements Ba {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final ICommonExecutor f10619b;

    /* renamed from: i, reason: collision with root package name */
    public FutureTask f10626i;

    /* renamed from: j, reason: collision with root package name */
    public final J f10627j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10630m;

    /* renamed from: c, reason: collision with root package name */
    public final String f10620c = Application.s("尿");

    /* renamed from: d, reason: collision with root package name */
    public final String f10621d = Application.s("料");

    /* renamed from: e, reason: collision with root package name */
    public final String f10622e = Application.s("樂");

    /* renamed from: f, reason: collision with root package name */
    public final N f10623f = new N(new C0781yg(Application.s("燎")));

    /* renamed from: g, reason: collision with root package name */
    public final N f10624g = new N(new C0781yg(Application.s("療")));

    /* renamed from: h, reason: collision with root package name */
    public final N f10625h = new N(new C0781yg(Application.s("蓼")));

    /* renamed from: k, reason: collision with root package name */
    public volatile AdvertisingIdsHolder f10628k = new AdvertisingIdsHolder();

    /* renamed from: l, reason: collision with root package name */
    public G f10629l = new G(4, 4, 4);

    public U(Context context, ICommonExecutor iCommonExecutor, C0284em c0284em) {
        this.a = context;
        this.f10619b = iCommonExecutor;
        this.f10627j = new J(c0284em);
    }

    public static final Void a(boolean z4, G g4, U u2, Fi fi) {
        if (!z4 && kotlin.jvm.internal.p.e(g4, u2.f10629l)) {
            return null;
        }
        AdvertisingIdsHolder advertisingIdsHolder = u2.f10628k;
        AdTrackingInfoResult a = u2.a(g4.a, new Q(u2));
        AdTrackingInfoResult google = advertisingIdsHolder.getGoogle();
        IdentifierStatus identifierStatus = a.mStatus;
        IdentifierStatus identifierStatus2 = IdentifierStatus.UNKNOWN;
        if (identifierStatus == identifierStatus2) {
            a = new AdTrackingInfoResult(google.mAdTrackingInfo, identifierStatus, a.mErrorExplanation);
        }
        AdTrackingInfoResult a3 = u2.a(g4.f10139b, new S(u2));
        AdTrackingInfoResult huawei = advertisingIdsHolder.getHuawei();
        IdentifierStatus identifierStatus3 = a3.mStatus;
        if (identifierStatus3 == identifierStatus2) {
            a3 = new AdTrackingInfoResult(huawei.mAdTrackingInfo, identifierStatus3, a3.mErrorExplanation);
        }
        AdTrackingInfoResult a5 = u2.a(g4.f10140c, new T(u2, fi));
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        IdentifierStatus identifierStatus4 = a5.mStatus;
        if (identifierStatus4 == identifierStatus2) {
            a5 = new AdTrackingInfoResult(yandex.mAdTrackingInfo, identifierStatus4, a5.mErrorExplanation);
        }
        u2.f10628k = new AdvertisingIdsHolder(a, a3, a5);
        return null;
    }

    public static final Void e(U u2) {
        u2.f10628k = new AdvertisingIdsHolder(u2.a(u2.f10629l.a, new Q(u2)), u2.a(u2.f10629l.f10139b, new S(u2)), u2.a(u2.f10629l.f10140c, new T(u2, new Xd())));
        return null;
    }

    public final AdTrackingInfoResult a(int i4, l7.a aVar) {
        if (i4 == 0) {
            throw null;
        }
        int i5 = i4 - 1;
        if (i5 == 0) {
            return (AdTrackingInfoResult) aVar.invoke();
        }
        if (i5 == 1) {
            return new AdTrackingInfoResult(null, IdentifierStatus.FORBIDDEN_BY_CLIENT_CONFIG, this.f10620c);
        }
        if (i5 == 2) {
            return new AdTrackingInfoResult(null, IdentifierStatus.FEATURE_DISABLED, this.f10621d);
        }
        if (i5 == 3) {
            return new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, this.f10622e);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized AdvertisingIdsHolder a() {
        return a(new Xd());
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized AdvertisingIdsHolder a(Fi fi) {
        try {
            a(fi, true).get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f10628k;
    }

    public final FutureTask a(final Fi fi, final boolean z4) {
        final G a = this.f10627j.a();
        FutureTask futureTask = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.up
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return U.a(z4, a, this, fi);
            }
        });
        this.f10626i = futureTask;
        this.f10619b.execute(futureTask);
        FutureTask futureTask2 = this.f10626i;
        if (futureTask2 != null) {
            return futureTask2;
        }
        kotlin.jvm.internal.p.w(Application.s("遼"));
        return null;
    }

    @Override // io.appmetrica.analytics.impl.Ba, io.appmetrica.analytics.impl.InterfaceC0413jm
    public final synchronized void a(C0284em c0284em) {
        this.f10627j.a(c0284em);
        a((Fi) new Xd(), false);
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized void b(boolean z4) {
        this.f10630m = true;
        this.f10627j.f10205b.update(z4);
        a((Fi) new Xd(), false);
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized void c(boolean z4) {
        if (!this.f10630m) {
            b(z4);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized AdvertisingIdsHolder getIdentifiers() {
        FutureTask futureTask = this.f10626i;
        if (futureTask == null) {
            kotlin.jvm.internal.p.w(Application.s("遼"));
            futureTask = null;
        }
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f10628k;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter
    public final synchronized AdvertisingIdsHolder getIdentifiers(Context context) {
        return getIdentifiers();
    }

    @Override // io.appmetrica.analytics.impl.Ba
    public final synchronized void init() {
        if (this.f10626i == null) {
            this.f10629l = this.f10627j.a();
            FutureTask futureTask = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.vp
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return U.e(U.this);
                }
            });
            this.f10626i = futureTask;
            this.f10619b.execute(futureTask);
        }
    }
}
