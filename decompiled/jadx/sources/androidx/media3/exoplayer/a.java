package androidx.media3.exoplayer;

import android.util.Pair;
import v0.b0;

/* loaded from: classes.dex */
public abstract class a extends v0.b0 {

    /* renamed from: e, reason: collision with root package name */
    private final int f6065e;

    /* renamed from: f, reason: collision with root package name */
    private final n1.u f6066f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6067g;

    public a(boolean z4, n1.u uVar) {
        this.f6067g = z4;
        this.f6066f = uVar;
        this.f6065e = uVar.getLength();
    }

    private int B(int i4, boolean z4) {
        if (z4) {
            return this.f6066f.c(i4);
        }
        if (i4 < this.f6065e - 1) {
            return i4 + 1;
        }
        return -1;
    }

    private int C(int i4, boolean z4) {
        if (z4) {
            return this.f6066f.b(i4);
        }
        if (i4 > 0) {
            return i4 - 1;
        }
        return -1;
    }

    public static Object v(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object w(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    protected abstract int A(int i4);

    protected abstract v0.b0 D(int i4);

    @Override // v0.b0
    public int a(boolean z4) {
        if (this.f6065e == 0) {
            return -1;
        }
        if (this.f6067g) {
            z4 = false;
        }
        int f4 = z4 ? this.f6066f.f() : 0;
        while (D(f4).q()) {
            f4 = B(f4, z4);
            if (f4 == -1) {
                return -1;
            }
        }
        return A(f4) + D(f4).a(z4);
    }

    @Override // v0.b0
    public final int b(Object obj) {
        int b2;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object w2 = w(obj);
        Object v4 = v(obj);
        int s4 = s(w2);
        if (s4 == -1 || (b2 = D(s4).b(v4)) == -1) {
            return -1;
        }
        return z(s4) + b2;
    }

    @Override // v0.b0
    public int c(boolean z4) {
        int i4 = this.f6065e;
        if (i4 == 0) {
            return -1;
        }
        if (this.f6067g) {
            z4 = false;
        }
        int d3 = z4 ? this.f6066f.d() : i4 - 1;
        while (D(d3).q()) {
            d3 = C(d3, z4);
            if (d3 == -1) {
                return -1;
            }
        }
        return A(d3) + D(d3).c(z4);
    }

    @Override // v0.b0
    public int e(int i4, int i5, boolean z4) {
        if (this.f6067g) {
            if (i5 == 1) {
                i5 = 2;
            }
            z4 = false;
        }
        int u2 = u(i4);
        int A = A(u2);
        int e4 = D(u2).e(i4 - A, i5 != 2 ? i5 : 0, z4);
        if (e4 != -1) {
            return A + e4;
        }
        int B = B(u2, z4);
        while (B != -1 && D(B).q()) {
            B = B(B, z4);
        }
        if (B != -1) {
            return A(B) + D(B).a(z4);
        }
        if (i5 == 2) {
            return a(z4);
        }
        return -1;
    }

    @Override // v0.b0
    public final b0.b g(int i4, b0.b bVar, boolean z4) {
        int t4 = t(i4);
        int A = A(t4);
        D(t4).g(i4 - z(t4), bVar, z4);
        bVar.f13811c += A;
        if (z4) {
            bVar.f13810b = y(x(t4), y0.a.e(bVar.f13810b));
        }
        return bVar;
    }

    @Override // v0.b0
    public final b0.b h(Object obj, b0.b bVar) {
        Object w2 = w(obj);
        Object v4 = v(obj);
        int s4 = s(w2);
        int A = A(s4);
        D(s4).h(v4, bVar);
        bVar.f13811c += A;
        bVar.f13810b = obj;
        return bVar;
    }

    @Override // v0.b0
    public int l(int i4, int i5, boolean z4) {
        if (this.f6067g) {
            if (i5 == 1) {
                i5 = 2;
            }
            z4 = false;
        }
        int u2 = u(i4);
        int A = A(u2);
        int l4 = D(u2).l(i4 - A, i5 != 2 ? i5 : 0, z4);
        if (l4 != -1) {
            return A + l4;
        }
        int C = C(u2, z4);
        while (C != -1 && D(C).q()) {
            C = C(C, z4);
        }
        if (C != -1) {
            return A(C) + D(C).c(z4);
        }
        if (i5 == 2) {
            return c(z4);
        }
        return -1;
    }

    @Override // v0.b0
    public final Object m(int i4) {
        int t4 = t(i4);
        return y(x(t4), D(t4).m(i4 - z(t4)));
    }

    @Override // v0.b0
    public final b0.c o(int i4, b0.c cVar, long j2) {
        int u2 = u(i4);
        int A = A(u2);
        int z4 = z(u2);
        D(u2).o(i4 - A, cVar, j2);
        Object x4 = x(u2);
        if (!b0.c.f13816q.equals(cVar.a)) {
            x4 = y(x4, cVar.a);
        }
        cVar.a = x4;
        cVar.f13838n += z4;
        cVar.f13839o += z4;
        return cVar;
    }

    protected abstract int s(Object obj);

    protected abstract int t(int i4);

    protected abstract int u(int i4);

    protected abstract Object x(int i4);

    protected abstract int z(int i4);
}
