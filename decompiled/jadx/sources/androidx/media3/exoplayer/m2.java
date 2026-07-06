package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.exoplayer.source.r;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m2 {

    /* renamed from: u, reason: collision with root package name */
    private static final r.b f6556u = new r.b(new Object());
    public final v0.b0 a;

    /* renamed from: b, reason: collision with root package name */
    public final r.b f6557b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6558c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6559d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6560e;

    /* renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f6561f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6562g;

    /* renamed from: h, reason: collision with root package name */
    public final n1.y f6563h;

    /* renamed from: i, reason: collision with root package name */
    public final q1.e0 f6564i;

    /* renamed from: j, reason: collision with root package name */
    public final List f6565j;

    /* renamed from: k, reason: collision with root package name */
    public final r.b f6566k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f6567l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6568m;

    /* renamed from: n, reason: collision with root package name */
    public final int f6569n;

    /* renamed from: o, reason: collision with root package name */
    public final v0.v f6570o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f6571p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f6572q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f6573r;

    /* renamed from: s, reason: collision with root package name */
    public volatile long f6574s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f6575t;

    public m2(v0.b0 b0Var, r.b bVar, long j2, long j4, int i4, ExoPlaybackException exoPlaybackException, boolean z4, n1.y yVar, q1.e0 e0Var, List list, r.b bVar2, boolean z5, int i5, int i6, v0.v vVar, long j5, long j6, long j7, long j8, boolean z6) {
        this.a = b0Var;
        this.f6557b = bVar;
        this.f6558c = j2;
        this.f6559d = j4;
        this.f6560e = i4;
        this.f6561f = exoPlaybackException;
        this.f6562g = z4;
        this.f6563h = yVar;
        this.f6564i = e0Var;
        this.f6565j = list;
        this.f6566k = bVar2;
        this.f6567l = z5;
        this.f6568m = i5;
        this.f6569n = i6;
        this.f6570o = vVar;
        this.f6572q = j5;
        this.f6573r = j6;
        this.f6574s = j7;
        this.f6575t = j8;
        this.f6571p = z6;
    }

    public static m2 k(q1.e0 e0Var) {
        v0.b0 b0Var = v0.b0.a;
        r.b bVar = f6556u;
        return new m2(b0Var, bVar, -9223372036854775807L, 0L, 1, null, false, n1.y.f12849d, e0Var, ImmutableList.of(), bVar, false, 1, 0, v0.v.f14109d, 0L, 0L, 0L, 0L, false);
    }

    public static r.b l() {
        return f6556u;
    }

    public m2 a() {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, m(), SystemClock.elapsedRealtime(), this.f6571p);
    }

    public m2 b(boolean z4) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, z4, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 c(r.b bVar) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, bVar, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 d(r.b bVar, long j2, long j4, long j5, long j6, n1.y yVar, q1.e0 e0Var, List list) {
        return new m2(this.a, bVar, j4, j5, this.f6560e, this.f6561f, this.f6562g, yVar, e0Var, list, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, j6, j2, SystemClock.elapsedRealtime(), this.f6571p);
    }

    public m2 e(boolean z4, int i4, int i5) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, z4, i4, i5, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 f(ExoPlaybackException exoPlaybackException) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, exoPlaybackException, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 g(v0.v vVar) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, vVar, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 h(int i4) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, i4, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public m2 i(boolean z4) {
        return new m2(this.a, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, z4);
    }

    public m2 j(v0.b0 b0Var) {
        return new m2(b0Var, this.f6557b, this.f6558c, this.f6559d, this.f6560e, this.f6561f, this.f6562g, this.f6563h, this.f6564i, this.f6565j, this.f6566k, this.f6567l, this.f6568m, this.f6569n, this.f6570o, this.f6572q, this.f6573r, this.f6574s, this.f6575t, this.f6571p);
    }

    public long m() {
        long j2;
        long j4;
        if (!n()) {
            return this.f6574s;
        }
        do {
            j2 = this.f6575t;
            j4 = this.f6574s;
        } while (j2 != this.f6575t);
        return y0.n0.G0(y0.n0.j1(j4) + (((float) (SystemClock.elapsedRealtime() - j2)) * this.f6570o.a));
    }

    public boolean n() {
        return this.f6560e == 3 && this.f6567l && this.f6569n == 0;
    }

    public void o(long j2) {
        this.f6574s = j2;
        this.f6575t = SystemClock.elapsedRealtime();
    }
}
