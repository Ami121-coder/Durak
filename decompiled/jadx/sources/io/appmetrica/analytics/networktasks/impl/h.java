package io.appmetrica.analytics.networktasks.impl;

import a7.r;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.p;
import l7.l;

/* loaded from: classes4.dex */
public final class h implements Runnable {
    public final NetworkTask a;

    /* renamed from: b, reason: collision with root package name */
    public final InterruptionSafeThread f12360b;

    /* renamed from: c, reason: collision with root package name */
    public final f f12361c;

    public h(NetworkTask networkTask, InterruptionSafeThread interruptionSafeThread, f fVar) {
        this.a = networkTask;
        this.f12360b = interruptionSafeThread;
        this.f12361c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4;
        byte[] postData;
        ExponentialBackoffPolicy exponentialBackoffPolicy = this.a.getExponentialBackoffPolicy();
        boolean canBeExecuted = this.a.getConnectionExecutionPolicy().canBeExecuted();
        boolean canBeExecuted2 = this.a.getExponentialBackoffPolicy().canBeExecuted(this.a.getRetryPolicyConfig());
        if (!this.f12360b.isRunning() || !canBeExecuted || !canBeExecuted2) {
            this.a.onShouldNotExecute();
            return;
        }
        boolean onCreateNetworkTask = this.a.onCreateNetworkTask();
        Boolean bool = null;
        while (this.f12360b.isRunning() && onCreateNetworkTask && exponentialBackoffPolicy.canBeExecuted(this.a.getRetryPolicyConfig())) {
            f fVar = this.f12361c;
            NetworkTask networkTask = this.a;
            fVar.getClass();
            boolean z5 = false;
            if (networkTask.onPerformRequest()) {
                String url = networkTask.getUrl();
                if (url == null || TextUtils.isEmpty(kotlin.text.g.a1(url).toString())) {
                    StringBuilder sb = new StringBuilder(Application.s("ﻋ"));
                    sb.append(networkTask.description());
                    sb.append(Application.s("ﻌ"));
                    sb.append(url);
                    sb.append(Application.s("ﻍ"));
                    List<String> allHosts = networkTask.getUnderlyingTask().getFullUrlFormer().getAllHosts();
                    sb.append(allHosts != null ? allHosts.toString() : null);
                    networkTask.onRequestError(new IllegalArgumentException(sb.toString()));
                } else {
                    Request.Builder addHeader = new Request.Builder(url).addHeader(Application.s("ﻅ"), Application.s("ﻆ")).addHeader(Application.s("ﻇ"), networkTask.getUserAgent());
                    RequestDataHolder requestDataHolder = networkTask.getRequestDataHolder();
                    Iterator<T> it = requestDataHolder.getHeaders().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        addHeader.addHeader((String) entry.getKey(), r.j0((Iterable) entry.getValue(), Application.s("ﻈ"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null));
                    }
                    if (NetworkTask.Method.POST == requestDataHolder.getMethod() && (postData = requestDataHolder.getPostData()) != null) {
                        if (!(postData.length == 0)) {
                            addHeader.post(postData);
                            Long sendTimestamp = requestDataHolder.getSendTimestamp();
                            if (sendTimestamp != null) {
                                addHeader.addHeader(Application.s("ﻉ"), String.valueOf(TimeUnit.MILLISECONDS.toSeconds(sendTimestamp.longValue())));
                            }
                            Integer sendTimezoneSec = requestDataHolder.getSendTimezoneSec();
                            if (sendTimezoneSec != null) {
                                addHeader.addHeader(Application.s("ﻊ"), String.valueOf(sendTimezoneSec.intValue()));
                            }
                        }
                    }
                    NetworkClient.Builder builder = new NetworkClient.Builder();
                    int i4 = b.a;
                    Response execute = builder.withConnectTimeout(i4).withReadTimeout(i4).withSslSocketFactory(networkTask.getSslSocketFactory()).build().newCall(addHeader.build()).execute();
                    int code = execute.getCode();
                    ResponseDataHolder responseDataHolder = networkTask.getResponseDataHolder();
                    responseDataHolder.setResponseCode(code);
                    responseDataHolder.setResponseHeaders(CollectionUtils.convertMapKeysToLowerCase(execute.getHeaders()));
                    if (responseDataHolder.isValidResponse()) {
                        responseDataHolder.setResponseData(execute.getResponseData());
                    }
                    if (execute.isCompleted()) {
                        z4 = networkTask.onRequestComplete();
                        bool = Boolean.valueOf(z4);
                        if (!z4 && this.a.shouldTryNextHost()) {
                            z5 = true;
                        }
                        exponentialBackoffPolicy.onHostAttemptFinished(z4);
                        onCreateNetworkTask = z5;
                    } else {
                        networkTask.onRequestError(execute.getException());
                    }
                }
            } else {
                networkTask.onRequestError(null);
            }
            z4 = false;
            bool = Boolean.valueOf(z4);
            if (!z4) {
                z5 = true;
            }
            exponentialBackoffPolicy.onHostAttemptFinished(z4);
            onCreateNetworkTask = z5;
        }
        exponentialBackoffPolicy.onAllHostsAttemptsFinished(p.e(bool, Boolean.TRUE));
    }
}
