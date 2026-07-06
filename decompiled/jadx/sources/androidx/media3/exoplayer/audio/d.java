package androidx.media3.exoplayer.audio;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f6168d = new b().d();
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6169b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6170c;

    /* loaded from: classes.dex */
    public static final class b {
        private boolean a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f6171b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6172c;

        public d d() {
            if (this.a || !(this.f6171b || this.f6172c)) {
                return new d(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        public b e(boolean z4) {
            this.a = z4;
            return this;
        }

        public b f(boolean z4) {
            this.f6171b = z4;
            return this;
        }

        public b g(boolean z4) {
            this.f6172c = z4;
            return this;
        }
    }

    private d(b bVar) {
        this.a = bVar.a;
        this.f6169b = bVar.f6171b;
        this.f6170c = bVar.f6172c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && this.f6169b == dVar.f6169b && this.f6170c == dVar.f6170c;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.f6169b ? 1 : 0) << 1) + (this.f6170c ? 1 : 0);
    }
}
