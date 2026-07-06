package b1;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import v0.s;

/* loaded from: classes.dex */
public final class h {
    public final Uri a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8685b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8686c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f8687d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f8688e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8689f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8690g;

    /* renamed from: h, reason: collision with root package name */
    public final long f8691h;

    /* renamed from: i, reason: collision with root package name */
    public final String f8692i;

    /* renamed from: j, reason: collision with root package name */
    public final int f8693j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f8694k;

    /* loaded from: classes.dex */
    public static final class b {
        private Uri a;

        /* renamed from: b, reason: collision with root package name */
        private long f8695b;

        /* renamed from: c, reason: collision with root package name */
        private int f8696c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f8697d;

        /* renamed from: e, reason: collision with root package name */
        private Map f8698e;

        /* renamed from: f, reason: collision with root package name */
        private long f8699f;

        /* renamed from: g, reason: collision with root package name */
        private long f8700g;

        /* renamed from: h, reason: collision with root package name */
        private String f8701h;

        /* renamed from: i, reason: collision with root package name */
        private int f8702i;

        /* renamed from: j, reason: collision with root package name */
        private Object f8703j;

        public b() {
            this.f8696c = 1;
            this.f8698e = Collections.emptyMap();
            this.f8700g = -1L;
        }

        private b(h hVar) {
            this.a = hVar.a;
            this.f8695b = hVar.f8685b;
            this.f8696c = hVar.f8686c;
            this.f8697d = hVar.f8687d;
            this.f8698e = hVar.f8688e;
            this.f8699f = hVar.f8690g;
            this.f8700g = hVar.f8691h;
            this.f8701h = hVar.f8692i;
            this.f8702i = hVar.f8693j;
            this.f8703j = hVar.f8694k;
        }

        public h a() {
            y0.a.j(this.a, "The uri must be set.");
            return new h(this.a, this.f8695b, this.f8696c, this.f8697d, this.f8698e, this.f8699f, this.f8700g, this.f8701h, this.f8702i, this.f8703j);
        }

        public b b(int i4) {
            this.f8702i = i4;
            return this;
        }

        public b c(byte[] bArr) {
            this.f8697d = bArr;
            return this;
        }

        public b d(int i4) {
            this.f8696c = i4;
            return this;
        }

        public b e(Map map) {
            this.f8698e = map;
            return this;
        }

        public b f(String str) {
            this.f8701h = str;
            return this;
        }

        public b g(long j2) {
            this.f8700g = j2;
            return this;
        }

        public b h(long j2) {
            this.f8699f = j2;
            return this;
        }

        public b i(Uri uri) {
            this.a = uri;
            return this;
        }

        public b j(String str) {
            this.a = Uri.parse(str);
            return this;
        }

        public b k(long j2) {
            this.f8695b = j2;
            return this;
        }
    }

    static {
        s.a("media3.datasource");
    }

    private h(Uri uri, long j2, int i4, byte[] bArr, Map map, long j4, long j5, String str, int i5, Object obj) {
        byte[] bArr2 = bArr;
        long j6 = j2 + j4;
        y0.a.a(j6 >= 0);
        y0.a.a(j4 >= 0);
        y0.a.a(j5 > 0 || j5 == -1);
        this.a = (Uri) y0.a.e(uri);
        this.f8685b = j2;
        this.f8686c = i4;
        this.f8687d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f8688e = Collections.unmodifiableMap(new HashMap(map));
        this.f8690g = j4;
        this.f8689f = j6;
        this.f8691h = j5;
        this.f8692i = str;
        this.f8693j = i5;
        this.f8694k = obj;
    }

    public static String c(int i4) {
        if (i4 == 1) {
            return "GET";
        }
        if (i4 == 2) {
            return "POST";
        }
        if (i4 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f8686c);
    }

    public boolean d(int i4) {
        return (this.f8693j & i4) == i4;
    }

    public h e(long j2) {
        long j4 = this.f8691h;
        return f(j2, j4 != -1 ? j4 - j2 : -1L);
    }

    public h f(long j2, long j4) {
        return (j2 == 0 && this.f8691h == j4) ? this : new h(this.a, this.f8685b, this.f8686c, this.f8687d, this.f8688e, this.f8690g + j2, j4, this.f8692i, this.f8693j, this.f8694k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.a + ", " + this.f8690g + ", " + this.f8691h + ", " + this.f8692i + ", " + this.f8693j + "]";
    }
}
