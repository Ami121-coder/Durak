package y2;

import androidx.media3.common.a;
import v1.s0;
import y0.a;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class r implements m {

    /* renamed from: b, reason: collision with root package name */
    private s0 f14848b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14849c;

    /* renamed from: e, reason: collision with root package name */
    private int f14851e;

    /* renamed from: f, reason: collision with root package name */
    private int f14852f;
    private final b0 a = new b0(10);

    /* renamed from: d, reason: collision with root package name */
    private long f14850d = -9223372036854775807L;

    @Override // y2.m
    public void a(b0 b0Var) {
        a.i(this.f14848b);
        if (this.f14849c) {
            int a = b0Var.a();
            int i4 = this.f14852f;
            if (i4 < 10) {
                int min = Math.min(a, 10 - i4);
                System.arraycopy(b0Var.e(), b0Var.f(), this.a.e(), this.f14852f, min);
                if (this.f14852f + min == 10) {
                    this.a.U(0);
                    if (73 != this.a.H() || 68 != this.a.H() || 51 != this.a.H()) {
                        y0.n.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.f14849c = false;
                        return;
                    } else {
                        this.a.V(3);
                        this.f14851e = this.a.G() + 10;
                    }
                }
            }
            int min2 = Math.min(a, this.f14851e - this.f14852f);
            this.f14848b.e(b0Var, min2);
            this.f14852f += min2;
        }
    }

    @Override // y2.m
    public void c() {
        this.f14849c = false;
        this.f14850d = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        s0 d3 = tVar.d(dVar.c(), 5);
        this.f14848b = d3;
        d3.b(new a.b().a0(dVar.b()).o0("application/id3").K());
    }

    @Override // y2.m
    public void e(boolean z4) {
        int i4;
        y0.a.i(this.f14848b);
        if (this.f14849c && (i4 = this.f14851e) != 0 && this.f14852f == i4) {
            y0.a.g(this.f14850d != -9223372036854775807L);
            this.f14848b.a(this.f14850d, 1, this.f14851e, 0, null);
            this.f14849c = false;
        }
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        if ((i4 & 4) == 0) {
            return;
        }
        this.f14849c = true;
        this.f14850d = j2;
        this.f14851e = 0;
        this.f14852f = 0;
    }
}
