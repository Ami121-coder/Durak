package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: io.appmetrica.analytics.impl.xm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0762xm implements UnderlyingNetworkTask {
    public final C0812zm a;

    /* renamed from: b, reason: collision with root package name */
    public C0233cm f12185b;

    /* renamed from: c, reason: collision with root package name */
    public Il f12186c;

    /* renamed from: d, reason: collision with root package name */
    public final RequestDataHolder f12187d;

    /* renamed from: e, reason: collision with root package name */
    public final ConfigProvider f12188e;

    /* renamed from: f, reason: collision with root package name */
    public final ResponseDataHolder f12189f;

    /* renamed from: g, reason: collision with root package name */
    public final FullUrlFormer f12190g;

    /* renamed from: h, reason: collision with root package name */
    public final Ql f12191h;

    public C0762xm(C0812zm c0812zm, Ql ql, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider configProvider) {
        this.a = c0812zm;
        this.f12191h = ql;
        this.f12187d = requestDataHolder;
        this.f12189f = responseDataHolder;
        this.f12188e = configProvider;
        this.f12190g = fullUrlFormer;
        fullUrlFormer.setHosts(((C0181am) configProvider.getConfig()).k());
    }

    public C0762xm(C0812zm c0812zm, FullUrlFormer<C0181am> fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, ConfigProvider<C0181am> configProvider) {
        this(c0812zm, new Ql(), fullUrlFormer, requestDataHolder, responseDataHolder, configProvider);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final String description() {
        return Application.s("\ufdd8") + this.a.a.f9945f.toString();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f12190g;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RequestDataHolder getRequestDataHolder() {
        return this.f12187d;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f12189f;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C0181am) this.f12188e.getConfig()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final SSLSocketFactory getSslSocketFactory() {
        ((C0811zl) C0526oa.I.z()).getClass();
        return null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onCreateTask() {
        this.f12187d.setHeader(Application.s("\ufdda"), Application.s("\ufdd9"));
        return this.a.g();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z4) {
        if (z4) {
            return;
        }
        this.f12186c = Il.f10201d;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        C0233cm handle = this.f12191h.handle(this.f12189f);
        this.f12185b = handle;
        return handle != null;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(Throwable th) {
        this.f12186c = Il.f10200c;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
        this.f12186c = Il.f10200c;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        if (this.f12185b == null || this.f12189f.getResponseHeaders() == null) {
            return;
        }
        this.a.a(this.f12185b, (C0181am) this.f12188e.getConfig(), this.f12189f.getResponseHeaders());
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
        if (this.f12186c == null) {
            this.f12186c = Il.f10199b;
        }
        this.a.a(this.f12186c);
    }
}
