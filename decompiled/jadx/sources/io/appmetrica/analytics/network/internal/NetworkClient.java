package io.appmetrica.analytics.network.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.network.impl.c;
import io.appmetrica.analytics.network.impl.d;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes4.dex */
public class NetworkClient {
    private final Integer a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f12337b;

    /* renamed from: c, reason: collision with root package name */
    private final SSLSocketFactory f12338c;

    /* renamed from: d, reason: collision with root package name */
    private final Boolean f12339d;

    /* renamed from: e, reason: collision with root package name */
    private final Boolean f12340e;

    /* renamed from: f, reason: collision with root package name */
    private final int f12341f;

    /* loaded from: classes4.dex */
    public static class Builder {
        private Integer a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f12342b;

        /* renamed from: c, reason: collision with root package name */
        private SSLSocketFactory f12343c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f12344d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f12345e;

        /* renamed from: f, reason: collision with root package name */
        private Integer f12346f;

        public NetworkClient build() {
            return new NetworkClient(this.a, this.f12342b, this.f12343c, this.f12344d, this.f12345e, this.f12346f, 0);
        }

        public Builder withConnectTimeout(int i4) {
            this.a = Integer.valueOf(i4);
            return this;
        }

        public Builder withInstanceFollowRedirects(boolean z4) {
            this.f12345e = Boolean.valueOf(z4);
            return this;
        }

        public Builder withMaxResponseSize(int i4) {
            this.f12346f = Integer.valueOf(i4);
            return this;
        }

        public Builder withReadTimeout(int i4) {
            this.f12342b = Integer.valueOf(i4);
            return this;
        }

        public Builder withSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            this.f12343c = sSLSocketFactory;
            return this;
        }

        public Builder withUseCaches(boolean z4) {
            this.f12344d = Boolean.valueOf(z4);
            return this;
        }
    }

    private NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3) {
        this.a = num;
        this.f12337b = num2;
        this.f12338c = sSLSocketFactory;
        this.f12339d = bool;
        this.f12340e = bool2;
        this.f12341f = num3 == null ? Integer.MAX_VALUE : num3.intValue();
    }

    /* synthetic */ NetworkClient(Integer num, Integer num2, SSLSocketFactory sSLSocketFactory, Boolean bool, Boolean bool2, Integer num3, int i4) {
        this(num, num2, sSLSocketFactory, bool, bool2, num3);
    }

    public Integer getConnectTimeout() {
        return this.a;
    }

    public Boolean getInstanceFollowRedirects() {
        return this.f12340e;
    }

    public int getMaxResponseSize() {
        return this.f12341f;
    }

    public Integer getReadTimeout() {
        return this.f12337b;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f12338c;
    }

    public Boolean getUseCaches() {
        return this.f12339d;
    }

    public Call newCall(Request request) {
        return new c(this, request, new d());
    }

    public String toString() {
        return Application.s("ﺪ") + this.a + Application.s("ﺫ") + this.f12337b + Application.s("ﺬ") + this.f12338c + Application.s("ﺭ") + this.f12339d + Application.s("ﺮ") + this.f12340e + Application.s("ﺯ") + this.f12341f + '}';
    }
}
