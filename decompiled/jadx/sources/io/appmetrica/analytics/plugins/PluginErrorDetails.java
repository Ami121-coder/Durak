package io.appmetrica.analytics.plugins;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class PluginErrorDetails {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12401b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayList f12402c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12403d;

    /* renamed from: e, reason: collision with root package name */
    private final String f12404e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f12405f;

    /* loaded from: classes4.dex */
    public static class Builder {
        private String a;

        /* renamed from: b, reason: collision with root package name */
        private String f12406b;

        /* renamed from: c, reason: collision with root package name */
        private List f12407c;

        /* renamed from: d, reason: collision with root package name */
        private String f12408d;

        /* renamed from: e, reason: collision with root package name */
        private String f12409e;

        /* renamed from: f, reason: collision with root package name */
        private Map f12410f;

        public PluginErrorDetails build() {
            return new PluginErrorDetails(this.a, this.f12406b, (List) WrapUtils.getOrDefault(this.f12407c, new ArrayList()), this.f12408d, this.f12409e, (Map) WrapUtils.getOrDefault(this.f12410f, new HashMap()), 0);
        }

        public Builder withExceptionClass(String str) {
            this.a = str;
            return this;
        }

        public Builder withMessage(String str) {
            this.f12406b = str;
            return this;
        }

        public Builder withPlatform(String str) {
            this.f12408d = str;
            return this;
        }

        public Builder withPluginEnvironment(Map<String, String> map) {
            this.f12410f = map;
            return this;
        }

        public Builder withStacktrace(List<StackTraceItem> list) {
            this.f12407c = list;
            return this;
        }

        public Builder withVirtualMachineVersion(String str) {
            this.f12409e = str;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static final class Platform {
        public static final String XAMARIN = Application.s("＊");
        public static final String NATIVE = Application.s("＋");
        public static final String FLUTTER = Application.s("，");
        public static final String REACT_NATIVE = Application.s("－");
        public static final String UNITY = Application.s("．");
        public static final String CORDOVA = Application.s("／");
    }

    private PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map) {
        this.a = str;
        this.f12401b = str2;
        this.f12402c = new ArrayList(list);
        this.f12403d = str3;
        this.f12404e = str4;
        this.f12405f = CollectionUtils.getMapFromList(CollectionUtils.getListFromMap(map));
    }

    /* synthetic */ PluginErrorDetails(String str, String str2, List list, String str3, String str4, Map map, int i4) {
        this(str, str2, list, str3, str4, map);
    }

    public String getExceptionClass() {
        return this.a;
    }

    public String getMessage() {
        return this.f12401b;
    }

    public String getPlatform() {
        return this.f12403d;
    }

    public Map<String, String> getPluginEnvironment() {
        return this.f12405f;
    }

    public List<StackTraceItem> getStacktrace() {
        return this.f12402c;
    }

    public String getVirtualMachineVersion() {
        return this.f12404e;
    }
}
