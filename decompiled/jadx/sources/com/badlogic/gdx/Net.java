package com.badlogic.gdx;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.net.HttpStatus;
import com.badlogic.gdx.net.ServerSocket;
import com.badlogic.gdx.net.ServerSocketHints;
import com.badlogic.gdx.net.Socket;
import com.badlogic.gdx.net.SocketHints;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.Pool;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface Net {

    /* loaded from: classes.dex */
    public interface HttpMethods {
        public static final String HEAD = com.google.android.play.core.common.Application.s("Ў");
        public static final String DELETE = com.google.android.play.core.common.Application.s("Џ");
        public static final String POST = com.google.android.play.core.common.Application.s("А");
        public static final String GET = com.google.android.play.core.common.Application.s("Б");
        public static final String PATCH = com.google.android.play.core.common.Application.s("В");
        public static final String PUT = com.google.android.play.core.common.Application.s("Г");
    }

    /* loaded from: classes.dex */
    public static class HttpRequest implements Pool.Poolable {
        private String content;
        private long contentLength;
        private InputStream contentStream;
        private boolean followRedirects;
        private Map<String, String> headers;
        private String httpMethod;
        private boolean includeCredentials;
        private int timeOut;
        private String url;

        public HttpRequest() {
            this.timeOut = 0;
            this.followRedirects = true;
            this.includeCredentials = false;
            this.headers = new HashMap();
        }

        public HttpRequest(String str) {
            this();
            this.httpMethod = str;
        }

        public String getContent() {
            return this.content;
        }

        public long getContentLength() {
            return this.contentLength;
        }

        public InputStream getContentStream() {
            return this.contentStream;
        }

        public boolean getFollowRedirects() {
            return this.followRedirects;
        }

        public Map<String, String> getHeaders() {
            return this.headers;
        }

        public boolean getIncludeCredentials() {
            return this.includeCredentials;
        }

        public String getMethod() {
            return this.httpMethod;
        }

        public int getTimeOut() {
            return this.timeOut;
        }

        public String getUrl() {
            return this.url;
        }

        @Override // com.badlogic.gdx.utils.Pool.Poolable
        public void reset() {
            this.httpMethod = null;
            this.url = null;
            this.headers.clear();
            this.timeOut = 0;
            this.content = null;
            this.contentStream = null;
            this.contentLength = 0L;
            this.followRedirects = true;
        }

        public void setContent(InputStream inputStream, long j2) {
            this.contentStream = inputStream;
            this.contentLength = j2;
        }

        public void setContent(String str) {
            this.content = str;
        }

        public void setFollowRedirects(boolean z4) {
            if (!z4 && Gdx.app.getType() == Application.ApplicationType.WebGL) {
                throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("Д"));
            }
            this.followRedirects = z4;
        }

        public void setHeader(String str, String str2) {
            this.headers.put(str, str2);
        }

        public void setIncludeCredentials(boolean z4) {
            this.includeCredentials = z4;
        }

        public void setMethod(String str) {
            this.httpMethod = str;
        }

        public void setTimeOut(int i4) {
            this.timeOut = i4;
        }

        public void setUrl(String str) {
            this.url = str;
        }
    }

    /* loaded from: classes.dex */
    public interface HttpResponse {
        String getHeader(String str);

        Map<String, List<String>> getHeaders();

        byte[] getResult();

        InputStream getResultAsStream();

        String getResultAsString();

        HttpStatus getStatus();
    }

    /* loaded from: classes.dex */
    public interface HttpResponseListener {
        void cancelled();

        void failed(Throwable th);

        void handleHttpResponse(HttpResponse httpResponse);
    }

    /* loaded from: classes.dex */
    public enum Protocol {
        TCP
    }

    void cancelHttpRequest(HttpRequest httpRequest);

    boolean isHttpRequestPending(HttpRequest httpRequest);

    Socket newClientSocket(Protocol protocol, String str, int i4, SocketHints socketHints);

    ServerSocket newServerSocket(Protocol protocol, int i4, ServerSocketHints serverSocketHints);

    ServerSocket newServerSocket(Protocol protocol, String str, int i4, ServerSocketHints serverSocketHints);

    boolean openURI(String str);

    void sendHttpRequest(HttpRequest httpRequest, @Null HttpResponseListener httpResponseListener);
}
