package io.appmetrica.analytics.idsync.internal.model;

import androidx.privacysandbox.ads.adservices.topics.a;
import androidx.privacysandbox.ads.adservices.topics.d;
import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class RequestConfig {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9913b;

    /* renamed from: c, reason: collision with root package name */
    private final Preconditions f9914c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f9915d;

    /* renamed from: e, reason: collision with root package name */
    private final long f9916e;

    /* renamed from: f, reason: collision with root package name */
    private final long f9917f;

    /* renamed from: g, reason: collision with root package name */
    private final List f9918g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f9919h;

    /* renamed from: i, reason: collision with root package name */
    private final String f9920i;

    public RequestConfig(String str, String str2, Preconditions preconditions, Map<String, ? extends List<String>> map, long j2, long j4, List<Integer> list, boolean z4, String str3) {
        this.a = str;
        this.f9913b = str2;
        this.f9914c = preconditions;
        this.f9915d = map;
        this.f9916e = j2;
        this.f9917f = j4;
        this.f9918g = list;
        this.f9919h = z4;
        this.f9920i = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!p.e(RequestConfig.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("\uf6ac"));
        }
        RequestConfig requestConfig = (RequestConfig) obj;
        return this.f9916e == requestConfig.f9916e && this.f9917f == requestConfig.f9917f && p.e(this.a, requestConfig.a) && p.e(this.f9913b, requestConfig.f9913b) && p.e(this.f9914c, requestConfig.f9914c) && p.e(this.f9915d, requestConfig.f9915d) && p.e(this.f9918g, requestConfig.f9918g) && this.f9919h == requestConfig.f9919h && p.e(this.f9920i, requestConfig.f9920i);
    }

    public final Map<String, List<String>> getHeaders() {
        return this.f9915d;
    }

    public final Preconditions getPreconditions() {
        return this.f9914c;
    }

    public final boolean getReportEventEnabled() {
        return this.f9919h;
    }

    public final String getReportUrl() {
        return this.f9920i;
    }

    public final long getResendIntervalForInvalidResponse() {
        return this.f9917f;
    }

    public final long getResendIntervalForValidResponse() {
        return this.f9916e;
    }

    public final String getType() {
        return this.a;
    }

    public final String getUrl() {
        return this.f9913b;
    }

    public final List<Integer> getValidResponseCodes() {
        return this.f9918g;
    }

    public int hashCode() {
        int a = (a.a(this.f9919h) + ((this.f9918g.hashCode() + ((this.f9915d.hashCode() + ((this.f9914c.hashCode() + ((this.f9913b.hashCode() + ((this.a.hashCode() + ((d.a(this.f9917f) + (d.a(this.f9916e) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f9920i;
        return a + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return Application.s("\uf6ad") + this.a + Application.s("\uf6ae") + this.f9913b + Application.s("\uf6af") + this.f9914c + Application.s("\uf6b0") + this.f9915d + Application.s("\uf6b1") + this.f9916e + Application.s("\uf6b2") + this.f9917f + Application.s("\uf6b3") + this.f9918g + Application.s("\uf6b4") + this.f9919h + Application.s("\uf6b5") + this.f9920i + ')';
    }
}
