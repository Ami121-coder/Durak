package io.appmetrica.analytics.idsync.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.idsync.internal.model.Preconditions;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class n {
    public final ServiceContext a;

    /* renamed from: b, reason: collision with root package name */
    public final G f9887b;

    /* renamed from: c, reason: collision with root package name */
    public SdkIdentifiers f9888c;

    /* renamed from: d, reason: collision with root package name */
    public final SystemTimeProvider f9889d = new SystemTimeProvider();

    /* renamed from: e, reason: collision with root package name */
    public final o f9890e;

    /* renamed from: f, reason: collision with root package name */
    public final x f9891f;

    /* renamed from: g, reason: collision with root package name */
    public final q f9892g;

    public n(ServiceContext serviceContext, G g4, SdkIdentifiers sdkIdentifiers) {
        this.a = serviceContext;
        this.f9887b = g4;
        this.f9888c = sdkIdentifiers;
        this.f9890e = new o(serviceContext.getNetworkContext().getSslSocketFactoryProvider(), this);
        this.f9891f = new x(serviceContext);
        this.f9892g = new q(serviceContext);
    }

    public static final void a(D d3, n nVar, RequestConfig requestConfig) {
        if (d3.f9834b) {
            G g4 = nVar.f9887b;
            String str = d3.a;
            g4.f9847d.put(str, new E(str, nVar.f9889d.currentTimeMillis(), d3.f9836d ? 2 : 4));
            g4.a.putString(g4.f9846c, g4.f9845b.fromModel(a7.r.E0(g4.f9847d.values())));
            q qVar = nVar.f9892g;
            SdkIdentifiers sdkIdentifiers = nVar.f9888c;
            qVar.a.getClass();
            String a = v.a(d3);
            t tVar = qVar.f9895b;
            tVar.getClass();
            ArrayList arrayList = new ArrayList();
            if (requestConfig.getReportEventEnabled()) {
                arrayList.add(new p(tVar.a));
            }
            String reportUrl = requestConfig.getReportUrl();
            if (reportUrl != null && !kotlin.text.g.f0(reportUrl)) {
                arrayList.add(new r(tVar.a, requestConfig.getReportUrl()));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).a(a, sdkIdentifiers);
            }
        }
    }

    public static final void a(n nVar, RequestConfig requestConfig) {
        x xVar = nVar.f9891f;
        Preconditions preconditions = requestConfig.getPreconditions();
        xVar.getClass();
        if ((w.a[preconditions.getNetworkType().ordinal()] == 1 ? new C0152b(xVar.a) : new C0151a()).a()) {
            o oVar = nVar.f9890e;
            oVar.getClass();
            Request.Builder builder = new Request.Builder(requestConfig.getUrl());
            for (Map.Entry<String, List<String>> entry : requestConfig.getHeaders().entrySet()) {
                builder.addHeader(entry.getKey(), a7.r.j0(entry.getValue(), Application.s("\uf68a"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l7.l) null, 62, (Object) null));
            }
            Response execute = new NetworkClient.Builder().withSslSocketFactory(oVar.a.getSslSocketFactory()).withUseCaches(false).withInstanceFollowRedirects(true).withMaxResponseSize(102400).build().newCall(builder.build()).execute();
            oVar.f9893b.a(new D(requestConfig.getType(), execute.isCompleted(), execute.getUrl(), requestConfig.getValidResponseCodes().contains(Integer.valueOf(execute.getCode())), execute.getCode(), !(execute.getResponseData().length == 0) ? execute.getResponseData() : execute.getErrorData(), execute.getHeaders()), requestConfig);
        }
    }

    public final SdkIdentifiers a() {
        return this.f9888c;
    }

    public final void a(SdkIdentifiers sdkIdentifiers) {
        this.f9888c = sdkIdentifiers;
    }

    public final void a(D d3, RequestConfig requestConfig) {
        this.a.getExecutorProvider().getModuleExecutor().execute(new v6.b(d3, this, requestConfig));
    }

    public final void a(RequestConfig requestConfig) {
        if (TextUtils.isEmpty(requestConfig.getType()) || TextUtils.isEmpty(requestConfig.getUrl()) || requestConfig.getValidResponseCodes().isEmpty()) {
            return;
        }
        E e4 = (E) this.f9887b.f9847d.get(requestConfig.getType());
        if (e4 != null) {
            long currentTimeMillis = this.f9889d.currentTimeMillis();
            int a = A.a(e4.f9841c);
            if (currentTimeMillis - e4.f9840b < (a != 1 ? a != 3 ? 0L : requestConfig.getResendIntervalForInvalidResponse() : requestConfig.getResendIntervalForValidResponse())) {
                return;
            }
        }
        this.a.getExecutorProvider().getSupportIOExecutor().execute(new v6.a(this, requestConfig));
    }
}
