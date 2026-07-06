package com.badlogic.gdx.net;

import com.badlogic.gdx.Net;
import com.badlogic.gdx.utils.Base64Coder;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.Pools;
import com.google.android.play.core.common.Application;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes.dex */
public class HttpRequestBuilder {
    public static int defaultTimeout = 1000;
    private Net.HttpRequest httpRequest;
    public static String baseUrl = "";
    public static Json json = new Json();

    private void validate() {
        if (this.httpRequest == null) {
            throw new IllegalStateException(Application.s("ି"));
        }
    }

    public HttpRequestBuilder basicAuthentication(String str, String str2) {
        validate();
        Net.HttpRequest httpRequest = this.httpRequest;
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ୀ"));
        sb.append(Base64Coder.encodeString(str + Application.s("ୁ") + str2));
        httpRequest.setHeader(Application.s("ୂ"), sb.toString());
        return this;
    }

    public Net.HttpRequest build() {
        validate();
        Net.HttpRequest httpRequest = this.httpRequest;
        this.httpRequest = null;
        return httpRequest;
    }

    public HttpRequestBuilder content(InputStream inputStream, long j2) {
        validate();
        this.httpRequest.setContent(inputStream, j2);
        return this;
    }

    public HttpRequestBuilder content(String str) {
        validate();
        this.httpRequest.setContent(str);
        return this;
    }

    public HttpRequestBuilder followRedirects(boolean z4) {
        validate();
        this.httpRequest.setFollowRedirects(z4);
        return this;
    }

    public HttpRequestBuilder formEncodedContent(Map<String, String> map) {
        validate();
        this.httpRequest.setHeader(Application.s("ୃ"), Application.s("ୄ"));
        this.httpRequest.setContent(HttpParametersUtils.convertHttpParameters(map));
        return this;
    }

    public HttpRequestBuilder header(String str, String str2) {
        validate();
        this.httpRequest.setHeader(str, str2);
        return this;
    }

    public HttpRequestBuilder includeCredentials(boolean z4) {
        validate();
        this.httpRequest.setIncludeCredentials(z4);
        return this;
    }

    public HttpRequestBuilder jsonContent(Object obj) {
        validate();
        this.httpRequest.setHeader(Application.s("ୃ"), Application.s("\u0b45"));
        this.httpRequest.setContent(json.toJson(obj));
        return this;
    }

    public HttpRequestBuilder method(String str) {
        validate();
        this.httpRequest.setMethod(str);
        return this;
    }

    public HttpRequestBuilder newRequest() {
        if (this.httpRequest != null) {
            throw new IllegalStateException(Application.s("\u0b46"));
        }
        Net.HttpRequest httpRequest = (Net.HttpRequest) Pools.obtain(Net.HttpRequest.class);
        this.httpRequest = httpRequest;
        httpRequest.setTimeOut(defaultTimeout);
        return this;
    }

    public HttpRequestBuilder timeout(int i4) {
        validate();
        this.httpRequest.setTimeOut(i4);
        return this;
    }

    public HttpRequestBuilder url(String str) {
        validate();
        this.httpRequest.setUrl(baseUrl + str);
        return this;
    }
}
