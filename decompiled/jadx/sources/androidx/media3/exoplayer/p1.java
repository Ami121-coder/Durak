package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.r;
import e1.s3;

/* loaded from: classes.dex */
public interface p1 {

    /* loaded from: classes.dex */
    public static final class a {
        public final s3 a;

        /* renamed from: b, reason: collision with root package name */
        public final v0.b0 f6749b;

        /* renamed from: c, reason: collision with root package name */
        public final r.b f6750c;

        /* renamed from: d, reason: collision with root package name */
        public final long f6751d;

        /* renamed from: e, reason: collision with root package name */
        public final long f6752e;

        /* renamed from: f, reason: collision with root package name */
        public final float f6753f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f6754g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f6755h;

        /* renamed from: i, reason: collision with root package name */
        public final long f6756i;

        public a(s3 s3Var, v0.b0 b0Var, r.b bVar, long j2, long j4, float f4, boolean z4, boolean z5, long j5) {
            this.a = s3Var;
            this.f6749b = b0Var;
            this.f6750c = bVar;
            this.f6751d = j2;
            this.f6752e = j4;
            this.f6753f = f4;
            this.f6754g = z4;
            this.f6755h = z5;
            this.f6756i = j5;
        }
    }

    boolean a(a aVar);

    long b(s3 s3Var);

    void c(s3 s3Var);

    r1.b d();

    void e(s3 s3Var, v0.b0 b0Var, r.b bVar, q2[] q2VarArr, n1.y yVar, q1.y[] yVarArr);

    boolean f(a aVar);

    boolean g(s3 s3Var);

    void h(s3 s3Var);

    void i(s3 s3Var);
}
