package y2;

import androidx.media3.common.a;
import java.util.Collections;
import java.util.List;
import v1.s0;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class l implements m {
    private final List a;

    /* renamed from: b, reason: collision with root package name */
    private final s0[] f14727b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14728c;

    /* renamed from: d, reason: collision with root package name */
    private int f14729d;

    /* renamed from: e, reason: collision with root package name */
    private int f14730e;

    /* renamed from: f, reason: collision with root package name */
    private long f14731f = -9223372036854775807L;

    public l(List list) {
        this.a = list;
        this.f14727b = new s0[list.size()];
    }

    private boolean b(b0 b0Var, int i4) {
        if (b0Var.a() == 0) {
            return false;
        }
        if (b0Var.H() != i4) {
            this.f14728c = false;
        }
        this.f14729d--;
        return this.f14728c;
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        if (this.f14728c) {
            if (this.f14729d != 2 || b(b0Var, 32)) {
                if (this.f14729d != 1 || b(b0Var, 0)) {
                    int f4 = b0Var.f();
                    int a = b0Var.a();
                    for (s0 s0Var : this.f14727b) {
                        b0Var.U(f4);
                        s0Var.e(b0Var, a);
                    }
                    this.f14730e += a;
                }
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14728c = false;
        this.f14731f = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        for (int i4 = 0; i4 < this.f14727b.length; i4++) {
            k0.a aVar = (k0.a) this.a.get(i4);
            dVar.a();
            s0 d3 = tVar.d(dVar.c(), 3);
            d3.b(new a.b().a0(dVar.b()).o0("application/dvbsubs").b0(Collections.singletonList(aVar.f14718c)).e0(aVar.a).K());
            this.f14727b[i4] = d3;
        }
    }

    @Override // y2.m
    public void e(boolean z4) {
        if (this.f14728c) {
            y0.a.g(this.f14731f != -9223372036854775807L);
            for (s0 s0Var : this.f14727b) {
                s0Var.a(this.f14731f, 1, this.f14730e, 0, null);
            }
            this.f14728c = false;
        }
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        if ((i4 & 4) == 0) {
            return;
        }
        this.f14728c = true;
        this.f14731f = j2;
        this.f14730e = 0;
        this.f14729d = 2;
    }
}
