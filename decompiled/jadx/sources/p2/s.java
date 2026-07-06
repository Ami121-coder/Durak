package p2;

/* loaded from: classes.dex */
public interface s {

    /* loaded from: classes.dex */
    public interface a {
        public static final a a = new C0121a();

        /* renamed from: p2.s$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0121a implements a {
            C0121a() {
            }

            @Override // p2.s.a
            public boolean a(androidx.media3.common.a aVar) {
                return false;
            }

            @Override // p2.s.a
            public int b(androidx.media3.common.a aVar) {
                return 1;
            }

            @Override // p2.s.a
            public s c(androidx.media3.common.a aVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean a(androidx.media3.common.a aVar);

        int b(androidx.media3.common.a aVar);

        s c(androidx.media3.common.a aVar);
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: c, reason: collision with root package name */
        private static final b f13102c = new b(-9223372036854775807L, false);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f13103b;

        private b(long j2, boolean z4) {
            this.a = j2;
            this.f13103b = z4;
        }

        public static b b() {
            return f13102c;
        }

        public static b c(long j2) {
            return new b(j2, true);
        }
    }

    void a(byte[] bArr, int i4, int i5, b bVar, y0.h hVar);

    k b(byte[] bArr, int i4, int i5);

    int c();

    void reset();
}
