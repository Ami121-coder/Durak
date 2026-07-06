package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class ModuleEvent {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9520b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9521c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9522d;

    /* renamed from: e, reason: collision with root package name */
    private final Category f9523e;

    /* renamed from: f, reason: collision with root package name */
    private final List f9524f;

    /* renamed from: g, reason: collision with root package name */
    private final List f9525g;

    /* renamed from: h, reason: collision with root package name */
    private final List f9526h;

    /* loaded from: classes4.dex */
    public static class Builder {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private String f9527b;

        /* renamed from: c, reason: collision with root package name */
        private String f9528c;

        /* renamed from: d, reason: collision with root package name */
        private int f9529d;

        /* renamed from: e, reason: collision with root package name */
        private Category f9530e;

        /* renamed from: f, reason: collision with root package name */
        private HashMap f9531f;

        /* renamed from: g, reason: collision with root package name */
        private HashMap f9532g;

        /* renamed from: h, reason: collision with root package name */
        private HashMap f9533h;

        private Builder(int i4) {
            this.f9529d = 1;
            this.f9530e = Category.GENERAL;
            this.a = i4;
        }

        /* synthetic */ Builder(int i4, int i5) {
            this(i4);
        }

        public ModuleEvent build() {
            return new ModuleEvent(this, 0);
        }

        public Builder withAttributes(Map<String, Object> map) {
            if (map != null) {
                this.f9533h = new HashMap(map);
            }
            return this;
        }

        public Builder withCategory(Category category) {
            this.f9530e = category;
            return this;
        }

        public Builder withEnvironment(Map<String, Object> map) {
            if (map != null) {
                this.f9531f = new HashMap(map);
            }
            return this;
        }

        public Builder withExtras(Map<String, byte[]> map) {
            if (map != null) {
                this.f9532g = new HashMap(map);
            }
            return this;
        }

        public Builder withName(String str) {
            this.f9527b = str;
            return this;
        }

        public Builder withServiceDataReporterType(int i4) {
            this.f9529d = i4;
            return this;
        }

        public Builder withValue(String str) {
            this.f9528c = str;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public enum Category {
        GENERAL,
        SYSTEM
    }

    private ModuleEvent(Builder builder) {
        this.a = builder.a;
        this.f9520b = builder.f9527b;
        this.f9521c = builder.f9528c;
        this.f9522d = builder.f9529d;
        this.f9523e = builder.f9530e;
        this.f9524f = CollectionUtils.getListFromMap(builder.f9531f);
        this.f9525g = CollectionUtils.getListFromMap(builder.f9532g);
        this.f9526h = CollectionUtils.getListFromMap(builder.f9533h);
    }

    /* synthetic */ ModuleEvent(Builder builder, int i4) {
        this(builder);
    }

    public static Builder newBuilder(int i4) {
        return new Builder(i4, 0);
    }

    public Map<String, Object> getAttributes() {
        return CollectionUtils.getMapFromListOrNull(this.f9526h);
    }

    public Category getCategory() {
        return this.f9523e;
    }

    public Map<String, Object> getEnvironment() {
        return CollectionUtils.getMapFromListOrNull(this.f9524f);
    }

    public Map<String, byte[]> getExtras() {
        return CollectionUtils.getMapFromListOrNull(this.f9525g);
    }

    public String getName() {
        return this.f9520b;
    }

    public int getServiceDataReporterType() {
        return this.f9522d;
    }

    public int getType() {
        return this.a;
    }

    public String getValue() {
        return this.f9521c;
    }

    public String toString() {
        return Application.s("\uf489") + this.a + Application.s("\uf48a") + this.f9520b + Application.s("\uf48b") + this.f9521c + Application.s("\uf48c") + this.f9522d + Application.s("\uf48d") + this.f9523e + Application.s("\uf48e") + this.f9524f + Application.s("\uf48f") + this.f9525g + Application.s("\uf490") + this.f9526h + '}';
    }
}
