package io.appmetrica.analytics;

import android.location.Location;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.C0340h0;
import io.appmetrica.analytics.impl.C0521o5;
import io.appmetrica.analytics.impl.Dn;
import io.appmetrica.analytics.impl.H3;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public class AppMetricaConfig {
    public final Map<String, Object> additionalConfig;
    public final Boolean advIdentifiersTracking;
    public final Boolean anrMonitoring;
    public final Integer anrMonitoringTimeout;
    public final String apiKey;
    public final Integer appBuildNumber;
    public final Map<String, String> appEnvironment;
    public final Boolean appOpenTrackingEnabled;
    public final String appVersion;
    public final Boolean crashReporting;
    public final ICrashTransformer crashTransformer;
    public final List<String> customHosts;
    public final Boolean dataSendingEnabled;
    public final String deviceType;
    public final Integer dispatchPeriodSeconds;
    public final Map<String, String> errorEnvironment;
    public final Boolean firstActivationAsUpdate;
    public final Location location;
    public final Boolean locationTracking;
    public final Boolean logs;
    public final Integer maxReportsCount;
    public final Integer maxReportsInDatabaseCount;
    public final Boolean nativeCrashReporting;
    public final PreloadInfo preloadInfo;
    public final Boolean revenueAutoTrackingEnabled;
    public final Integer sessionTimeout;
    public final Boolean sessionsAutoTrackingEnabled;
    public final String userProfileID;

    /* loaded from: classes4.dex */
    public static class Builder {
        private static final Dn D = new Dn(new C0340h0());
        private Integer A;
        private List B;
        private final HashMap C;
        private final C0521o5 a;

        /* renamed from: b, reason: collision with root package name */
        private final String f9493b;

        /* renamed from: c, reason: collision with root package name */
        private String f9494c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f9495d;

        /* renamed from: e, reason: collision with root package name */
        private Boolean f9496e;

        /* renamed from: f, reason: collision with root package name */
        private Boolean f9497f;

        /* renamed from: g, reason: collision with root package name */
        private Location f9498g;

        /* renamed from: h, reason: collision with root package name */
        private Boolean f9499h;

        /* renamed from: i, reason: collision with root package name */
        private Boolean f9500i;

        /* renamed from: j, reason: collision with root package name */
        private Boolean f9501j;

        /* renamed from: k, reason: collision with root package name */
        private PreloadInfo f9502k;

        /* renamed from: l, reason: collision with root package name */
        private Boolean f9503l;

        /* renamed from: m, reason: collision with root package name */
        private Boolean f9504m;

        /* renamed from: n, reason: collision with root package name */
        private Integer f9505n;

        /* renamed from: o, reason: collision with root package name */
        private final LinkedHashMap f9506o;

        /* renamed from: p, reason: collision with root package name */
        private String f9507p;

        /* renamed from: q, reason: collision with root package name */
        private Boolean f9508q;

        /* renamed from: r, reason: collision with root package name */
        private Boolean f9509r;

        /* renamed from: s, reason: collision with root package name */
        private Boolean f9510s;

        /* renamed from: t, reason: collision with root package name */
        private String f9511t;

        /* renamed from: u, reason: collision with root package name */
        private Integer f9512u;

        /* renamed from: v, reason: collision with root package name */
        private Integer f9513v;

        /* renamed from: w, reason: collision with root package name */
        private Integer f9514w;

        /* renamed from: x, reason: collision with root package name */
        private final LinkedHashMap f9515x;

        /* renamed from: y, reason: collision with root package name */
        private ICrashTransformer f9516y;

        /* renamed from: z, reason: collision with root package name */
        private Boolean f9517z;

        private Builder(String str) {
            this.f9506o = new LinkedHashMap();
            this.f9515x = new LinkedHashMap();
            this.C = new HashMap();
            D.a(str);
            this.a = new C0521o5(str);
            this.f9493b = str;
        }

        /* synthetic */ Builder(String str, int i4) {
            this(str);
        }

        public AppMetricaConfig build() {
            return new AppMetricaConfig(this, 0);
        }

        public Builder handleFirstActivationAsUpdate(boolean z4) {
            this.f9503l = Boolean.valueOf(z4);
            return this;
        }

        public Builder withAdditionalConfig(String str, Object obj) {
            this.C.put(str, obj);
            return this;
        }

        public Builder withAdvIdentifiersTracking(boolean z4) {
            this.f9500i = Boolean.valueOf(z4);
            return this;
        }

        public Builder withAnrMonitoring(boolean z4) {
            this.f9517z = Boolean.valueOf(z4);
            return this;
        }

        public Builder withAnrMonitoringTimeout(int i4) {
            this.A = Integer.valueOf(i4);
            return this;
        }

        public Builder withAppBuildNumber(int i4) {
            if (i4 < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, Application.s("\uf44a"), Application.s("\uf449")));
            }
            this.f9512u = Integer.valueOf(i4);
            return this;
        }

        public Builder withAppEnvironmentValue(String str, String str2) {
            this.f9515x.put(str, str2);
            return this;
        }

        public Builder withAppOpenTrackingEnabled(boolean z4) {
            this.f9510s = Boolean.valueOf(z4);
            return this;
        }

        public Builder withAppVersion(String str) {
            this.f9494c = str;
            return this;
        }

        public Builder withCrashReporting(boolean z4) {
            this.f9496e = Boolean.valueOf(z4);
            return this;
        }

        public Builder withCrashTransformer(ICrashTransformer iCrashTransformer) {
            this.f9516y = iCrashTransformer;
            return this;
        }

        public Builder withCustomHosts(List<String> list) {
            this.B = CollectionUtils.unmodifiableListCopy(list);
            return this;
        }

        public Builder withDataSendingEnabled(boolean z4) {
            this.f9504m = Boolean.valueOf(z4);
            return this;
        }

        public Builder withDeviceType(String str) {
            this.f9511t = str;
            if (!PredefinedDeviceTypes.ALL_VALUES.contains(str)) {
                PublicLogger.getAnonymousInstance().info(Application.s("\uf44b"), str);
            }
            return this;
        }

        public Builder withDispatchPeriodSeconds(int i4) {
            this.f9513v = Integer.valueOf(i4);
            return this;
        }

        public Builder withErrorEnvironmentValue(String str, String str2) {
            this.f9506o.put(str, str2);
            return this;
        }

        public Builder withLocation(Location location) {
            this.f9498g = location;
            return this;
        }

        public Builder withLocationTracking(boolean z4) {
            this.f9499h = Boolean.valueOf(z4);
            return this;
        }

        public Builder withLogs() {
            this.f9501j = Boolean.TRUE;
            return this;
        }

        public Builder withMaxReportsCount(int i4) {
            this.f9514w = Integer.valueOf(i4);
            return this;
        }

        public Builder withMaxReportsInDatabaseCount(int i4) {
            this.f9505n = Integer.valueOf(this.a.a(i4));
            return this;
        }

        public Builder withNativeCrashReporting(boolean z4) {
            this.f9497f = Boolean.valueOf(z4);
            return this;
        }

        public Builder withPreloadInfo(PreloadInfo preloadInfo) {
            this.f9502k = preloadInfo;
            return this;
        }

        public Builder withRevenueAutoTrackingEnabled(boolean z4) {
            this.f9508q = Boolean.valueOf(z4);
            return this;
        }

        public Builder withSessionTimeout(int i4) {
            this.f9495d = Integer.valueOf(i4);
            return this;
        }

        public Builder withSessionsAutoTrackingEnabled(boolean z4) {
            this.f9509r = Boolean.valueOf(z4);
            return this;
        }

        public Builder withUserProfileID(String str) {
            this.f9507p = str;
            return this;
        }
    }

    private AppMetricaConfig(Builder builder) {
        this.apiKey = builder.f9493b;
        this.appVersion = builder.f9494c;
        this.sessionTimeout = builder.f9495d;
        this.crashReporting = builder.f9496e;
        this.nativeCrashReporting = builder.f9497f;
        this.location = builder.f9498g;
        this.locationTracking = builder.f9499h;
        this.advIdentifiersTracking = builder.f9500i;
        this.logs = builder.f9501j;
        this.preloadInfo = builder.f9502k;
        this.firstActivationAsUpdate = builder.f9503l;
        this.dataSendingEnabled = builder.f9504m;
        this.maxReportsInDatabaseCount = builder.f9505n;
        this.errorEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f9506o);
        this.userProfileID = builder.f9507p;
        this.revenueAutoTrackingEnabled = builder.f9508q;
        this.sessionsAutoTrackingEnabled = builder.f9509r;
        this.appOpenTrackingEnabled = builder.f9510s;
        this.deviceType = builder.f9511t;
        this.appBuildNumber = builder.f9512u;
        this.dispatchPeriodSeconds = builder.f9513v;
        this.maxReportsCount = builder.f9514w;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f9515x);
        this.crashTransformer = builder.f9516y;
        this.anrMonitoring = builder.f9517z;
        this.anrMonitoringTimeout = builder.A;
        this.customHosts = builder.B;
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.C);
    }

    /* synthetic */ AppMetricaConfig(Builder builder, int i4) {
        this(builder);
    }

    protected AppMetricaConfig(AppMetricaConfig appMetricaConfig) {
        this.apiKey = appMetricaConfig.apiKey;
        this.appVersion = appMetricaConfig.appVersion;
        this.sessionTimeout = appMetricaConfig.sessionTimeout;
        this.crashReporting = appMetricaConfig.crashReporting;
        this.nativeCrashReporting = appMetricaConfig.nativeCrashReporting;
        this.location = appMetricaConfig.location;
        this.locationTracking = appMetricaConfig.locationTracking;
        this.advIdentifiersTracking = appMetricaConfig.advIdentifiersTracking;
        this.logs = appMetricaConfig.logs;
        this.preloadInfo = appMetricaConfig.preloadInfo;
        this.firstActivationAsUpdate = appMetricaConfig.firstActivationAsUpdate;
        this.dataSendingEnabled = appMetricaConfig.dataSendingEnabled;
        this.maxReportsInDatabaseCount = appMetricaConfig.maxReportsInDatabaseCount;
        this.errorEnvironment = appMetricaConfig.errorEnvironment;
        this.userProfileID = appMetricaConfig.userProfileID;
        this.revenueAutoTrackingEnabled = appMetricaConfig.revenueAutoTrackingEnabled;
        this.sessionsAutoTrackingEnabled = appMetricaConfig.sessionsAutoTrackingEnabled;
        this.appOpenTrackingEnabled = appMetricaConfig.appOpenTrackingEnabled;
        this.deviceType = appMetricaConfig.deviceType;
        this.appBuildNumber = appMetricaConfig.appBuildNumber;
        this.dispatchPeriodSeconds = appMetricaConfig.dispatchPeriodSeconds;
        this.maxReportsCount = appMetricaConfig.maxReportsCount;
        this.appEnvironment = appMetricaConfig.appEnvironment;
        this.crashTransformer = appMetricaConfig.crashTransformer;
        this.anrMonitoring = appMetricaConfig.anrMonitoring;
        this.anrMonitoringTimeout = appMetricaConfig.anrMonitoringTimeout;
        this.customHosts = appMetricaConfig.customHosts;
        this.additionalConfig = appMetricaConfig.additionalConfig;
    }

    public static AppMetricaConfig fromJson(String str) {
        Builder a = new H3().a(str);
        if (a == null) {
            return null;
        }
        return a.build();
    }

    public static Builder newConfigBuilder(String str) {
        return new Builder(str, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0169 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:3:0x0005, B:11:0x0074, B:14:0x00ca, B:17:0x014c, B:19:0x0169, B:22:0x017b, B:23:0x0176, B:24:0x017e, B:28:0x0147, B:29:0x00c5), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0147 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:3:0x0005, B:11:0x0074, B:14:0x00ca, B:17:0x014c, B:19:0x0169, B:22:0x017b, B:23:0x0176, B:24:0x017e, B:28:0x0147, B:29:0x00c5), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5 A[Catch: all -> 0x0191, TryCatch #0 {all -> 0x0191, blocks: (B:3:0x0005, B:11:0x0074, B:14:0x00ca, B:17:0x014c, B:19:0x0169, B:22:0x017b, B:23:0x0176, B:24:0x017e, B:28:0x0147, B:29:0x00c5), top: B:2:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toJson() {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.AppMetricaConfig.toJson():java.lang.String");
    }
}
