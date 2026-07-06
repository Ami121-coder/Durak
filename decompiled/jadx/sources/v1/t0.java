package v1;

import v1.s0;

/* loaded from: classes.dex */
public final class t0 {
    private final byte[] a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    private boolean f14264b;

    /* renamed from: c, reason: collision with root package name */
    private int f14265c;

    /* renamed from: d, reason: collision with root package name */
    private long f14266d;

    /* renamed from: e, reason: collision with root package name */
    private int f14267e;

    /* renamed from: f, reason: collision with root package name */
    private int f14268f;

    /* renamed from: g, reason: collision with root package name */
    private int f14269g;

    public void a(s0 s0Var, s0.a aVar) {
        if (this.f14265c > 0) {
            s0Var.a(this.f14266d, this.f14267e, this.f14268f, this.f14269g, aVar);
            this.f14265c = 0;
        }
    }

    public void b() {
        this.f14264b = false;
        this.f14265c = 0;
    }

    public void c(s0 s0Var, long j2, int i4, int i5, int i6, s0.a aVar) {
        y0.a.h(this.f14269g <= i5 + i6, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f14264b) {
            int i7 = this.f14265c;
            int i8 = i7 + 1;
            this.f14265c = i8;
            if (i7 == 0) {
                this.f14266d = j2;
                this.f14267e = i4;
                this.f14268f = 0;
            }
            this.f14268f += i5;
            this.f14269g = i6;
            if (i8 >= 16) {
                a(s0Var, aVar);
            }
        }
    }

    public void d(s sVar) {
        if (this.f14264b) {
            return;
        }
        sVar.j(this.a, 0, 10);
        sVar.c();
        if (b.j(this.a) == 0) {
            return;
        }
        this.f14264b = true;
    }
}
