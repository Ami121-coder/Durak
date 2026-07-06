package x1;

import java.util.Arrays;
import v1.m0;
import v1.n0;
import v1.s;
import v1.s0;

/* loaded from: classes.dex */
final class e {
    protected final s0 a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14487b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14488c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14489d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14490e;

    /* renamed from: f, reason: collision with root package name */
    private int f14491f;

    /* renamed from: g, reason: collision with root package name */
    private int f14492g;

    /* renamed from: h, reason: collision with root package name */
    private int f14493h;

    /* renamed from: i, reason: collision with root package name */
    private int f14494i;

    /* renamed from: j, reason: collision with root package name */
    private int f14495j;

    /* renamed from: k, reason: collision with root package name */
    private long[] f14496k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f14497l;

    public e(int i4, int i5, long j2, int i6, s0 s0Var) {
        boolean z4 = true;
        if (i5 != 1 && i5 != 2) {
            z4 = false;
        }
        y0.a.a(z4);
        this.f14489d = j2;
        this.f14490e = i6;
        this.a = s0Var;
        this.f14487b = d(i4, i5 == 2 ? 1667497984 : 1651965952);
        this.f14488c = i5 == 2 ? d(i4, 1650720768) : -1;
        this.f14496k = new long[512];
        this.f14497l = new int[512];
    }

    private static int d(int i4, int i5) {
        return (((i4 % 10) + 48) << 8) | ((i4 / 10) + 48) | i5;
    }

    private long e(int i4) {
        return (this.f14489d * i4) / this.f14490e;
    }

    private n0 h(int i4) {
        return new n0(this.f14497l[i4] * g(), this.f14496k[i4]);
    }

    public void a() {
        this.f14493h++;
    }

    public void b(long j2) {
        if (this.f14495j == this.f14497l.length) {
            long[] jArr = this.f14496k;
            this.f14496k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f14497l;
            this.f14497l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f14496k;
        int i4 = this.f14495j;
        jArr2[i4] = j2;
        this.f14497l[i4] = this.f14494i;
        this.f14495j = i4 + 1;
    }

    public void c() {
        this.f14496k = Arrays.copyOf(this.f14496k, this.f14495j);
        this.f14497l = Arrays.copyOf(this.f14497l, this.f14495j);
    }

    public long f() {
        return e(this.f14493h);
    }

    public long g() {
        return e(1);
    }

    public m0.a i(long j2) {
        int g4 = (int) (j2 / g());
        int f4 = y0.n0.f(this.f14497l, g4, true, true);
        if (this.f14497l[f4] == g4) {
            return new m0.a(h(f4));
        }
        n0 h4 = h(f4);
        int i4 = f4 + 1;
        return i4 < this.f14496k.length ? new m0.a(h4, h(i4)) : new m0.a(h4);
    }

    public boolean j(int i4) {
        return this.f14487b == i4 || this.f14488c == i4;
    }

    public void k() {
        this.f14494i++;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f14497l, this.f14493h) >= 0;
    }

    public boolean m(s sVar) {
        int i4 = this.f14492g;
        int d3 = i4 - this.a.d(sVar, i4, false);
        this.f14492g = d3;
        boolean z4 = d3 == 0;
        if (z4) {
            if (this.f14491f > 0) {
                this.a.a(f(), l() ? 1 : 0, this.f14491f, 0, null);
            }
            a();
        }
        return z4;
    }

    public void n(int i4) {
        this.f14491f = i4;
        this.f14492g = i4;
    }

    public void o(long j2) {
        if (this.f14495j == 0) {
            this.f14493h = 0;
        } else {
            this.f14493h = this.f14497l[y0.n0.g(this.f14496k, j2, true, true)];
        }
    }
}
