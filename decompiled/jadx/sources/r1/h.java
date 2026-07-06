package r1;

import java.util.Arrays;
import r1.b;
import y0.n0;

/* loaded from: classes.dex */
public final class h implements b {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private final int f13330b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13331c;

    /* renamed from: d, reason: collision with root package name */
    private int f13332d;

    /* renamed from: e, reason: collision with root package name */
    private int f13333e;

    /* renamed from: f, reason: collision with root package name */
    private int f13334f;

    /* renamed from: g, reason: collision with root package name */
    private a[] f13335g;

    public h(boolean z4, int i4) {
        this(z4, i4, 0);
    }

    public h(boolean z4, int i4, int i5) {
        y0.a.a(i4 > 0);
        y0.a.a(i5 >= 0);
        this.a = z4;
        this.f13330b = i4;
        this.f13334f = i5;
        this.f13335g = new a[i5 + 100];
        if (i5 <= 0) {
            this.f13331c = null;
            return;
        }
        this.f13331c = new byte[i5 * i4];
        for (int i6 = 0; i6 < i5; i6++) {
            this.f13335g[i6] = new a(this.f13331c, i6 * i4);
        }
    }

    @Override // r1.b
    public synchronized a a() {
        a aVar;
        try {
            this.f13333e++;
            int i4 = this.f13334f;
            if (i4 > 0) {
                a[] aVarArr = this.f13335g;
                int i5 = i4 - 1;
                this.f13334f = i5;
                aVar = (a) y0.a.e(aVarArr[i5]);
                this.f13335g[this.f13334f] = null;
            } else {
                aVar = new a(new byte[this.f13330b], 0);
                int i6 = this.f13333e;
                a[] aVarArr2 = this.f13335g;
                if (i6 > aVarArr2.length) {
                    this.f13335g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // r1.b
    public synchronized void b(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f13335g;
                int i4 = this.f13334f;
                this.f13334f = i4 + 1;
                aVarArr[i4] = aVar.a();
                this.f13333e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // r1.b
    public synchronized void c(a aVar) {
        a[] aVarArr = this.f13335g;
        int i4 = this.f13334f;
        this.f13334f = i4 + 1;
        aVarArr[i4] = aVar;
        this.f13333e--;
        notifyAll();
    }

    @Override // r1.b
    public synchronized void d() {
        try {
            int i4 = 0;
            int max = Math.max(0, n0.j(this.f13332d, this.f13330b) - this.f13333e);
            int i5 = this.f13334f;
            if (max >= i5) {
                return;
            }
            if (this.f13331c != null) {
                int i6 = i5 - 1;
                while (i4 <= i6) {
                    a aVar = (a) y0.a.e(this.f13335g[i4]);
                    if (aVar.a == this.f13331c) {
                        i4++;
                    } else {
                        a aVar2 = (a) y0.a.e(this.f13335g[i6]);
                        if (aVar2.a != this.f13331c) {
                            i6--;
                        } else {
                            a[] aVarArr = this.f13335g;
                            aVarArr[i4] = aVar2;
                            aVarArr[i6] = aVar;
                            i6--;
                            i4++;
                        }
                    }
                }
                max = Math.max(max, i4);
                if (max >= this.f13334f) {
                    return;
                }
            }
            Arrays.fill(this.f13335g, max, this.f13334f, (Object) null);
            this.f13334f = max;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r1.b
    public int e() {
        return this.f13330b;
    }

    public synchronized int f() {
        return this.f13333e * this.f13330b;
    }

    public synchronized void g() {
        if (this.a) {
            h(0);
        }
    }

    public synchronized void h(int i4) {
        boolean z4 = i4 < this.f13332d;
        this.f13332d = i4;
        if (z4) {
            d();
        }
    }
}
