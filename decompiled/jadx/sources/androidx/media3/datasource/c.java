package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.a;
import androidx.media3.datasource.c;
import b1.h;
import b1.i;
import b1.j;
import b1.n;
import com.google.common.base.Predicate;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import com.google.common.io.ByteStreams;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import y0.n0;

/* loaded from: classes.dex */
public class c extends b1.a implements androidx.media3.datasource.a {
    private h A;
    private HttpURLConnection B;
    private InputStream C;
    private boolean D;
    private int E;
    private long F;
    private long G;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f5955r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f5956s;

    /* renamed from: t, reason: collision with root package name */
    private final int f5957t;

    /* renamed from: u, reason: collision with root package name */
    private final int f5958u;

    /* renamed from: v, reason: collision with root package name */
    private final String f5959v;

    /* renamed from: w, reason: collision with root package name */
    private final i f5960w;

    /* renamed from: x, reason: collision with root package name */
    private final i f5961x;

    /* renamed from: y, reason: collision with root package name */
    private final Predicate f5962y;

    /* renamed from: z, reason: collision with root package name */
    private final boolean f5963z;

    /* loaded from: classes.dex */
    public static final class b implements a.InterfaceC0050a {

        /* renamed from: b, reason: collision with root package name */
        private n f5964b;

        /* renamed from: c, reason: collision with root package name */
        private Predicate f5965c;

        /* renamed from: d, reason: collision with root package name */
        private String f5966d;

        /* renamed from: g, reason: collision with root package name */
        private boolean f5969g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f5970h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f5971i;
        private final i a = new i();

        /* renamed from: e, reason: collision with root package name */
        private int f5967e = 8000;

        /* renamed from: f, reason: collision with root package name */
        private int f5968f = 8000;

        @Override // androidx.media3.datasource.a.InterfaceC0050a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c createDataSource() {
            c cVar = new c(this.f5966d, this.f5967e, this.f5968f, this.f5969g, this.f5970h, this.a, this.f5965c, this.f5971i);
            n nVar = this.f5964b;
            if (nVar != null) {
                cVar.addTransferListener(nVar);
            }
            return cVar;
        }

