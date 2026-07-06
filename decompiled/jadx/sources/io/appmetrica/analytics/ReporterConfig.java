package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.C0340h0;
import io.appmetrica.analytics.impl.C0521o5;
import io.appmetrica.analytics.impl.Dn;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class ReporterConfig {
    public final Map<String, Object> additionalConfig;
    public final String apiKey;
    public final Map<String, String> appEnvironment;
    public final Boolean dataSendingEnabled;
    public final Integer dispatchPeriodSeconds;
    public final Boolean logs;
    public final Integer maxReportsCount;
    public final Integer maxReportsInDatabaseCount;
    public final Integer sessionTimeout;
    public final String userProfileID;

    /* loaded from: classes4.dex */
    public static class Builder {

        /* renamed from: l, reason: collision with root package name */
        private static final Dn f9536l = new Dn(new C0340h0());
        private final C0521o5 a;

        /* renamed from: b, reason: collision with root package name */
        private final String f9537b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f9538c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f9539d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f9540e;

        /* renamed from: f, reason: collision with root package name */
        private Integer f9541f;

        /* renamed from: g, reason: collision with root package name */
        private String f9542g;

        /* renamed from: h, reason: collision with root package name */
        private Integer f9543h;

        /* renamed from: i, reason: collision with root package name */
        private Integer f9544i;

        /* renamed from: j, reason: collision with root package name */
        private final HashMap f9545j;

        /* renamed from: k, reason: collision with root package name */
        private final HashMap f9546k;

        private Builder(String str) {
            this.f9545j = new HashMap();
            this.f9546k = new HashMap();
            f9536l.a(str);
            this.a = new C0521o5(str);
            this.f9537b = str;
        }

        /* synthetic */ Builder(String str, int i4) {
            this(str);
        }

        public ReporterConfig build() {
            return new ReporterConfig(this, 0);
        }

        public Builder withAdditionalConfig(String str, Object obj) {
            this.f9546k.put(str, obj);
            return this;
        }

        public Builder withAppEnvironmentValue(String str, String str2) {
            this.f9545j.put(str, str2);
            return this;
        }

        public Builder withDataSendingEnabled(boolean z4) {
            this.f9540e = Boolean.valueOf(z4);
            return this;
        }

        public Builder withDispatchPeriodSeconds(int i4) {
            this.f9543h = Integer.valueOf(i4);
            return this;
        }

        public Builder withLogs() {
            this.f9539d = Boolean.TRUE;
            return this;
        }

        public Builder withMaxReportsCount(int i4) {
            this.f9544i = Integer.valueOf(i4);
            return this;
        }

        public Builder withMaxReportsInDatabaseCount(int i4) {
            this.f9541f = Integer.valueOf(this.a.a(i4));
            return this;
        }

        public Builder withSessionTimeout(int i4) {
            this.f9538c = Integer.valueOf(i4);
            return this;
        }

        public Builder withUserProfileID(String str) {
            this.f9542g = str;
            return this;
        }
    }

    private ReporterConfig(Builder builder) {
        this.apiKey = builder.f9537b;
        this.sessionTimeout = builder.f9538c;
        this.logs = builder.f9539d;
        this.dataSendingEnabled = builder.f9540e;
        this.maxReportsInDatabaseCount = builder.f9541f;
        this.userProfileID = builder.f9542g;
        this.dispatchPeriodSeconds = builder.f9543h;
        this.maxReportsCount = builder.f9544i;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f9545j);
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f9546k);
    }

    /* synthetic */ ReporterConfig(Builder builder, int i4) {
        this(builder);
    }

    public static Builder newConfigBuilder(String str) {
        return new Builder(str, 0);
    }
}
