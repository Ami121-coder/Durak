package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.v;
import com.google.common.base.Function;
import com.google.common.base.Supplier;

/* loaded from: classes.dex */
public interface v extends v0.w {

    /* loaded from: classes.dex */
    public interface a {
        void C(boolean z4);

        void z(boolean z4);
    }

    /* loaded from: classes.dex */
    public static final class b {
        long A;
        boolean B;
        boolean C;
        Looper D;
        boolean E;
        boolean F;
        String G;
        boolean H;
        final Context a;

        /* renamed from: b, reason: collision with root package name */
        y0.d f7144b;

        /* renamed from: c, reason: collision with root package name */
        long f7145c;

        /* renamed from: d, reason: collision with root package name */
        Supplier f7146d;

        /* renamed from: e, reason: collision with root package name */
        Supplier f7147e;

        /* renamed from: f, reason: collision with root package name */
        Supplier f7148f;

        /* renamed from: g, reason: collision with root package name */
        Supplier f7149g;

        /* renamed from: h, reason: collision with root package name */
        Supplier f7150h;

        /* renamed from: i, reason: collision with root package name */
        Function f7151i;

        /* renamed from: j, reason: collision with root package name */
        Looper f7152j;

        /* renamed from: k, reason: collision with root package name */
        int f7153k;

        /* renamed from: l, reason: collision with root package name */
        v0.b f7154l;

        /* renamed from: m, reason: collision with root package name */
        boolean f7155m;

        /* renamed from: n, reason: collision with root package name */
        int f7156n;

        /* renamed from: o, reason: collision with root package name */
        boolean f7157o;

        /* renamed from: p, reason: collision with root package name */
        boolean f7158p;

        /* renamed from: q, reason: collision with root package name */
        boolean f7159q;

        /* renamed from: r, reason: collision with root package name */
        int f7160r;

        /* renamed from: s, reason: collision with root package name */
        int f7161s;

        /* renamed from: t, reason: collision with root package name */
        boolean f7162t;

        /* renamed from: u, reason: collision with root package name */
        v2 f7163u;

        /* renamed from: v, reason: collision with root package name */
        long f7164v;

        /* renamed from: w, reason: collision with root package name */
        long f7165w;

        /* renamed from: x, reason: collision with root package name */
        long f7166x;

        /* renamed from: y, reason: collision with root package name */
        o1 f7167y;

        /* renamed from: z, reason: collision with root package name */
        long f7168z;

        public b(final Context context) {
            this(context, new Supplier() { // from class: androidx.media3.exoplayer.w
                public final Object get() {
                    u2 g4;
                    g4 = v.b.g(context);
                    return g4;
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.x
                public final Object get() {
                    r.a h4;
                    h4 = v.b.h(context);
                    return h4;
                }
            });
        }

        private b(final Context context, Supplier supplier, Supplier supplier2) {
            this(context, supplier, supplier2, new Supplier() { // from class: androidx.media3.exoplayer.z
                public final Object get() {
                    q1.d0 i4;
                    i4 = v.b.i(context);
                    return i4;
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.a0
                public final Object get() {
                    return new r();
                }
            }, new Supplier() { // from class: androidx.media3.exoplayer.b0
                public final Object get() {
                    r1.e n4;
                    n4 = r1.j.n(context);
                    return n4;
                }
            }, new Function() { // from class: androidx.media3.exoplayer.c0
                public final Object apply(Object obj) {
                    return new e1.m1((y0.d) obj);
                }
            });
        }

        private b(Context context, Supplier supplier, Supplier supplier2, Supplier supplier3, Supplier supplier4, Supplier supplier5, Function function) {
            this.a = (Context) y0.a.e(context);
            this.f7146d = supplier;
            this.f7147e = supplier2;
            this.f7148f = supplier3;
            this.f7149g = supplier4;
            this.f7150h = supplier5;
            this.f7151i = function;
            this.f7152j = y0.n0.S();
            this.f7154l = v0.b.f13787g;
            this.f7156n = 0;
            this.f7160r = 1;
            this.f7161s = 0;
            this.f7162t = true;
            this.f7163u = v2.f7177g;
            this.f7164v = 5000L;
            this.f7165w = 15000L;
            this.f7166x = 3000L;
            this.f7167y = new q.b().a();
            this.f7144b = y0.d.a;
            this.f7168z = 500L;
            this.A = 2000L;
            this.C = true;
            this.G = "";
            this.f7153k = -1000;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ u2 g(Context context) {
            return new t(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ r.a h(Context context) {
            return new androidx.media3.exoplayer.source.i(context, (v1.x) new v1.m());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ q1.d0 i(Context context) {
            return new q1.n(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ u2 k(u2 u2Var) {
            return u2Var;
        }

        public v f() {
            y0.a.g(!this.E);
            this.E = true;
            return new y0(this, null);
        }

        public b l(final u2 u2Var) {
            y0.a.g(!this.E);
            y0.a.e(u2Var);
            this.f7146d = new Supplier() { // from class: androidx.media3.exoplayer.y
                public final Object get() {
                    u2 k4;
                    k4 = v.b.k(u2.this);
                    return k4;
                }
            };
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b, reason: collision with root package name */
        public static final c f7169b = new c(-9223372036854775807L);
        public final long a;

        public c(long j2) {
            this.a = j2;
        }
    }

    void r(androidx.media3.exoplayer.source.r rVar);

    void release();
}
