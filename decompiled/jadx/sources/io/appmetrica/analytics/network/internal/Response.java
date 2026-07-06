package io.appmetrica.analytics.network.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.network.impl.e;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class Response {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12353b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f12354c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f12355d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f12356e;

    /* renamed from: f, reason: collision with root package name */
    private final Throwable f12357f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12358g;

    public Response(Throwable th) {
        this(false, 0, new byte[0], new byte[0], new HashMap(), th);
    }

    public Response(boolean z4, int i4, byte[] bArr, byte[] bArr2, Map<String, List<String>> map, Throwable th) {
        this(z4, i4, bArr, bArr2, map, th, null);
    }

    public Response(boolean z4, int i4, byte[] bArr, byte[] bArr2, Map<String, List<String>> map, Throwable th, String str) {
        this.a = z4;
        this.f12353b = i4;
        this.f12354c = bArr;
        this.f12355d = bArr2;
        this.f12356e = map == null ? Collections.emptyMap() : e.a(map);
        this.f12357f = th;
        this.f12358g = str;
    }

    public int getCode() {
        return this.f12353b;
    }

    public byte[] getErrorData() {
        return this.f12355d;
    }

    public Throwable getException() {
        return this.f12357f;
    }

    public Map<String, List<String>> getHeaders() {
        return this.f12356e;
    }

    public byte[] getResponseData() {
        return this.f12354c;
    }

    public String getUrl() {
        return this.f12358g;
    }

    public boolean isCompleted() {
        return this.a;
    }

    public String toString() {
        return Application.s("ﺶ") + this.a + Application.s("ﺷ") + this.f12353b + Application.s("ﺸ") + this.f12354c.length + Application.s("ﺹ") + this.f12355d.length + Application.s("ﺺ") + this.f12356e + Application.s("ﺻ") + this.f12357f + Application.s("ﺼ") + this.f12358g + '}';
    }
}
