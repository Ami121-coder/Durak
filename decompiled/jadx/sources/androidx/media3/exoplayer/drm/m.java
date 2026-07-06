package androidx.media3.exoplayer.drm;

import e1.s3;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface m {

    /* loaded from: classes.dex */
    public static final class a {
        private final byte[] a;

        /* renamed from: b, reason: collision with root package name */
        private final String f6447b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6448c;

        public a(byte[] bArr, String str, int i4) {
            this.a = bArr;
            this.f6447b = str;
            this.f6448c = i4;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.f6447b;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(m mVar, byte[] bArr, int i4, int i5, byte[] bArr2);
    }

    /* loaded from: classes.dex */
    public interface c {
        m a(UUID uuid);
    }

    /* loaded from: classes.dex */
    public static final class d {
        private final byte[] a;

        /* renamed from: b, reason: collision with root package name */
        private final String f6449b;

        public d(byte[] bArr, String str) {
            this.a = bArr;
            this.f6449b = str;
        }

        public byte[] a() {
            return this.a;
        }

        public String b() {
            return this.f6449b;
        }
    }

    Map a(byte[] bArr);

    d b();

    void c(byte[] bArr, s3 s3Var);

    byte[] d();

    void e(byte[] bArr, byte[] bArr2);

    void f(byte[] bArr);

    int g();

    d1.b h(byte[] bArr);

    boolean i(byte[] bArr, String str);

    void j(byte[] bArr);

    byte[] k(byte[] bArr, byte[] bArr2);

    void l(b bVar);

    a m(byte[] bArr, List list, int i4, HashMap hashMap);

    void release();
}
