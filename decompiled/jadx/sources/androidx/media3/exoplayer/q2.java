package androidx.media3.exoplayer;

import androidx.media3.exoplayer.n2;
import androidx.media3.exoplayer.source.r;
import e1.s3;

/* loaded from: classes.dex */
public interface q2 extends n2.b {

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void b();
    }

    void A(long j2);

    s1 B();

    void b();

    int c();

    void disable();

    void e(long j2, long j4);

    void f(androidx.media3.common.a[] aVarArr, n1.t tVar, long j2, long j4, r.b bVar);

    String getName();

    int getState();

    boolean h();

    void i(t2 t2Var, androidx.media3.common.a[] aVarArr, n1.t tVar, long j2, boolean z4, boolean z5, long j4, long j5, r.b bVar);

    boolean isEnded();

    boolean isReady();

    void j();

    void l();

    boolean n();

    long p(long j2, long j4);

    void q(v0.b0 b0Var);

    void r(int i4, s3 s3Var, y0.d dVar);

    void release();

    void reset();

    s2 s();

    void start();

    void stop();

    void v(float f4, float f5);

    n1.t y();

    long z();
}
