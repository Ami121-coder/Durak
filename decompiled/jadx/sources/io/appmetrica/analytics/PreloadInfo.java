package io.appmetrica.analytics;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class PreloadInfo {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f9534b;

    /* loaded from: classes4.dex */
    public static class Builder {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private final HashMap f9535b;

        private Builder(String str) {
            this.a = str;
            this.f9535b = new HashMap();
        }

        /* synthetic */ Builder(String str, int i4) {
            this(str);
        }

        public PreloadInfo build() {
            return new PreloadInfo(this, 0);
        }

        public Builder setAdditionalParams(String str, String str2) {
            if (str != null && str2 != null) {
                this.f9535b.put(str, str2);
            }
            return this;
        }
    }

    private PreloadInfo(Builder builder) {
        this.a = builder.a;
        this.f9534b = CollectionUtils.unmodifiableMapCopy(builder.f9535b);
    }

    /* synthetic */ PreloadInfo(Builder builder, int i4) {
        this(builder);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str, 0);
    }

    public Map<String, String> getAdditionalParams() {
        return this.f9534b;
    }

    public String getTrackingId() {
        return this.a;
    }
}
