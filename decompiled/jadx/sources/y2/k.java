package y2;

import androidx.media3.common.a;
import com.google.common.primitives.Ints;
import java.util.concurrent.atomic.AtomicInteger;
import v1.p;
import v1.s0;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class k implements m {
    private final b0 a;

    /* renamed from: c, reason: collision with root package name */
    private final String f14703c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14704d;

    /* renamed from: e, reason: collision with root package name */
    private String f14705e;

    /* renamed from: f, reason: collision with root package name */
    private s0 f14706f;

    /* renamed from: h, reason: collision with root package name */
    private int f14708h;

    /* renamed from: i, reason: collision with root package name */
    private int f14709i;

    /* renamed from: j, reason: collision with root package name */
    private long f14710j;

    /* renamed from: k, reason: collision with root package name */
    private a f14711k;

    /* renamed from: l, reason: collision with root package name */
    private int f14712l;

    /* renamed from: m, reason: collision with root package name */
    private int f14713m;

    /* renamed from: g, reason: collision with root package name */
    private int f14707g = 0;

    /* renamed from: p, reason: collision with root package name */
    private long f14716p = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicInteger f14702b = new AtomicInteger();

    /* renamed from: n, reason: collision with root package name */
    private int f14714n = -1;

    /* renamed from: o, reason: collision with root package name */
    private int f14715o = -1;

    public k(String str, int i4, int i5) {
        this.a = new b0(new byte[i5]);
        this.f14703c = str;
        this.f14704d = i4;
    }

    private boolean b(b0 b0Var, byte[] bArr, int i4) {
        int min = Math.min(b0Var.a(), i4 - this.f14708h);
        b0Var.l(bArr, this.f14708h, min);
        int i5 = this.f14708h + min;
        this.f14708h = i5;
        return i5 == i4;
    }

    private void g() {
        byte[] e4 = this.a.e();
        if (this.f14711k == null) {
            a h4 = v1.p.h(e4, this.f14705e, this.f14703c, this.f14704d, null);
            this.f14711k = h4;
            this.f14706f.b(h4);
        }
        this.f14712l = v1.p.b(e4);
        this.f14710j = Ints.checkedCast(n0.R0(v1.p.g(e4), this.f14711k.C));
    }

    private void h() {
        p.b i4 = v1.p.i(this.a.e());
        k(i4);
        this.f14712l = i4.f14257d;
        long j2 = i4.f14258e;
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        this.f14710j = j2;
    }

    private void i() {
        p.b k4 = v1.p.k(this.a.e(), this.f14702b);
        if (this.f14713m == 3) {
            k(k4);
        }
        this.f14712l = k4.f14257d;
        long j2 = k4.f14258e;
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        this.f14710j = j2;
    }

    private boolean j(b0 b0Var) {
        while (b0Var.a() > 0) {
            int i4 = this.f14709i << 8;
            this.f14709i = i4;
            int H = i4 | b0Var.H();
            this.f14709i = H;
            int c2 = v1.p.c(H);
            this.f14713m = c2;
            if (c2 != 0) {
                byte[] e4 = this.a.e();
                int i5 = this.f14709i;
                e4[0] = (byte) ((i5 >> 24) & 255);
                e4[1] = (byte) ((i5 >> 16) & 255);
                e4[2] = (byte) ((i5 >> 8) & 255);
                e4[3] = (byte) (i5 & 255);
                this.f14708h = 4;
                this.f14709i = 0;
                return true;
            }
        }
        return false;
    }

    private void k(p.b bVar) {
        int i4;
        int i5 = bVar.f14255b;
        if (i5 == -2147483647 || (i4 = bVar.f14256c) == -1) {
            return;
        }
        a aVar = this.f14711k;
        if (aVar != null && i4 == aVar.B && i5 == aVar.C && n0.c(bVar.a, aVar.f5726n)) {
            return;
        }
        a aVar2 = this.f14711k;
        a K = (aVar2 == null ? new a.b() : aVar2.a()).a0(this.f14705e).o0(bVar.a).N(bVar.f14256c).p0(bVar.f14255b).e0(this.f14703c).m0(this.f14704d).K();
        this.f14711k = K;
        this.f14706f.b(K);
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14706f);
        while (b0Var.a() > 0) {
            switch (this.f14707g) {
                case 0:
                    if (!j(b0Var)) {
                        break;
                    } else {
                        int i4 = this.f14713m;
                        if (i4 != 3 && i4 != 4) {
                            if (i4 != 1) {
                                this.f14707g = 2;
                                break;
                            } else {
                                this.f14707g = 1;
                                break;
                            }
                        } else {
                            this.f14707g = 4;
                            break;
                        }
                    }
                case 1:
                    if (!b(b0Var, this.a.e(), 18)) {
                        break;
                    } else {
                        g();
                        this.a.U(0);
                        this.f14706f.e(this.a, 18);
                        this.f14707g = 6;
                        break;
                    }
                case 2:
                    if (!b(b0Var, this.a.e(), 7)) {
                        break;
                    } else {
                        this.f14714n = v1.p.j(this.a.e());
                        this.f14707g = 3;
                        break;
                    }
                case 3:
                    if (!b(b0Var, this.a.e(), this.f14714n)) {
                        break;
                    } else {
                        h();
                        this.a.U(0);
                        this.f14706f.e(this.a, this.f14714n);
                        this.f14707g = 6;
                        break;
                    }
                case 4:
                    if (!b(b0Var, this.a.e(), 6)) {
                        break;
                    } else {
                        int l4 = v1.p.l(this.a.e());
                        this.f14715o = l4;
                        int i5 = this.f14708h;
                        if (i5 > l4) {
                            int i6 = i5 - l4;
                            this.f14708h = i5 - i6;
                            b0Var.U(b0Var.f() - i6);
                        }
                        this.f14707g = 5;
                        break;
                    }
                case 5:
                    if (!b(b0Var, this.a.e(), this.f14715o)) {
                        break;
                    } else {
                        i();
                        this.a.U(0);
                        this.f14706f.e(this.a, this.f14715o);
                        this.f14707g = 6;
                        break;
                    }
                case 6:
                    int min = Math.min(b0Var.a(), this.f14712l - this.f14708h);
                    this.f14706f.e(b0Var, min);
                    int i7 = this.f14708h + min;
                    this.f14708h = i7;
                    if (i7 == this.f14712l) {
                        y0.a.g(this.f14716p != -9223372036854775807L);
                        this.f14706f.a(this.f14716p, this.f14713m == 4 ? 0 : 1, this.f14712l, 0, null);
                        this.f14716p += this.f14710j;
                        this.f14707g = 0;
                        break;
                    } else {
                        break;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14707g = 0;
        this.f14708h = 0;
        this.f14709i = 0;
        this.f14716p = -9223372036854775807L;
        this.f14702b.set(0);
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14705e = dVar.b();
        this.f14706f = tVar.d(dVar.c(), 1);
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14716p = j2;
    }
}
