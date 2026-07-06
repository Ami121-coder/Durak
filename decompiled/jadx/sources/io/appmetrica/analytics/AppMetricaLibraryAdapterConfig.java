package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class AppMetricaLibraryAdapterConfig {
    public final Boolean advIdentifiersTracking;

    /* loaded from: classes4.dex */
    public static class Builder {
        private Boolean a;

        public AppMetricaLibraryAdapterConfig build() {
            return new AppMetricaLibraryAdapterConfig(this, 0);
        }

        public Builder withAdvIdentifiersTracking(boolean z4) {
            this.a = Boolean.valueOf(z4);
            return this;
        }
    }

    private AppMetricaLibraryAdapterConfig(Builder builder) {
        this.advIdentifiersTracking = builder.a;
    }

    /* synthetic */ AppMetricaLibraryAdapterConfig(Builder builder, int i4) {
        this(builder);
    }

    public static Builder newConfigBuilder() {
        return new Builder();
    }

    public String toString() {
        return Application.s("\uf46d") + this.advIdentifiersTracking + '}';
    }
}
