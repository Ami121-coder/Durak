package androidx.media3.exoplayer.drm;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.drm.m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Charsets;
import e1.s3;
import f1.d0;
import i1.q;
import i1.r;
import i1.s;
import i1.t;
import i1.u;
import i1.v;
import i1.w;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class n implements m {

    /* renamed from: d, reason: collision with root package name */
    public static final m.c f6450d = new r();
    private final UUID a;

    /* renamed from: b, reason: collision with root package name */
    private final MediaDrm f6451b;

    /* renamed from: c, reason: collision with root package name */
    private int f6452c;

    /* loaded from: classes.dex */
    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return w.a(mediaDrm, str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, s3 s3Var) {
            LogSessionId logSessionId;
            LogSessionId a = s3Var.a();
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            if (d0.a(a, logSessionId)) {
                return;
            }
            v.a(u.a(y0.a.e(t.a(mediaDrm, bArr))), a);
        }
    }

    private n(UUID uuid) {
        y0.a.e(uuid);
        y0.a.b(!v0.g.f13925b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.f6451b = mediaDrm;
        this.f6452c = 1;
        if (v0.g.f13927d.equals(uuid) && C()) {
            w(mediaDrm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i4, int i5, byte[] bArr2) {
        bVar.a(this, bArr, i4, i5, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m B(UUID uuid) {
        try {
            return D(uuid);
        } catch (UnsupportedDrmException unused) {
            y0.n.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new k();
        }
    }

    private static boolean C() {
        return "ASUS_Z00AD".equals(n0.d);
    }

    public static n D(UUID uuid) {
        try {
            return new n(uuid);
        } catch (UnsupportedSchemeException e4) {
            throw new UnsupportedDrmException(1, e4);
        } catch (Exception e5) {
            throw new UnsupportedDrmException(2, e5);
        }
    }

    private boolean E() {
        return n0.a < 21 && v0.g.f13927d.equals(this.a) && "L3".equals(x("securityLevel"));
    }

    private static byte[] p(byte[] bArr) {
        b0 b0Var = new b0(bArr);
        int u2 = b0Var.u();
        short w2 = b0Var.w();
        short w4 = b0Var.w();
        if (w2 != 1 || w4 != 1) {
            y0.n.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short w5 = b0Var.w();
        Charset charset = Charsets.UTF_16LE;
        String F = b0Var.F(w5, charset);
        if (F.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = F.indexOf("</DATA>");
        if (indexOf == -1) {
            y0.n.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = F.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + F.substring(indexOf);
        int i4 = u2 + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i4);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i4);
        allocate.putShort(w2);
        allocate.putShort(w4);
        allocate.putShort((short) (str.length() * 2));
        allocate.put(str.getBytes(charset));
        return allocate.array();
    }

    private String q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (n0.a >= 33 && "https://default.url".equals(str)) {
            String x4 = x("version");
            if (Objects.equals(x4, "1.2") || Objects.equals(x4, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return v0.g.f13926c.equals(uuid) ? androidx.media3.exoplayer.drm.a.a(bArr) : bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        if ("AFTT".equals(r0) == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] s(java.util.UUID r3, byte[] r4) {
        /*
            java.util.UUID r0 = v0.g.f13928e
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = m2.o.e(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = p(r4)
            byte[] r4 = m2.o.a(r0, r4)
        L18:
            int r1 = y0.n0.a
            r2 = 23
            if (r1 >= r2) goto L26
            java.util.UUID r1 = v0.g.f13927d
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L58
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = y0.n0.c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5f
            java.lang.String r0 = y0.n0.d
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L58
            java.lang.String r1 = "AFTT"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5f
        L58:
            byte[] r3 = m2.o.e(r4, r3)
            if (r3 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.n.s(java.util.UUID, byte[]):byte[]");
    }

    private static String t(UUID uuid, String str) {
        return (n0.a < 26 && v0.g.f13926c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID u(UUID uuid) {
        return (n0.a >= 27 || !v0.g.f13926c.equals(uuid)) ? uuid : v0.g.f13925b;
    }

    private static void w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData y(UUID uuid, List list) {
        if (!v0.g.f13927d.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (n0.a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i5);
                byte[] bArr = (byte[]) y0.a.e(schemeData2.f5680f);
                if (n0.c(schemeData2.f5679e, schemeData.f5679e) && n0.c(schemeData2.f5678d, schemeData.f5678d) && m2.o.c(bArr)) {
                    i4 += bArr.length;
                }
            }
            byte[] bArr2 = new byte[i4];
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                byte[] bArr3 = (byte[]) y0.a.e(((DrmInitData.SchemeData) list.get(i7)).f5680f);
                int length = bArr3.length;
                System.arraycopy(bArr3, 0, bArr2, i6, length);
                i6 += length;
            }
            return schemeData.b(bArr2);
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i8);
            int g4 = m2.o.g((byte[]) y0.a.e(schemeData3.f5680f));
            int i9 = n0.a;
            if (i9 < 23 && g4 == 0) {
                return schemeData3;
            }
            if (i9 >= 23 && g4 == 1) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    private boolean z() {
        if (!this.a.equals(v0.g.f13927d)) {
            return this.a.equals(v0.g.f13926c);
        }
        String x4 = x("version");
        return (x4.startsWith("v5.") || x4.startsWith("14.") || x4.startsWith("15.") || x4.startsWith("16.0")) ? false : true;
    }

    @Override // androidx.media3.exoplayer.drm.m
    public Map a(byte[] bArr) {
        return this.f6451b.queryKeyStatus(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public m.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f6451b.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void c(byte[] bArr, s3 s3Var) {
        if (n0.a >= 31) {
            try {
                a.b(this.f6451b, bArr, s3Var);
            } catch (UnsupportedOperationException unused) {
                y0.n.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] d() {
        return this.f6451b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void e(byte[] bArr, byte[] bArr2) {
        this.f6451b.restoreKeys(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void f(byte[] bArr) {
        this.f6451b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public int g() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.m
    public boolean i(byte[] bArr, String str) {
        boolean z4;
        MediaCrypto mediaCrypto;
        if (n0.a < 31 || !z()) {
            MediaCrypto mediaCrypto2 = null;
            try {
                mediaCrypto = new MediaCrypto(this.a, bArr);
            } catch (MediaCryptoException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                z4 = mediaCrypto.requiresSecureDecoderComponent(str);
                mediaCrypto.release();
            } catch (MediaCryptoException unused2) {
                mediaCrypto2 = mediaCrypto;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                z4 = true;
                if (z4) {
                }
            } catch (Throwable th2) {
                th = th2;
                mediaCrypto2 = mediaCrypto;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            }
        } else {
            z4 = a.a(this.f6451b, str);
        }
        return (z4 || E()) ? false : true;
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void j(byte[] bArr) {
        this.f6451b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public byte[] k(byte[] bArr, byte[] bArr2) {
        if (v0.g.f13926c.equals(this.a)) {
            bArr2 = androidx.media3.exoplayer.drm.a.b(bArr2);
        }
        return this.f6451b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public void l(m.b bVar) {
        this.f6451b.setOnEventListener(bVar == null ? null : new s(this, bVar));
    }

    @Override // androidx.media3.exoplayer.drm.m
    public m.a m(byte[] bArr, List list, int i4, HashMap hashMap) {
        DrmInitData.SchemeData schemeData;
        byte[] bArr2;
        String str;
        if (list != null) {
            schemeData = y(this.a, list);
            bArr2 = s(this.a, (byte[]) y0.a.e(schemeData.f5680f));
            str = t(this.a, schemeData.f5679e);
        } else {
            schemeData = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f6451b.getKeyRequest(bArr, bArr2, str, i4, hashMap);
        byte[] r4 = r(this.a, keyRequest.getData());
        String q4 = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(q4) && schemeData != null && !TextUtils.isEmpty(schemeData.f5678d)) {
            q4 = schemeData.f5678d;
        }
        return new m.a(r4, q4, n0.a >= 23 ? keyRequest.getRequestType() : RecyclerView.UNDEFINED_DURATION);
    }

    @Override // androidx.media3.exoplayer.drm.m
    public synchronized void release() {
        int i4 = this.f6452c - 1;
        this.f6452c = i4;
        if (i4 == 0) {
            this.f6451b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public q h(byte[] bArr) {
        return new q(u(this.a), bArr, E());
    }

    public String x(String str) {
        return this.f6451b.getPropertyString(str);
    }
}
