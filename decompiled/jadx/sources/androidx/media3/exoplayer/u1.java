package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u1 {
    public final r.b a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7106b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7107c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7108d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7109e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7110f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7111g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7112h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f7113i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1(r.b bVar, long j2, long j4, long j5, long j6, boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8 = true;
        y0.a.a(!z7 || z5);
        y0.a.a(!z6 || z5);
        if (z4 && (z5 || z6 || z7)) {
            z8 = false;
        }
        y0.a.a(z8);
        this.a = bVar;
        this.f7106b = j2;
        this.f7107c = j4;
        this.f7108d = j5;
        this.f7109e = j6;
        this.f7110f = z4;
        this.f7111g = z5;
        this.f7112h = z6;
        this.f7113i = z7;
    }

    public u1 a(long j2) {
        return j2 == this.f7107c ? this : new u1(this.a, this.f7106b, j2, this.f7108d, this.f7109e, this.f7110f, this.f7111g, this.f7112h, this.f7113i);
    }

    public u1 b(long j2) {
        return j2 == this.f7106b ? this : new u1(this.a, j2, this.f7107c, this.f7108d, this.f7109e, this.f7110f, this.f7111g, this.f7112h, this.f7113i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u1.class != obj.getClass()) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return this.f7106b == u1Var.f7106b && this.f7107c == u1Var.f7107c && this.f7108d == u1Var.f7108d && this.f7109e == u1Var.f7109e && this.f7110f == u1Var.f7110f && this.f7111g == u1Var.f7111g && this.f7112h == u1Var.f7112h && this.f7113i == u1Var.f7113i && y0.n0.c(this.a, u1Var.a);
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.a.hashCode()) * 31) + ((int) this.f7106b)) * 31) + ((int) this.f7107c)) * 31) + ((int) this.f7108d)) * 31) + ((int) this.f7109e)) * 31) + (this.f7110f ? 1 : 0)) * 31) + (this.f7111g ? 1 : 0)) * 31) + (this.f7112h ? 1 : 0)) * 31) + (this.f7113i ? 1 : 0);
    }
}
