package io.appmetrica.analytics.modulesapi.internal.common;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class InternalModuleEvent {
    public static final Companion Companion = new Companion(null);
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12310b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12311c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f12312d;

    /* renamed from: e, reason: collision with root package name */
    private final Category f12313e;

    /* renamed from: f, reason: collision with root package name */
    private final List f12314f;

    /* renamed from: g, reason: collision with root package name */
    private final List f12315g;

    /* renamed from: h, reason: collision with root package name */
    private final List f12316h;

    /* loaded from: classes4.dex */
    public static final class Builder {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private String f12317b;

        /* renamed from: c, reason: collision with root package name */
        private String f12318c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f12319d;

        /* renamed from: e, reason: collision with root package name */
        private Category f12320e;

        /* renamed from: f, reason: collision with root package name */
        private Map f12321f;

        /* renamed from: g, reason: collision with root package name */
        private Map f12322g;

        /* renamed from: h, reason: collision with root package name */
        private Map f12323h;

        public Builder(int i4) {
            this.a = i4;
        }

        public InternalModuleEvent build() {
            return new InternalModuleEvent(this, null);
        }

        public final Map<String, Object> getAttributes() {
            return this.f12323h;
        }

        public final Category getCategory() {
            return this.f12320e;
        }

        public final Map<String, Object> getEnvironment() {
            return this.f12321f;
        }

        public final Map<String, byte[]> getExtras() {
            return this.f12322g;
        }

        public final String getName() {
            return this.f12317b;
        }

        public final Integer getServiceDataReporterType() {
            return this.f12319d;
        }

        public final int getType$modules_api_release() {
            return this.a;
        }

        public final String getValue() {
            return this.f12318c;
        }

        public final void setAttributes(Map<String, ? extends Object> map) {
            this.f12323h = map;
        }

        public final void setCategory(Category category) {
            this.f12320e = category;
        }

        public final void setEnvironment(Map<String, ? extends Object> map) {
            this.f12321f = map;
        }

        public final void setExtras(Map<String, byte[]> map) {
            this.f12322g = map;
        }

        public final void setName(String str) {
            this.f12317b = str;
        }

        public final void setServiceDataReporterType(Integer num) {
            this.f12319d = num;
        }

        public final void setValue(String str) {
            this.f12318c = str;
        }

        public final Builder withAttributes(Map<String, ? extends Object> map) {
            if (map != null) {
                this.f12323h = new HashMap(map);
            }
            return this;
        }

        public final Builder withCategory(Category category) {
            this.f12320e = category;
            return this;
        }

        public final Builder withEnvironment(Map<String, ? extends Object> map) {
            if (map != null) {
                this.f12321f = new HashMap(map);
            }
            return this;
        }

        public final Builder withExtras(Map<String, byte[]> map) {
            if (map != null) {
                this.f12322g = new HashMap(map);
            }
            return this;
        }

        public final Builder withName(String str) {
            this.f12317b = str;
            return this;
        }

        public final Builder withServiceDataReporterType(int i4) {
            this.f12319d = Integer.valueOf(i4);
            return this;
        }

        public final Builder withValue(String str) {
            this.f12318c = str;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public enum Category {
        GENERAL,
        SYSTEM
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final Builder newBuilder(int i4) {
            return new Builder(i4);
        }
    }

    private InternalModuleEvent(Builder builder) {
        this.a = builder.getType$modules_api_release();
        this.f12310b = builder.getName();
        this.f12311c = builder.getValue();
        this.f12312d = builder.getServiceDataReporterType();
        this.f12313e = builder.getCategory();
        this.f12314f = CollectionUtils.getListFromMap(builder.getEnvironment());
        this.f12315g = CollectionUtils.getListFromMap(builder.getExtras());
        this.f12316h = CollectionUtils.getListFromMap(builder.getAttributes());
    }

    public /* synthetic */ InternalModuleEvent(Builder builder, i iVar) {
        this(builder);
    }

    public static final Builder newBuilder(int i4) {
        return Companion.newBuilder(i4);
    }

    public final Map<String, Object> getAttributes() {
        return CollectionUtils.getMapFromListOrNull(this.f12316h);
    }

    public final Category getCategory() {
        return this.f12313e;
    }

    public final Map<String, Object> getEnvironment() {
        return CollectionUtils.getMapFromListOrNull(this.f12314f);
    }

    public final Map<String, byte[]> getExtras() {
        return CollectionUtils.getMapFromListOrNull(this.f12315g);
    }

    public final String getName() {
        return this.f12310b;
    }

    public final Integer getServiceDataReporterType() {
        return this.f12312d;
    }

    public final int getType() {
        return this.a;
    }

    public final String getValue() {
        return this.f12311c;
    }

    public String toString() {
        return Application.s("ﺕ") + this.a + Application.s("ﺖ") + this.f12310b + Application.s("ﺗ") + this.f12311c + Application.s("ﺘ") + this.f12312d + Application.s("ﺙ") + this.f12313e + Application.s("ﺚ") + this.f12314f + Application.s("ﺛ") + this.f12315g + Application.s("ﺜ") + this.f12316h + '}';
    }
}
