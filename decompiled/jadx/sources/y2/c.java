package y2;

import androidx.media3.common.a;
import v1.b;
import v1.s0;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class c implements m {
    private final y0.a0 a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f14625b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14626c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14627d;

    /* renamed from: e, reason: collision with root package name */
    private String f14628e;

    /* renamed from: f, reason: collision with root package name */
    private s0 f14629f;

    /* renamed from: g, reason: collision with root package name */
    private int f14630g;

    /* renamed from: h, reason: collision with root package name */
    private int f14631h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14632i;

    /* renamed from: j, reason: collision with root package name */
    private long f14633j;

    /* renamed from: k, reason: collision with root package name */
    private a f14634k;

    /* renamed from: l, reason: collision with root package name */
    private int f14635l;

    /* renamed from: m, reason: collision with root package name */
    private long f14636m;

    public c() {
        this(null, 0);
    }

    public c(String str, int i4) {
        y0.a0 a0Var = new y0.a0(new byte[128]);
        this.a = a0Var;
        this.f14625b = new b0(a0Var.a);
        this.f14630g = 0;
        this.f14636m = -9223372036854775807L;
        this.f14626c = str;
        this.f14627d = i4;
    }

    private boolean b(b0 b0Var, byte[] bArr, int i4) {
        int min = Math.min(b0Var.a(), i4 - this.f14631h);
        b0Var.l(bArr, this.f14631h, min);
        int i5 = this.f14631h + min;
        this.f14631h = i5;
        return i5 == i4;
    }

    private void g() {
        this.a.p(0);
        b.C0137b f4 = b.f(this.a);
        a aVar = this.f14634k;
        if (aVar == null || f4.f14144d != aVar.B || f4.f14143c != aVar.C || !n0.c(f4.a, aVar.f5726n)) {
            a.b j02 = new a.b().a0(this.f14628e).o0(f4.a).N(f4.f14144d).p0(f4.f14143c).e0(this.f14626c).m0(this.f14627d).j0(f4.f14147g);
            if ("audio/ac3".equals(f4.a)) {
                j02.M(f4.f14147g);
            }
            a K = j02.K();
            this.f14634k = K;
            this.f14629f.b(K);
        }
        this.f14635l = f4.f14145e;
        this.f14633j = (f4.f14146f * 1000000) / this.f14634k.C;
    }

    private boolean h(b0 b0Var) {
        while (true) {
            if (b0Var.a() <= 0) {
                return false;
            }
            if (this.f14632i) {
                int H = b0Var.H();
                if (H == 119) {
                    this.f14632i = false;
                    return true;
                }
                this.f14632i = H == 11;
            } else {
                this.f14632i = b0Var.H() == 11;
            }
        }
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14629f);
        while (b0Var.a() > 0) {
            int i4 = this.f14630g;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 == 2) {
                        int min = Math.min(b0Var.a(), this.f14635l - this.f14631h);
                        this.f14629f.e(b0Var, min);
                        int i5 = this.f14631h + min;
                        this.f14631h = i5;
                        if (i5 == this.f14635l) {
                            y0.a.g(this.f14636m != -9223372036854775807L);
                            this.f14629f.a(this.f14636m, 1, this.f14635l, 0, null);
                            this.f14636m += this.f14633j;
                            this.f14630g = 0;
                        }
                    }
                } else if (b(b0Var, this.f14625b.e(), 128)) {
                    g();
                    this.f14625b.U(0);
                    this.f14629f.e(this.f14625b, 128);
                    this.f14630g = 2;
                }
            } else if (h(b0Var)) {
                this.f14630g = 1;
                this.f14625b.e()[0] = 11;
                this.f14625b.e()[1] = 119;
                this.f14631h = 2;
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14630g = 0;
        this.f14631h = 0;
        this.f14632i = false;
        this.f14636m = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14628e = dVar.b();
        this.f14629f = tVar.d(dVar.c(), 1);
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14636m = j2;
    }
}
