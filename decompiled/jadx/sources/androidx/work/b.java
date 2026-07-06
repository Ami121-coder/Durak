package androidx.work;

import android.os.Build;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: i, reason: collision with root package name */
    public static final b f8524i = new a().a();
    private NetworkType a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8525b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8526c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8527d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8528e;

    /* renamed from: f, reason: collision with root package name */
    private long f8529f;

    /* renamed from: g, reason: collision with root package name */
    private long f8530g;

    /* renamed from: h, reason: collision with root package name */
    private c f8531h;

    /* loaded from: classes.dex */
    public static final class a {
        boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        boolean f8532b = false;

        /* renamed from: c, reason: collision with root package name */
        NetworkType f8533c = NetworkType.NOT_REQUIRED;

        /* renamed from: d, reason: collision with root package name */
        boolean f8534d = false;

        /* renamed from: e, reason: collision with root package name */
        boolean f8535e = false;

        /* renamed from: f, reason: collision with root package name */
        long f8536f = -1;

        /* renamed from: g, reason: collision with root package name */
        long f8537g = -1;

        /* renamed from: h, reason: collision with root package name */
        c f8538h = new c();

        public b a() {
            return new b(this);
        }

        public a b(NetworkType networkType) {
            this.f8533c = networkType;
            return this;
        }
    }

    public b() {
        this.a = NetworkType.NOT_REQUIRED;
        this.f8529f = -1L;
        this.f8530g = -1L;
        this.f8531h = new c();
    }

    b(a aVar) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f8529f = -1L;
        this.f8530g = -1L;
        this.f8531h = new c();
        this.f8525b = aVar.a;
        int i4 = Build.VERSION.SDK_INT;
        this.f8526c = aVar.f8532b;
        this.a = aVar.f8533c;
        this.f8527d = aVar.f8534d;
        this.f8528e = aVar.f8535e;
        if (i4 >= 24) {
            this.f8531h = aVar.f8538h;
            this.f8529f = aVar.f8536f;
            this.f8530g = aVar.f8537g;
        }
    }

    public b(b bVar) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f8529f = -1L;
        this.f8530g = -1L;
        this.f8531h = new c();
        this.f8525b = bVar.f8525b;
        this.f8526c = bVar.f8526c;
        this.a = bVar.a;
        this.f8527d = bVar.f8527d;
        this.f8528e = bVar.f8528e;
        this.f8531h = bVar.f8531h;
    }

    public c a() {
        return this.f8531h;
    }

    public NetworkType b() {
        return this.a;
    }

    public long c() {
        return this.f8529f;
    }

    public long d() {
        return this.f8530g;
    }

    public boolean e() {
        return this.f8531h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f8525b == bVar.f8525b && this.f8526c == bVar.f8526c && this.f8527d == bVar.f8527d && this.f8528e == bVar.f8528e && this.f8529f == bVar.f8529f && this.f8530g == bVar.f8530g && this.a == bVar.a) {
            return this.f8531h.equals(bVar.f8531h);
        }
        return false;
    }

    public boolean f() {
        return this.f8527d;
    }

    public boolean g() {
        return this.f8525b;
    }

    public boolean h() {
        return this.f8526c;
    }

    public int hashCode() {
        int hashCode = ((((((((this.a.hashCode() * 31) + (this.f8525b ? 1 : 0)) * 31) + (this.f8526c ? 1 : 0)) * 31) + (this.f8527d ? 1 : 0)) * 31) + (this.f8528e ? 1 : 0)) * 31;
        long j2 = this.f8529f;
        int i4 = (hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j4 = this.f8530g;
        return ((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f8531h.hashCode();
    }

    public boolean i() {
        return this.f8528e;
    }

    public void j(c cVar) {
        this.f8531h = cVar;
    }

    public void k(NetworkType networkType) {
        this.a = networkType;
    }

    public void l(boolean z4) {
        this.f8527d = z4;
    }

    public void m(boolean z4) {
        this.f8525b = z4;
    }

    public void n(boolean z4) {
        this.f8526c = z4;
    }

    public void o(boolean z4) {
        this.f8528e = z4;
    }

    public void p(long j2) {
        this.f8529f = j2;
    }

    public void q(long j2) {
        this.f8530g = j2;
    }
}