        public b b(String str) {
            this.f5966d = str;
            return this;
        }
    }

    /* renamed from: androidx.media3.datasource.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0051c extends ForwardingMap {

        /* renamed from: c, reason: collision with root package name */
        private final Map f5972c;

        public C0051c(Map map) {
            this.f5972c = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean g(Map.Entry entry) {
            return entry.getKey() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean h(String str) {
            return str != null;
        }

        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        public boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public Map delegate() {
            return this.f5972c;
        }

        public Set entrySet() {
            return Sets.filter(super.entrySet(), new Predicate() { // from class: androidx.media3.datasource.d
                public final boolean apply(Object obj) {
                    boolean g4;
                    g4 = c.C0051c.g((Map.Entry) obj);
                    return g4;
                }
            });
        }

        public boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        public int hashCode() {
            return super.standardHashCode();
        }

        public boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey((Object) null);
        }

        public Set keySet() {
            return Sets.filter(super.keySet(), new Predicate() { // from class: androidx.media3.datasource.e
                public final boolean apply(Object obj) {
                    boolean h4;
                    h4 = c.C0051c.h((String) obj);
                    return h4;
                }
            });
        }

        public int size() {
            return super.size() - (super.containsKey((Object) null) ? 1 : 0);
        }
    }

    private c(String str, int i4, int i5, boolean z4, boolean z5, i iVar, Predicate predicate, boolean z6) {
        super(true);
        this.f5959v = str;
        this.f5957t = i4;
        this.f5958u = i5;
        this.f5955r = z4;
        this.f5956s = z5;
        if (z4 && z5) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f5960w = iVar;
        this.f5962y = predicate;
        this.f5961x = new i();
        this.f5963z = z6;
    }

    private void k() {
        HttpURLConnection httpURLConnection = this.B;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                y0.n.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e4);
            }
            this.B = null;
        }
    }

    private URL l(URL url, String str, h hVar) {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", hVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new HttpDataSource$HttpDataSourceException("Unsupported protocol redirect: " + protocol, hVar, 2001, 1);
            }
            if (this.f5955r || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f5956s) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e4) {
                    throw new HttpDataSource$HttpDataSourceException(e4, hVar, 2001, 1);
                }
            }
            throw new HttpDataSource$HttpDataSourceException("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", hVar, 2001, 1);
        } catch (MalformedURLException e5) {
            throw new HttpDataSource$HttpDataSourceException(e5, hVar, 2001, 1);
        }
    }

    private static boolean m(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection n(h hVar) {
        HttpURLConnection o2;
        URL url = new URL(hVar.a.toString());
        int i4 = hVar.f8686c;
        byte[] bArr = hVar.f8687d;
        long j2 = hVar.f8690g;
        long j4 = hVar.f8691h;
        boolean d3 = hVar.d(1);
        if (!this.f5955r && !this.f5956s && !this.f5963z) {
            return o(url, i4, bArr, j2, j4, d3, true, hVar.f8688e);
        }
        int i5 = 0;
        URL url2 = url;
        int i6 = i4;
        byte[] bArr2 = bArr;
        while (true) {
            int i7 = i5 + 1;
            if (i5 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException("Too many redirects: " + i7), hVar, 2001, 1);
            }
            long j5 = j2;
            long j6 = j2;
            int i8 = i6;
            URL url3 = url2;
            long j7 = j4;
            o2 = o(url2, i6, bArr2, j5, j4, d3, false, hVar.f8688e);
            int responseCode = o2.getResponseCode();
            String headerField = o2.getHeaderField("Location");
            if ((i8 == 1 || i8 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                o2.disconnect();
                url2 = l(url3, headerField, hVar);
                i6 = i8;
            } else {
                if (i8 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                o2.disconnect();
                if (this.f5963z && responseCode == 302) {
                    i6 = i8;
                } else {
                    bArr2 = null;
                    i6 = 1;
                }
                url2 = l(url3, headerField, hVar);
            }
            i5 = i7;
            j2 = j6;
            j4 = j7;
        }
        return o2;
    }

    private HttpURLConnection o(URL url, int i4, byte[] bArr, long j2, long j4, boolean z4, boolean z5, Map map) {
        HttpURLConnection q4 = q(url);
        q4.setConnectTimeout(this.f5957t);
        q4.setReadTimeout(this.f5958u);
        HashMap hashMap = new HashMap();
        i iVar = this.f5960w;
        if (iVar != null) {
            hashMap.putAll(iVar.a());
        }
        hashMap.putAll(this.f5961x.a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            q4.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a3 = j.a(j2, j4);
        if (a3 != null) {
            q4.setRequestProperty("Range", a3);
        }
        String str = this.f5959v;
        if (str != null) {
            q4.setRequestProperty("User-Agent", str);
        }
        q4.setRequestProperty("Accept-Encoding", z4 ? "gzip" : "identity");
        q4.setInstanceFollowRedirects(z5);
        q4.setDoOutput(bArr != null);
        q4.setRequestMethod(h.c(i4));
        if (bArr != null) {
            q4.setFixedLengthStreamingMode(bArr.length);
            q4.connect();
            OutputStream outputStream = q4.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            q4.connect();
        }
        return q4;
    }

    private static void p(HttpURLConnection httpURLConnection, long j2) {
        if (httpURLConnection != null && n0.a <= 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j2 == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j2 <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (!"com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) && !"com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    return;
                }
                Method declaredMethod = ((Class) y0.a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    private int r(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        long j2 = this.F;
        if (j2 != -1) {
            long j4 = j2 - this.G;
            if (j4 == 0) {
                return -1;
            }
            i5 = (int) Math.min(i5, j4);
        }
        int read = ((InputStream) n0.h(this.C)).read(bArr, i4, i5);
        if (read == -1) {
            return -1;
        }
        this.G += read;
        bytesTransferred(read);
        return read;
    }

    private void s(long j2, h hVar) {
        if (j2 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j2 > 0) {
            int read = ((InputStream) n0.h(this.C)).read(bArr, 0, (int) Math.min(j2, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), hVar, 2000, 1);
            }
            if (read == -1) {
                throw new HttpDataSource$HttpDataSourceException(hVar, 2008, 1);
            }
            j2 -= read;
            bytesTransferred(read);
        }
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        try {
            InputStream inputStream = this.C;
            if (inputStream != null) {
                long j2 = this.F;
                long j4 = -1;
                if (j2 != -1) {
                    j4 = j2 - this.G;
                }
                p(this.B, j4);
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    throw new HttpDataSource$HttpDataSourceException(e4, (h) n0.h(this.A), 2000, 3);
                }
            }
        } finally {
            this.C = null;
            k();
            if (this.D) {
                this.D = false;
                transferEnded();
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.B;
        return httpURLConnection == null ? ImmutableMap.of() : new C0051c(httpURLConnection.getHeaderFields());
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        HttpURLConnection httpURLConnection = this.B;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // androidx.media3.datasource.a
    public long open(final h hVar) {
        byte[] bArr;
        this.A = hVar;
        long j2 = 0;
        this.G = 0L;
        this.F = 0L;
        transferInitializing(hVar);
        try {
            HttpURLConnection n4 = n(hVar);
            this.B = n4;
            this.E = n4.getResponseCode();
            String responseMessage = n4.getResponseMessage();
            int i4 = this.E;
            if (i4 < 200 || i4 > 299) {
                Map<String, List<String>> headerFields = n4.getHeaderFields();
                if (this.E == 416) {
                    if (hVar.f8690g == j.c(n4.getHeaderField("Content-Range"))) {
                        this.D = true;
                        transferStarted(hVar);
                        long j4 = hVar.f8691h;
                        if (j4 != -1) {
                            return j4;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = n4.getErrorStream();
                try {
                    bArr = errorStream != null ? ByteStreams.toByteArray(errorStream) : n0.f;
                } catch (IOException unused) {
                    bArr = n0.f;
                }
                byte[] bArr2 = bArr;
                k();
                throw new HttpDataSource$InvalidResponseCodeException(this.E, responseMessage, this.E == 416 ? new DataSourceException(2008) : null, headerFields, hVar, bArr2);
            }
            final String contentType = n4.getContentType();
            Predicate predicate = this.f5962y;
            if (predicate != null && !predicate.apply(contentType)) {
                k();
                throw new HttpDataSource$HttpDataSourceException(contentType, hVar) { // from class: androidx.media3.datasource.HttpDataSource$InvalidContentTypeException
                    public final String contentType;

                    {
                        super("Invalid content type: " + contentType, hVar, 2003, 1);
                        this.contentType = contentType;
                    }
                };
            }
            if (this.E == 200) {
                long j5 = hVar.f8690g;
                if (j5 != 0) {
                    j2 = j5;
                }
            }
            boolean m4 = m(n4);
            if (m4) {
                this.F = hVar.f8691h;
            } else {
                long j6 = hVar.f8691h;
                if (j6 != -1) {
                    this.F = j6;
                } else {
                    long b2 = j.b(n4.getHeaderField("Content-Length"), n4.getHeaderField("Content-Range"));
                    this.F = b2 != -1 ? b2 - j2 : -1L;
                }
            }
            try {
                this.C = n4.getInputStream();
                if (m4) {
                    this.C = new GZIPInputStream(this.C);
                }
                this.D = true;
                transferStarted(hVar);
                try {
                    s(j2, hVar);
                    return this.F;
                } catch (IOException e4) {
                    k();
                    if (e4 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e4);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e4, hVar, 2000, 1);
                }
            } catch (IOException e5) {
                k();
                throw new HttpDataSource$HttpDataSourceException(e5, hVar, 2000, 1);
            }
        } catch (IOException e6) {
            k();
            throw HttpDataSource$HttpDataSourceException.c(e6, hVar, 1);
        }
    }

    HttpURLConnection q(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        try {
            return r(bArr, i4, i5);
        } catch (IOException e4) {
            throw HttpDataSource$HttpDataSourceException.c(e4, (h) n0.h(this.A), 2);
        }
    }
}
