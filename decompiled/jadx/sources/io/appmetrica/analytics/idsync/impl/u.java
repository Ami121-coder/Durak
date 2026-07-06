package io.appmetrica.analytics.idsync.impl;

import com.badlogic.gdx.graphics.GL20;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.network.internal.NetworkClient;
import io.appmetrica.analytics.network.internal.Request;
import io.appmetrica.analytics.network.internal.Response;

/* loaded from: classes4.dex */
public final class u {
    public final ServiceContext a;

    public u(ServiceContext serviceContext) {
        this.a = serviceContext;
    }

    public final boolean a(String str, String str2) {
        try {
            Response execute = new NetworkClient.Builder().withSslSocketFactory(this.a.getNetworkContext().getSslSocketFactoryProvider().getSslSocketFactory()).withUseCaches(false).withInstanceFollowRedirects(true).withMaxResponseSize(GL20.GL_TEXTURE_MAG_FILTER).build().newCall(new Request.Builder(str).post(str2.getBytes(t7.a.b)).addHeader(Application.s("\uf692"), Application.s("\uf693")).build()).execute();
            if (!execute.isCompleted()) {
                return false;
            }
            if (execute.getCode() != 200) {
                int code = execute.getCode();
                if (400 > code || code >= 500) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
