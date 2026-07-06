package v0;

import y0.n0;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f13956e = new b(0).e();

    /* renamed from: f, reason: collision with root package name */
    private static final String f13957f = n0.t0(0);

    /* renamed from: g, reason: collision with root package name */
    private static final String f13958g = n0.t0(1);

    /* renamed from: h, reason: collision with root package name */
    private static final String f13959h = n0.t0(2);

    /* renamed from: i, reason: collision with root package name */
    private static final String f13960i = n0.t0(3);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13961b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13962c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13963d;

    /* loaded from: classes.dex */
    public static final class b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private int f13964b;

        /* renamed from: c, reason: collision with root package name */
        private int f13965c;

        /* renamed from: d, reason: collision with root package name */
        private String f13966d;

        public b(int i4) {
            this.a = i4;
        }

        public l e() {
            y0.a.a(this.f13964b <= this.f13965c);
            return new l(this);
        }

        public b f(int i4) {
            this.f13965c = i4;
            return this;
        }

        public b g(int i4) {
            this.f13964b = i4;
            return this;
        }
    }

    private l(b bVar) {
        this.a = bVar.a;
        this.f13961b = bVar.f13964b;
        this.f13962c = bVar.f13965c;
        this.f13963d = bVar.f13966d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.a == lVar.a && this.f13961b == lVar.f13961b && this.f13962c == lVar.f13962c && n0.c(this.f13963d, lVar.f13963d);
    }

    public int hashCode() {
        int i4 = (((((527 + this.a) * 31) + this.f13961b) * 31) + this.f13962c) * 31;
        String str = this.f13963d;
        return i4 + (str == null ? 0 : str.hashCode());
    }
}
