package y2;

import androidx.media3.common.a;
import com.badlogic.gdx.graphics.GL20;
import java.util.Arrays;
import java.util.Collections;
import v1.a;
import v1.s0;
import y0.a;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class i implements m {

    /* renamed from: w, reason: collision with root package name */
    private static final byte[] f14674w = {73, 68, 51};
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private final y0.a0 f14675b;

    /* renamed from: c, reason: collision with root package name */
    private final b0 f14676c;

    /* renamed from: d, reason: collision with root package name */
    private final String f14677d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14678e;

    /* renamed from: f, reason: collision with root package name */
    private String f14679f;

    /* renamed from: g, reason: collision with root package name */
    private s0 f14680g;

    /* renamed from: h, reason: collision with root package name */
    private s0 f14681h;

    /* renamed from: i, reason: collision with root package name */
    private int f14682i;

    /* renamed from: j, reason: collision with root package name */
    private int f14683j;

    /* renamed from: k, reason: collision with root package name */
    private int f14684k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14685l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f14686m;

    /* renamed from: n, reason: collision with root package name */
    private int f14687n;

    /* renamed from: o, reason: collision with root package name */
    private int f14688o;

    /* renamed from: p, reason: collision with root package name */
    private int f14689p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f14690q;

    /* renamed from: r, reason: collision with root package name */
    private long f14691r;

    /* renamed from: s, reason: collision with root package name */
    private int f14692s;

    /* renamed from: t, reason: collision with root package name */
    private long f14693t;

    /* renamed from: u, reason: collision with root package name */
    private s0 f14694u;

    /* renamed from: v, reason: collision with root package name */
    private long f14695v;

    public i(boolean z4) {
        this(z4, null, 0);
    }

    public i(boolean z4, String str, int i4) {
        this.f14675b = new y0.a0(new byte[7]);
        this.f14676c = new b0(Arrays.copyOf(f14674w, 10));
        s();
        this.f14687n = -1;
        this.f14688o = -1;
        this.f14691r = -9223372036854775807L;
        this.f14693t = -9223372036854775807L;
        this.a = z4;
        this.f14677d = str;
        this.f14678e = i4;
    }

    private void b() {
        a.e(this.f14680g);
        n0.h(this.f14694u);
        n0.h(this.f14681h);
    }

    private void g(b0 b0Var) {
        if (b0Var.a() == 0) {
            return;
        }
        this.f14675b.a[0] = b0Var.e()[b0Var.f()];
        this.f14675b.p(2);
        int h4 = this.f14675b.h(4);
        int i4 = this.f14688o;
        if (i4 != -1 && h4 != i4) {
            q();
            return;
        }
        if (!this.f14686m) {
            this.f14686m = true;
            this.f14687n = this.f14689p;
            this.f14688o = h4;
        }
        t();
    }

    private boolean h(b0 b0Var, int i4) {
        b0Var.U(i4 + 1);
        if (!w(b0Var, this.f14675b.a, 1)) {
            return false;
        }
        this.f14675b.p(4);
        int h4 = this.f14675b.h(1);
        int i5 = this.f14687n;
        if (i5 != -1 && h4 != i5) {
            return false;
        }
        if (this.f14688o != -1) {
            if (!w(b0Var, this.f14675b.a, 1)) {
                return true;
            }
            this.f14675b.p(2);
            if (this.f14675b.h(4) != this.f14688o) {
                return false;
            }
            b0Var.U(i4 + 2);
        }
        if (!w(b0Var, this.f14675b.a, 4)) {
            return true;
        }
        this.f14675b.p(14);
        int h5 = this.f14675b.h(13);
        if (h5 < 7) {
            return false;
        }
        byte[] e4 = b0Var.e();
        int g4 = b0Var.g();
        int i6 = i4 + h5;
        if (i6 >= g4) {
            return true;
        }
        byte b2 = e4[i6];
        if (b2 == -1) {
            int i7 = i6 + 1;
            if (i7 == g4) {
                return true;
            }
            return l((byte) -1, e4[i7]) && ((e4[i7] & 8) >> 3) == h4;
        }
        if (b2 != 73) {
            return false;
        }
        int i8 = i6 + 1;
        if (i8 == g4) {
            return true;
        }
        if (e4[i8] != 68) {
            return false;
        }
        int i9 = i6 + 2;
        return i9 == g4 || e4[i9] == 51;
    }

    private boolean i(b0 b0Var, byte[] bArr, int i4) {
        int min = Math.min(b0Var.a(), i4 - this.f14683j);
        b0Var.l(bArr, this.f14683j, min);
        int i5 = this.f14683j + min;
        this.f14683j = i5;
        return i5 == i4;
    }

    private void j(b0 b0Var) {
        byte[] e4 = b0Var.e();
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        while (f4 < g4) {
            int i4 = f4 + 1;
            byte b2 = e4[f4];
            int i5 = b2 & 255;
            if (this.f14684k == 512 && l((byte) -1, (byte) i5) && (this.f14686m || h(b0Var, f4 - 1))) {
                this.f14689p = (b2 & 8) >> 3;
                this.f14685l = (b2 & 1) == 0;
                if (this.f14686m) {
                    t();
                } else {
                    r();
                }
                b0Var.U(i4);
                return;
            }
            int i6 = this.f14684k;
            int i7 = i5 | i6;
            if (i7 == 329) {
                this.f14684k = GL20.GL_SRC_COLOR;
            } else if (i7 == 511) {
                this.f14684k = 512;
            } else if (i7 == 836) {
                this.f14684k = 1024;
            } else if (i7 == 1075) {
                u();
                b0Var.U(i4);
                return;
            } else if (i6 != 256) {
                this.f14684k = 256;
            }
            f4 = i4;
        }
        b0Var.U(f4);
    }

    private boolean l(byte b2, byte b5) {
        return m(((b2 & 255) << 8) | (b5 & 255));
    }

    public static boolean m(int i4) {
        return (i4 & 65526) == 65520;
    }

    private void n() {
        this.f14675b.p(0);
        if (this.f14690q) {
            this.f14675b.r(10);
        } else {
            int i4 = 2;
            int h4 = this.f14675b.h(2) + 1;
            if (h4 != 2) {
                y0.n.h("AdtsReader", "Detected audio object type: " + h4 + ", but assuming AAC LC.");
            } else {
                i4 = h4;
            }
            this.f14675b.r(5);
            byte[] a = v1.a.a(i4, this.f14688o, this.f14675b.h(3));
            a.b e4 = v1.a.e(a);
            androidx.media3.common.a K = new a.b().a0(this.f14679f).o0("audio/mp4a-latm").O(e4.f14135c).N(e4.f14134b).p0(e4.a).b0(Collections.singletonList(a)).e0(this.f14677d).m0(this.f14678e).K();
            this.f14691r = 1024000000 / K.C;
            this.f14680g.b(K);
            this.f14690q = true;
        }
        this.f14675b.r(4);
        int h5 = this.f14675b.h(13);
        int i5 = h5 - 7;
        if (this.f14685l) {
            i5 = h5 - 9;
        }
        v(this.f14680g, this.f14691r, 0, i5);
    }

    private void o() {
        this.f14681h.e(this.f14676c, 10);
        this.f14676c.U(6);
        v(this.f14681h, 0L, 10, this.f14676c.G() + 10);
    }

    private void p(b0 b0Var) {
        int min = Math.min(b0Var.a(), this.f14692s - this.f14683j);
        this.f14694u.e(b0Var, min);
        int i4 = this.f14683j + min;
        this.f14683j = i4;
        if (i4 == this.f14692s) {
            y0.a.g(this.f14693t != -9223372036854775807L);
            this.f14694u.a(this.f14693t, 1, this.f14692s, 0, null);
            this.f14693t += this.f14695v;
            s();
        }
    }

    private void q() {
        this.f14686m = false;
        s();
    }

    private void r() {
        this.f14682i = 1;
        this.f14683j = 0;
    }

    private void s() {
        this.f14682i = 0;
        this.f14683j = 0;
        this.f14684k = 256;
    }

    private void t() {
        this.f14682i = 3;
        this.f14683j = 0;
    }

    private void u() {
        this.f14682i = 2;
        this.f14683j = f14674w.length;
        this.f14692s = 0;
        this.f14676c.U(0);
    }

    private void v(s0 s0Var, long j2, int i4, int i5) {
        this.f14682i = 4;
        this.f14683j = i4;
        this.f14694u = s0Var;
        this.f14695v = j2;
        this.f14692s = i5;
    }

    private boolean w(b0 b0Var, byte[] bArr, int i4) {
        if (b0Var.a() < i4) {
            return false;
        }
        b0Var.l(bArr, 0, i4);
        return true;
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        b();
        while (b0Var.a() > 0) {
            int i4 = this.f14682i;
            if (i4 == 0) {
                j(b0Var);
            } else if (i4 == 1) {
                g(b0Var);
            } else if (i4 != 2) {
                if (i4 == 3) {
                    if (i(b0Var, this.f14675b.a, this.f14685l ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i4 != 4) {
                        throw new IllegalStateException();
                    }
                    p(b0Var);
                }
            } else if (i(b0Var, this.f14676c.e(), 10)) {
                o();
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14693t = -9223372036854775807L;
        q();
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14679f = dVar.b();
        s0 d3 = tVar.d(dVar.c(), 1);
        this.f14680g = d3;
        this.f14694u = d3;
        if (!this.a) {
            this.f14681h = new v1.n();
            return;
        }
        dVar.a();
        s0 d4 = tVar.d(dVar.c(), 5);
        this.f14681h = d4;
        d4.b(new a.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14693t = j2;
    }

    public long k() {
        return this.f14691r;
    }
}
