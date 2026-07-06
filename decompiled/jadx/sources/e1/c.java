package e1;

import android.util.SparseArray;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.source.r;
import com.google.common.base.Objects;
import java.io.IOException;
import java.util.List;
import n1.i;
import n1.j;
import v0.b0;
import v0.e0;
import v0.h0;
import v0.l;
import v0.o;
import v0.v;
import v0.w;

/* loaded from: classes.dex */
public interface c {

    /* loaded from: classes.dex */
    public static final class a {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final b0 f8943b;

        /* renamed from: c, reason: collision with root package name */
        public final int f8944c;

        /* renamed from: d, reason: collision with root package name */
        public final r.b f8945d;

        /* renamed from: e, reason: collision with root package name */
        public final long f8946e;

        /* renamed from: f, reason: collision with root package name */
        public final b0 f8947f;

        /* renamed from: g, reason: collision with root package name */
        public final int f8948g;

        /* renamed from: h, reason: collision with root package name */
        public final r.b f8949h;

        /* renamed from: i, reason: collision with root package name */
        public final long f8950i;

        /* renamed from: j, reason: collision with root package name */
        public final long f8951j;

        public a(long j2, b0 b0Var, int i4, r.b bVar, long j4, b0 b0Var2, int i5, r.b bVar2, long j5, long j6) {
            this.a = j2;
            this.f8943b = b0Var;
            this.f8944c = i4;
            this.f8945d = bVar;
            this.f8946e = j4;
            this.f8947f = b0Var2;
            this.f8948g = i5;
            this.f8949h = bVar2;
            this.f8950i = j5;
            this.f8951j = j6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f8944c == aVar.f8944c && this.f8946e == aVar.f8946e && this.f8948g == aVar.f8948g && this.f8950i == aVar.f8950i && this.f8951j == aVar.f8951j && Objects.equal(this.f8943b, aVar.f8943b) && Objects.equal(this.f8945d, aVar.f8945d) && Objects.equal(this.f8947f, aVar.f8947f) && Objects.equal(this.f8949h, aVar.f8949h);
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Long.valueOf(this.a), this.f8943b, Integer.valueOf(this.f8944c), this.f8945d, Long.valueOf(this.f8946e), this.f8947f, Integer.valueOf(this.f8948g), this.f8949h, Long.valueOf(this.f8950i), Long.valueOf(this.f8951j)});
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private final o a;

        /* renamed from: b, reason: collision with root package name */
        private final SparseArray f8952b;

        public b(o oVar, SparseArray sparseArray) {
            this.a = oVar;
            SparseArray sparseArray2 = new SparseArray(oVar.c());
            for (int i4 = 0; i4 < oVar.c(); i4++) {
                int b2 = oVar.b(i4);
                sparseArray2.append(b2, (a) y0.a.e((a) sparseArray.get(b2)));
            }
            this.f8952b = sparseArray2;
        }

        public boolean a(int i4) {
            return this.a.a(i4);
        }

        public int b(int i4) {
            return this.a.b(i4);
        }

        public a c(int i4) {
            return (a) y0.a.e((a) this.f8952b.get(i4));
        }

        public int d() {
            return this.a.c();
        }
    }

    void A(a aVar, int i4, long j2);

    void B(a aVar, Metadata metadata);

    void C(a aVar, x0.b bVar);

    void D(a aVar, w.b bVar);

    void E(a aVar, boolean z4);

    void F(a aVar, int i4, boolean z4);

    void H(a aVar, int i4, long j2, long j4);

    void I(a aVar, l lVar);

    void J(a aVar);

    void K(a aVar, int i4);

    void L(a aVar, String str, long j2);

    void M(a aVar, boolean z4);

    void N(a aVar, androidx.media3.common.a aVar2, p pVar);

    void P(a aVar, boolean z4, int i4);

    void Q(a aVar, PlaybackException playbackException);

    void R(a aVar);

    void S(a aVar, long j2, int i4);

    void T(a aVar, androidx.media3.common.a aVar2, p pVar);

    void U(a aVar, i iVar, j jVar);

    void V(a aVar, List list);

    void W(a aVar, boolean z4);

    void X(a aVar, v vVar);

    void Y(a aVar, int i4, int i5, int i6, float f4);

    void Z(a aVar, androidx.media3.exoplayer.o oVar);

    void a(a aVar, AudioSink.a aVar2);

    void a0(a aVar, long j2);

    void b(a aVar);

    void b0(a aVar, int i4);

    void c(a aVar, int i4);

    void c0(a aVar, j jVar);

    void d(a aVar, String str);

    void d0(a aVar, String str, long j2, long j4);

    void e(a aVar, String str, long j2, long j4);

    void e0(w wVar, b bVar);

    void f(a aVar);

    void f0(a aVar, String str, long j2);

    void g(a aVar, Object obj, long j2);

    void h(a aVar, int i4);

    void h0(a aVar, float f4);

    void i(a aVar, String str);

    void i0(a aVar, androidx.media3.exoplayer.o oVar);

    void j(a aVar, w.e eVar, w.e eVar2, int i4);

    void j0(a aVar, Exception exc);

    void k(a aVar);

    void k0(a aVar, int i4);

    void l(a aVar, e0 e0Var);

    void l0(a aVar);

    void m(a aVar, i iVar, j jVar);

    void m0(a aVar, h0 h0Var);

    void n(a aVar, Exception exc);

    void n0(a aVar, Exception exc);

    void o(a aVar, v0.r rVar, int i4);

    void o0(a aVar, i iVar, j jVar, IOException iOException, boolean z4);

    void p(a aVar, androidx.media3.exoplayer.o oVar);

    void p0(a aVar, i iVar, j jVar);

    void q(a aVar, int i4, int i5);

    void q0(a aVar, androidx.media3.common.b bVar);

    void r(a aVar, boolean z4);

    void s(a aVar, AudioSink.a aVar2);

    void t(a aVar, int i4, long j2, long j4);

    void v(a aVar, j jVar);

    void w(a aVar, boolean z4, int i4);

    void x(a aVar, Exception exc);

    void y(a aVar, PlaybackException playbackException);

    void z(a aVar, androidx.media3.exoplayer.o oVar);
}
