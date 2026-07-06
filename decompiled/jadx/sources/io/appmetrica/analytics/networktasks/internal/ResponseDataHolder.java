package io.appmetrica.analytics.networktasks.internal;

import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class ResponseDataHolder {
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f12393b;

    /* renamed from: c, reason: collision with root package name */
    private Map f12394c;

    /* renamed from: d, reason: collision with root package name */
    private final ResponseValidityChecker f12395d;

    public ResponseDataHolder(ResponseValidityChecker responseValidityChecker) {
        this.f12395d = responseValidityChecker;
    }

    public int getResponseCode() {
        return this.a;
    }

    public byte[] getResponseData() {
        return this.f12393b;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.f12394c;
    }

    public boolean isValidResponse() {
        return this.f12395d.isResponseValid(this.a);
    }

    public void setResponseCode(int i4) {
        this.a = i4;
    }

    public void setResponseData(byte[] bArr) {
        this.f12393b = bArr;
    }

    public void setResponseHeaders(Map<String, List<String>> map) {
        this.f12394c = map;
    }
}
