package m2;

import androidx.media3.common.DrmInitData;
import v1.s0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class h$b {
    public final s0 a;

    /* renamed from: d, reason: collision with root package name */
    public v f12730d;

    /* renamed from: e, reason: collision with root package name */
    public d f12731e;

    /* renamed from: f, reason: collision with root package name */
    public int f12732f;

    /* renamed from: g, reason: collision with root package name */
    public int f12733g;

    /* renamed from: h, reason: collision with root package name */
    public int f12734h;

    /* renamed from: i, reason: collision with root package name */
    public int f12735i;

    /* renamed from: l, reason: collision with root package name */
    private boolean f12738l;

    /* renamed from: b, reason: collision with root package name */
    public final u f12728b = new u();

    /* renamed from: c, reason: collision with root package name */
    public final b0 f12729c = new b0();

    /* renamed from: j, reason: collision with root package name */
    private final b0 f12736j = new b0(1);

    /* renamed from: k, reason: collision with root package name */
    private final b0 f12737k = new b0();

    public h$b(s0 s0Var, v vVar, d dVar) {
        this.a = s0Var;
        this.f12730d = vVar;
        this.f12731e = dVar;
        j(vVar, dVar);
    }

    public int c() {
        int i4 = !this.f12738l ? this.f12730d.f12790g[this.f12732f] : this.f12728b.f12777k[this.f12732f] ? 1 : 0;
        return g() != null ? i4 | 1073741824 : i4;
    }

    public long d() {
        return !this.f12738l ? this.f12730d.f12786c[this.f12732f] : this.f12728b.f12773g[this.f12734h];
    }

    public long e() {
        return !this.f12738l ? this.f12730d.f12789f[this.f12732f] : this.f12728b.c(this.f12732f);
    }

    public int f() {
        return !this.f12738l ? this.f12730d.f12787d[this.f12732f] : this.f12728b.f12775i[this.f12732f];
    }

    public t g() {
        if (!this.f12738l) {
            return null;
        }
        int i4 = ((d) n0.h(this.f12728b.a)).a;
        t tVar = this.f12728b.f12780n;
        if (tVar == null) {
            tVar = this.f12730d.a.a(i4);
        }
        if (tVar == null || !tVar.a) {
            return null;
        }
        return tVar;
    }

    public boolean h() {
        this.f12732f++;
        if (!this.f12738l) {
            return false;
        }
        int i4 = this.f12733g + 1;
        this.f12733g = i4;
        int[] iArr = this.f12728b.f12774h;
        int i5 = this.f12734h;
        if (i4 != iArr[i5]) {
            return true;
        }
        this.f12734h = i5 + 1;
        this.f12733g = 0;
        return false;
    }

    public int i(int i4, int i5) {
        b0 b0Var;
        t g4 = g();
        if (g4 == null) {
            return 0;
        }
        int i6 = g4.f12766d;
        if (i6 != 0) {
            b0Var = this.f12728b.f12781o;
        } else {
            byte[] bArr = (byte[]) n0.h(g4.f12767e);
            this.f12737k.S(bArr, bArr.length);
            b0 b0Var2 = this.f12737k;
            i6 = bArr.length;
            b0Var = b0Var2;
        }
        boolean g5 = this.f12728b.g(this.f12732f);
        boolean z4 = g5 || i5 != 0;
        this.f12736j.e()[0] = (byte) ((z4 ? 128 : 0) | i6);
        this.f12736j.U(0);
        this.a.c(this.f12736j, 1, 1);
        this.a.c(b0Var, i6, 1);
        if (!z4) {
            return i6 + 1;
        }
        if (!g5) {
            this.f12729c.Q(8);
            byte[] e4 = this.f12729c.e();
            e4[0] = 0;
            e4[1] = 1;
            e4[2] = (byte) ((i5 >> 8) & 255);
            e4[3] = (byte) (i5 & 255);
            e4[4] = (byte) ((i4 >> 24) & 255);
            e4[5] = (byte) ((i4 >> 16) & 255);
            e4[6] = (byte) ((i4 >> 8) & 255);
            e4[7] = (byte) (i4 & 255);
            this.a.c(this.f12729c, 8, 1);
            return i6 + 9;
        }
        b0 b0Var3 = this.f12728b.f12781o;
        int N = b0Var3.N();
        b0Var3.V(-2);
        int i7 = (N * 6) + 2;
        if (i5 != 0) {
            this.f12729c.Q(i7);
            byte[] e5 = this.f12729c.e();
            b0Var3.l(e5, 0, i7);
            int i8 = (((e5[2] & 255) << 8) | (e5[3] & 255)) + i5;
            e5[2] = (byte) ((i8 >> 8) & 255);
            e5[3] = (byte) (i8 & 255);
            b0Var3 = this.f12729c;
        }
        this.a.c(b0Var3, i7, 1);
        return i6 + 1 + i7;
    }

    public void j(v vVar, d dVar) {
        this.f12730d = vVar;
        this.f12731e = dVar;
        this.a.b(vVar.a.f12758f);
        k();
    }

    public void k() {
        this.f12728b.f();
        this.f12732f = 0;
        this.f12734h = 0;
        this.f12733g = 0;
        this.f12735i = 0;
        this.f12738l = false;
    }

    public void l(long j2) {
        int i4 = this.f12732f;
        while (true) {
            u uVar = this.f12728b;
            if (i4 >= uVar.f12772f || uVar.c(i4) > j2) {
                return;
            }
            if (this.f12728b.f12777k[i4]) {
                this.f12735i = i4;
            }
            i4++;
        }
    }

    public void m() {
        t g4 = g();
        if (g4 == null) {
            return;
        }
        b0 b0Var = this.f12728b.f12781o;
        int i4 = g4.f12766d;
        if (i4 != 0) {
            b0Var.V(i4);
        }
        if (this.f12728b.g(this.f12732f)) {
            b0Var.V(b0Var.N() * 6);
        }
    }

    public void n(DrmInitData drmInitData) {
        t a = this.f12730d.a.a(((d) n0.h(this.f12728b.a)).a);
        this.a.b(this.f12730d.a.f12758f.a().U(drmInitData.c(a != null ? a.f12764b : null)).K());
    }
}
