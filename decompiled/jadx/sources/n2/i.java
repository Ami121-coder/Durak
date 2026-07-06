package n2;

import v1.l0;
import v1.m0;
import v1.s;
import v1.s0;
import v1.t;
import y0.b0;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: b, reason: collision with root package name */
    private s0 f12886b;

    /* renamed from: c, reason: collision with root package name */
    private t f12887c;

    /* renamed from: d, reason: collision with root package name */
    private g f12888d;

    /* renamed from: e, reason: collision with root package name */
    private long f12889e;

    /* renamed from: f, reason: collision with root package name */
    private long f12890f;

    /* renamed from: g, reason: collision with root package name */
    private long f12891g;

    /* renamed from: h, reason: collision with root package name */
    private int f12892h;

    /* renamed from: i, reason: collision with root package name */
    private int f12893i;

    /* renamed from: k, reason: collision with root package name */
    private long f12895k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f12896l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f12897m;
    private final e a = new e();

    /* renamed from: j, reason: collision with root package name */
    private b f12894j = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        androidx.media3.common.a a;

        /* renamed from: b, reason: collision with root package name */
        g f12898b;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c implements g {
        private c() {
        }

        @Override // n2.g
        public long a(s sVar) {
            return -1L;
        }

        @Override // n2.g
        public m0 b() {
            return new m0.b(-9223372036854775807L);
        }

        @Override // n2.g
        public void c(long j2) {
        }
    }

    private void a() {
        y0.a.i(this.f12886b);
        n0.h(this.f12887c);
    }

    private boolean h(s sVar) {
        while (this.a.d(sVar)) {
            this.f12895k = sVar.getPosition() - this.f12890f;
            if (!i(this.a.c(), this.f12890f, this.f12894j)) {
                return true;
            }
            this.f12890f = sVar.getPosition();
        }
        this.f12892h = 3;
        return false;
    }

    private int j(s sVar) {
        if (!h(sVar)) {
            return -1;
        }
        androidx.media3.common.a aVar = this.f12894j.a;
        this.f12893i = aVar.C;
        if (!this.f12897m) {
            this.f12886b.b(aVar);
            this.f12897m = true;
        }
        g gVar = this.f12894j.f12898b;
        if (gVar != null) {
            this.f12888d = gVar;
        } else if (sVar.getLength() == -1) {
            this.f12888d = new c();
        } else {
            f b2 = this.a.b();
            this.f12888d = new n2.a(this, this.f12890f, sVar.getLength(), b2.f12879h + b2.f12880i, b2.f12874c, (b2.f12873b & 4) != 0);
        }
        this.f12892h = 2;
        this.a.f();
        return 0;
    }

    private int k(s sVar, l0 l0Var) {
        long a3 = this.f12888d.a(sVar);
        if (a3 >= 0) {
            l0Var.a = a3;
            return 1;
        }
        if (a3 < -1) {
            e(-(a3 + 2));
        }
        if (!this.f12896l) {
            this.f12887c.e((m0) y0.a.i(this.f12888d.b()));
            this.f12896l = true;
        }
        if (this.f12895k <= 0 && !this.a.d(sVar)) {
            this.f12892h = 3;
            return -1;
        }
        this.f12895k = 0L;
        b0 c2 = this.a.c();
        long f4 = f(c2);
        if (f4 >= 0) {
            long j2 = this.f12891g;
            if (j2 + f4 >= this.f12889e) {
                long b2 = b(j2);
                this.f12886b.e(c2, c2.g());
                this.f12886b.a(b2, 1, c2.g(), 0, null);
                this.f12889e = -1L;
            }
        }
        this.f12891g += f4;
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long b(long j2) {
        return (j2 * 1000000) / this.f12893i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long c(long j2) {
        return (this.f12893i * j2) / 1000000;
    }

    void d(t tVar, s0 s0Var) {
        this.f12887c = tVar;
        this.f12886b = s0Var;
        l(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(long j2) {
        this.f12891g = j2;
    }

    protected abstract long f(b0 b0Var);

    final int g(s sVar, l0 l0Var) {
        a();
        int i4 = this.f12892h;
        if (i4 == 0) {
            return j(sVar);
        }
        if (i4 == 1) {
            sVar.h((int) this.f12890f);
            this.f12892h = 2;
            return 0;
        }
        if (i4 == 2) {
            n0.h(this.f12888d);
            return k(sVar, l0Var);
        }
        if (i4 == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean i(b0 b0Var, long j2, b bVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(boolean z4) {
        if (z4) {
            this.f12894j = new b();
            this.f12890f = 0L;
            this.f12892h = 0;
        } else {
            this.f12892h = 1;
        }
        this.f12889e = -1L;
        this.f12891g = 0L;
    }

    final void m(long j2, long j4) {
        this.a.e();
        if (j2 == 0) {
            l(!this.f12896l);
        } else if (this.f12892h != 0) {
            this.f12889e = c(j4);
            ((g) n0.h(this.f12888d)).c(this.f12889e);
            this.f12892h = 2;
        }
    }
}
