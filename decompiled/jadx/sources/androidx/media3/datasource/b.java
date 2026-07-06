package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.datasource.a;
import androidx.media3.datasource.c;
import b1.h;
import b1.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import y0.n0;

/* loaded from: classes.dex */
public final class b implements androidx.media3.datasource.a {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final List f5943b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.a f5944c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.media3.datasource.a f5945d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.media3.datasource.a f5946e;

    /* renamed from: f, reason: collision with root package name */
    private androidx.media3.datasource.a f5947f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.media3.datasource.a f5948g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.media3.datasource.a f5949h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.media3.datasource.a f5950i;

    /* renamed from: j, reason: collision with root package name */
    private androidx.media3.datasource.a f5951j;

    /* renamed from: k, reason: collision with root package name */
    private androidx.media3.datasource.a f5952k;

    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0050a {
        private final Context a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0050a f5953b;

        /* renamed from: c, reason: collision with root package name */
        private n f5954c;

        public a(Context context) {
            this(context, new c.b());
        }

        public a(Context context, a.InterfaceC0050a interfaceC0050a) {
            this.a = context.getApplicationContext();
            this.f5953b = interfaceC0050a;
        }

        @Override // androidx.media3.datasource.a.InterfaceC0050a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b createDataSource() {
            b bVar = new b(this.a, this.f5953b.createDataSource());
            n nVar = this.f5954c;
            if (nVar != null) {
                bVar.addTransferListener(nVar);
            }
            return bVar;
        }
    }

    public b(Context context, androidx.media3.datasource.a aVar) {
        this.a = context.getApplicationContext();
        this.f5944c = (androidx.media3.datasource.a) y0.a.e(aVar);
    }

    private void k(androidx.media3.datasource.a aVar) {
        for (int i4 = 0; i4 < this.f5943b.size(); i4++) {
            aVar.addTransferListener((n) this.f5943b.get(i4));
        }
    }

    private androidx.media3.datasource.a l() {
        if (this.f5946e == null) {
            b1.a assetDataSource = new AssetDataSource(this.a);
            this.f5946e = assetDataSource;
            k(assetDataSource);
        }
        return this.f5946e;
    }

    private androidx.media3.datasource.a m() {
        if (this.f5947f == null) {
            b1.a contentDataSource = new ContentDataSource(this.a);
            this.f5947f = contentDataSource;
            k(contentDataSource);
        }
        return this.f5947f;
    }

    private androidx.media3.datasource.a n() {
        if (this.f5950i == null) {
            b1.a cVar = new b1.c();
            this.f5950i = cVar;
            k(cVar);
        }
        return this.f5950i;
    }

    private androidx.media3.datasource.a o() {
        if (this.f5945d == null) {
            b1.a fileDataSource = new FileDataSource();
            this.f5945d = fileDataSource;
            k(fileDataSource);
        }
        return this.f5945d;
    }

    private androidx.media3.datasource.a p() {
        if (this.f5951j == null) {
            b1.a rawResourceDataSource = new RawResourceDataSource(this.a);
            this.f5951j = rawResourceDataSource;
            k(rawResourceDataSource);
        }
        return this.f5951j;
    }

    private androidx.media3.datasource.a q() {
        if (this.f5948g == null) {
            try {
                androidx.media3.datasource.a aVar = (androidx.media3.datasource.a) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f5948g = aVar;
                k(aVar);
            } catch (ClassNotFoundException unused) {
                y0.n.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating RTMP extension", e4);
            }
            if (this.f5948g == null) {
                this.f5948g = this.f5944c;
            }
        }
        return this.f5948g;
    }

    private androidx.media3.datasource.a r() {
        if (this.f5949h == null) {
            b1.a udpDataSource = new UdpDataSource();
            this.f5949h = udpDataSource;
            k(udpDataSource);
        }
        return this.f5949h;
    }

    private void s(androidx.media3.datasource.a aVar, n nVar) {
        if (aVar != null) {
            aVar.addTransferListener(nVar);
        }
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(n nVar) {
        y0.a.e(nVar);
        this.f5944c.addTransferListener(nVar);
        this.f5943b.add(nVar);
        s(this.f5945d, nVar);
        s(this.f5946e, nVar);
        s(this.f5947f, nVar);
        s(this.f5948g, nVar);
        s(this.f5949h, nVar);
        s(this.f5950i, nVar);
        s(this.f5951j, nVar);
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        androidx.media3.datasource.a aVar = this.f5952k;
        if (aVar != null) {
            try {
                aVar.close();
            } finally {
                this.f5952k = null;
            }
        }
    }

    @Override // androidx.media3.datasource.a
    public Map getResponseHeaders() {
        androidx.media3.datasource.a aVar = this.f5952k;
        return aVar == null ? Collections.emptyMap() : aVar.getResponseHeaders();
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        androidx.media3.datasource.a aVar = this.f5952k;
        if (aVar == null) {
            return null;
        }
        return aVar.getUri();
    }

    @Override // androidx.media3.datasource.a
    public long open(h hVar) {
        y0.a.g(this.f5952k == null);
        String scheme = hVar.a.getScheme();
        if (n0.A0(hVar.a)) {
            String path = hVar.a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f5952k = o();
            } else {
                this.f5952k = l();
            }
        } else if ("asset".equals(scheme)) {
            this.f5952k = l();
        } else if ("content".equals(scheme)) {
            this.f5952k = m();
        } else if ("rtmp".equals(scheme)) {
            this.f5952k = q();
        } else if ("udp".equals(scheme)) {
            this.f5952k = r();
        } else if ("data".equals(scheme)) {
            this.f5952k = n();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f5952k = p();
        } else {
            this.f5952k = this.f5944c;
        }
        return this.f5952k.open(hVar);
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        return ((androidx.media3.datasource.a) y0.a.e(this.f5952k)).read(bArr, i4, i5);
    }
}
