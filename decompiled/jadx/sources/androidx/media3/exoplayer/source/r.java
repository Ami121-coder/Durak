package androidx.media3.exoplayer.source;

import android.os.Handler;
import e1.s3;
import p2.s;

/* loaded from: classes.dex */
public interface r {

    /* loaded from: classes.dex */
    public interface a {
        a a(s.a aVar);

        a b(boolean z4);

        a c(androidx.media3.exoplayer.upstream.b bVar);

        r d(v0.r rVar);

        a e(i1.o oVar);
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final Object a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7058b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7059c;

        /* renamed from: d, reason: collision with root package name */
        public final long f7060d;

        /* renamed from: e, reason: collision with root package name */
        public final int f7061e;

        public b(Object obj) {
            this(obj, -1L);
        }

        public b(Object obj, int i4, int i5, long j2) {
            this(obj, i4, i5, j2, -1);
        }

        private b(Object obj, int i4, int i5, long j2, int i6) {
            this.a = obj;
            this.f7058b = i4;
            this.f7059c = i5;
            this.f7060d = j2;
            this.f7061e = i6;
        }

        public b(Object obj, long j2) {
            this(obj, -1, -1, j2, -1);
        }

        public b(Object obj, long j2, int i4) {
            this(obj, -1, -1, j2, i4);
        }

        public b a(Object obj) {
            return this.a.equals(obj) ? this : new b(obj, this.f7058b, this.f7059c, this.f7060d, this.f7061e);
        }

        public boolean b() {
            return this.f7058b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && this.f7058b == bVar.f7058b && this.f7059c == bVar.f7059c && this.f7060d == bVar.f7060d && this.f7061e == bVar.f7061e;
        }

        public int hashCode() {
            return ((((((((527 + this.a.hashCode()) * 31) + this.f7058b) * 31) + this.f7059c) * 31) + ((int) this.f7060d)) * 31) + this.f7061e;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(r rVar, v0.b0 b0Var);
    }

    void a(c cVar, b1.n nVar, s3 s3Var);

    void b(Handler handler, s sVar);

    void c(s sVar);

    q d(b bVar, r1.b bVar2, long j2);

    v0.r e();

    void f(Handler handler, androidx.media3.exoplayer.drm.h hVar);

    void g(androidx.media3.exoplayer.drm.h hVar);

    void h(q qVar);

    void i(c cVar);

    void j(c cVar);

    void k(c cVar);

    void m();

    boolean n();

    v0.b0 o();

    void p(v0.r rVar);
}
