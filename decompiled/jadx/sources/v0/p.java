package v0;

/* loaded from: classes.dex */
public class p {
    public final h a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13968b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13969c;

    /* renamed from: d, reason: collision with root package name */
    public final float f13970d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13971e;

    /* loaded from: classes.dex */
    public static final class b {
        private h a;

        /* renamed from: b, reason: collision with root package name */
        private int f13972b;

        /* renamed from: c, reason: collision with root package name */
        private int f13973c;

        /* renamed from: d, reason: collision with root package name */
        private float f13974d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        private long f13975e;

        public b(h hVar, int i4, int i5) {
            this.a = hVar;
            this.f13972b = i4;
            this.f13973c = i5;
        }

        public p a() {
            return new p(this.a, this.f13972b, this.f13973c, this.f13974d, this.f13975e);
        }

        public b b(float f4) {
            this.f13974d = f4;
            return this;
        }
    }

    private p(h hVar, int i4, int i5, float f4, long j2) {
        y0.a.b(i4 > 0, "width must be positive, but is: " + i4);
        y0.a.b(i5 > 0, "height must be positive, but is: " + i5);
        this.a = hVar;
        this.f13968b = i4;
        this.f13969c = i5;
        this.f13970d = f4;
        this.f13971e = j2;
    }
}
