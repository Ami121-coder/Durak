package y2;

import androidx.media3.common.a;
import v1.c;
import v1.s0;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class f implements m {
    private final y0.a0 a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f14649b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14650c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14651d;

    /* renamed from: e, reason: collision with root package name */
    private String f14652e;

    /* renamed from: f, reason: collision with root package name */
    private s0 f14653f;

    /* renamed from: g, reason: collision with root package name */
    private int f14654g;

    /* renamed from: h, reason: collision with root package name */
    private int f14655h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14656i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14657j;

    /* renamed from: k, reason: collision with root package name */
    private long f14658k;

    /* renamed from: l, reason: collision with root package name */
    private a f14659l;

    /* renamed from: m, reason: collision with root package name */
    private int f14660m;

    /* renamed from: n, reason: collision with root package name */
    private long f14661n;

    public f() {
        this(null, 0);
    }

    public f(String str, int i4) {
        y0.a0 a0Var = new y0.a0(new byte[16]);
        this.a = a0Var;
        this.f14649b = new b0(a0Var.a);
        this.f14654g = 0;
        this.f14655h = 0;
        this.f14656i = false;
        this.f14657j = false;
        this.f14661n = -9223372036854775807L;
        this.f14650c = str;
        this.f14651d = i4;
    }

    private boolean b(b0 b0Var, byte[] bArr, int i4) {
        int min = Math.min(b0Var.a(), i4 - this.f14655h);
        b0Var.l(bArr, this.f14655h, min);
        int i5 = this.f14655h + min;
        this.f14655h = i5;
        return i5 == i4;
    }

    private void g() {
        this.a.p(0);
        c.b d3 = v1.c.d(this.a);
        a aVar = this.f14659l;
        if (aVar == null || d3.f14161c != aVar.B || d3.f14160b != aVar.C || !"audio/ac4".equals(aVar.f5726n)) {
            a K = new a.b().a0(this.f14652e).o0("audio/ac4").N(d3.f14161c).p0(d3.f14160b).e0(this.f14650c).m0(this.f14651d).K();
            this.f14659l = K;
            this.f14653f.b(K);
        }
        this.f14660m = d3.f14162d;
        this.f14658k = (d3.f14163e * 1000000) / this.f14659l.C;
    }

    private boolean h(b0 b0Var) {
        int H;
        while (true) {
            if (b0Var.a() <= 0) {
                return false;
            }
            if (this.f14656i) {
                H = b0Var.H();
                this.f14656i = H == 172;
                if (H == 64 || H == 65) {
                    break;
                }
            } else {
                this.f14656i = b0Var.H() == 172;
            }
        }
        this.f14657j = H == 65;
        return true;
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14653f);
        while (b0Var.a() > 0) {
            int i4 = this.f14654g;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        int min = Math.min(b0Var.a(), this.f14660m - this.f14655h);
                        this.f14653f.e(b0Var, min);
                        int i5 = this.f14655h + min;
                        this.f14655h = i5;
                        if (i5 == this.f14660m) {
                            y0.a.g(this.f14661n != -9223372036854775807L);
                            this.f14653f.a(this.f14661n, 1, this.f14660m, 0, null);
                            this.f14661n += this.f14658k;
                            this.f14654g = 0;
                        }
                    }
                } else if (b(b0Var, this.f14649b.e(), 16)) {
                    g();
                    this.f14649b.U(0);
                    this.f14653f.e(this.f14649b, 16);
                    this.f14654g = 2;
                }
            } else if (h(b0Var)) {
                this.f14654g = 1;
                this.f14649b.e()[0] = -84;
                this.f14649b.e()[1] = (byte) (this.f14657j ? 65 : 64);
                this.f14655h = 2;
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14654g = 0;
        this.f14655h = 0;
        this.f14656i = false;
        this.f14657j = false;
        this.f14661n = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14652e = dVar.b();
        this.f14653f = tVar.d(dVar.c(), 1);
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14661n = j2;
    }
}
