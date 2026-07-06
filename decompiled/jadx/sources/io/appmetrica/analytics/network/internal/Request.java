package io.appmetrica.analytics.network.internal;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.network.impl.e;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class Request {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12347b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f12348c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f12349d;

    /* loaded from: classes4.dex */
    public static class Builder {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private String f12350b;

        /* renamed from: c, reason: collision with root package name */
        private byte[] f12351c = new byte[0];

        /* renamed from: d, reason: collision with root package name */
        private final HashMap f12352d = new HashMap();

        public Builder(String str) {
            this.a = str;
        }

        public Builder addHeader(String str, String str2) {
            this.f12352d.put(str, str2);
            return this;
        }

        public Request build() {
            return new Request(this.a, this.f12350b, this.f12351c, this.f12352d, 0);
        }

        public Builder post(byte[] bArr) {
            this.f12351c = bArr;
            return withMethod(Application.s("ﺰ"));
        }

        public Builder withMethod(String str) {
            this.f12350b = str;
            return this;
        }
    }

    private Request(String str, String str2, byte[] bArr, HashMap hashMap) {
        this.a = str;
        this.f12347b = TextUtils.isEmpty(str2) ? Application.s("ﺱ") : str2;
        this.f12348c = bArr;
        this.f12349d = e.a(hashMap);
    }

    /* synthetic */ Request(String str, String str2, byte[] bArr, HashMap hashMap, int i4) {
        this(str, str2, bArr, hashMap);
    }

    public byte[] getBody() {
        return this.f12348c;
    }

    public Map<String, String> getHeaders() {
        return this.f12349d;
    }

    public String getMethod() {
        return this.f12347b;
    }

    public String getUrl() {
        return this.a;
    }

    public String toString() {
        return Application.s("ﺲ") + this.a + Application.s("ﺳ") + this.f12347b + Application.s("ﺴ") + this.f12348c.length + Application.s("ﺵ") + this.f12349d + '}';
    }
}
