package y0;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class f0 {
    private long[] a;

    /* renamed from: b, reason: collision with root package name */
    private Object[] f14584b;

    /* renamed from: c, reason: collision with root package name */
    private int f14585c;

    /* renamed from: d, reason: collision with root package name */
    private int f14586d;

    public f0() {
        this(10);
    }

    public f0(int i4) {
        this.a = new long[i4];
        this.f14584b = f(i4);
    }

    private void b(long j2, Object obj) {
        int i4 = this.f14585c;
        int i5 = this.f14586d;
        Object[] objArr = this.f14584b;
        int length = (i4 + i5) % objArr.length;
        this.a[length] = j2;
        objArr[length] = obj;
        this.f14586d = i5 + 1;
    }

    private void d(long j2) {
        if (this.f14586d > 0) {
            if (j2 <= this.a[((this.f14585c + r0) - 1) % this.f14584b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f14584b.length;
        if (this.f14586d < length) {
            return;
        }
        int i4 = length * 2;
        long[] jArr = new long[i4];
        Object[] f4 = f(i4);
        int i5 = this.f14585c;
        int i6 = length - i5;
        System.arraycopy(this.a, i5, jArr, 0, i6);
        System.arraycopy(this.f14584b, this.f14585c, f4, 0, i6);
        int i7 = this.f14585c;
        if (i7 > 0) {
            System.arraycopy(this.a, 0, jArr, i6, i7);
            System.arraycopy(this.f14584b, 0, f4, i6, this.f14585c);
        }
        this.a = jArr;
        this.f14584b = f4;
        this.f14585c = 0;
    }

    private static Object[] f(int i4) {
        return new Object[i4];
    }

    private Object h(long j2, boolean z4) {
        Object obj = null;
        long j4 = Long.MAX_VALUE;
        while (this.f14586d > 0) {
            long j5 = j2 - this.a[this.f14585c];
            if (j5 < 0 && (z4 || (-j5) >= j4)) {
                break;
            }
            obj = k();
            j4 = j5;
        }
        return obj;
    }

    private Object k() {
        a.g(this.f14586d > 0);
        Object[] objArr = this.f14584b;
        int i4 = this.f14585c;
        Object obj = objArr[i4];
        objArr[i4] = null;
        this.f14585c = (i4 + 1) % objArr.length;
        this.f14586d--;
        return obj;
    }

    public synchronized void a(long j2, Object obj) {
        d(j2);
        e();
        b(j2, obj);
    }

    public synchronized void c() {
        this.f14585c = 0;
        this.f14586d = 0;
        Arrays.fill(this.f14584b, (Object) null);
    }

    public synchronized Object g(long j2) {
        return h(j2, false);
    }

    public synchronized Object i() {
        return this.f14586d == 0 ? null : k();
    }

    public synchronized Object j(long j2) {
        return h(j2, true);
    }

    public synchronized int l() {
        return this.f14586d;
    }
}
