package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.drm.m;
import b1.h;
import com.google.common.collect.ImmutableMap;
import com.google.common.io.ByteStreams;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import y0.n0;

/* loaded from: classes.dex */
public final class o implements p {
    private final a.InterfaceC0050a a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6453b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6454c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f6455d;

    public o(String str, boolean z4, a.InterfaceC0050a interfaceC0050a) {
        y0.a.a((z4 && TextUtils.isEmpty(str)) ? false : true);
        this.a = interfaceC0050a;
        this.f6453b = str;
        this.f6454c = z4;
        this.f6455d = new HashMap();
    }

    private static byte[] c(a.InterfaceC0050a interfaceC0050a, String str, byte[] bArr, Map map) {
        b1.l lVar = new b1.l(interfaceC0050a.createDataSource());
        b1.h a = new h.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i4 = 0;
        b1.h hVar = a;
        while (true) {
            try {
                b1.f fVar = new b1.f(lVar, hVar);
                try {
                    return ByteStreams.toByteArray(fVar);
                } catch (HttpDataSource$InvalidResponseCodeException e4) {
                    try {
                        String d3 = d(e4, i4);
                        if (d3 == null) {
                            throw e4;
                        }
                        i4++;
                        hVar = hVar.a().j(d3).a();
                    } finally {
                        n0.l(fVar);
                    }
                }
            } catch (Exception e5) {
                throw new MediaDrmCallbackException(a, (Uri) y0.a.e(lVar.l()), lVar.getResponseHeaders(), lVar.k(), e5);
            }
        }
    }

    private static String d(HttpDataSource$InvalidResponseCodeException httpDataSource$InvalidResponseCodeException, int i4) {
        Map<String, List<String>> map;
        List<String> list;
        int i5 = httpDataSource$InvalidResponseCodeException.responseCode;
        if ((i5 != 307 && i5 != 308) || i4 >= 5 || (map = httpDataSource$InvalidResponseCodeException.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] a(UUID uuid, m.a aVar) {
        String b2 = aVar.b();
        if (this.f6454c || TextUtils.isEmpty(b2)) {
            b2 = this.f6453b;
        }
        if (TextUtils.isEmpty(b2)) {
            h.b bVar = new h.b();
            Uri uri = Uri.EMPTY;
            throw new MediaDrmCallbackException(bVar.i(uri).a(), uri, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = v0.g.f13928e;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : v0.g.f13926c.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f6455d) {
            hashMap.putAll(this.f6455d);
        }
        return c(this.a, b2, aVar.a(), hashMap);
    }

    @Override // androidx.media3.exoplayer.drm.p
    public byte[] b(UUID uuid, m.d dVar) {
        return c(this.a, dVar.b() + "&signedRequest=" + n0.G(dVar.a()), null, Collections.emptyMap());
    }

    public void e(String str, String str2) {
        y0.a.e(str);
        y0.a.e(str2);
        synchronized (this.f6455d) {
            this.f6455d.put(str, str2);
        }
    }
}
