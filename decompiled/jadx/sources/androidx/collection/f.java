package androidx.collection;

/* loaded from: classes.dex */
public class f implements Cloneable {

    /* renamed from: f, reason: collision with root package name */
    private static final Object f3150f = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f3151b;

    /* renamed from: c, reason: collision with root package name */
    private long[] f3152c;

    /* renamed from: d, reason: collision with root package name */
    private Object[] f3153d;

    /* renamed from: e, reason: collision with root package name */
    private int f3154e;

    public f() {
        this(10);
    }

    public f(int i4) {
        this.f3151b = false;
        if (i4 == 0) {
            this.f3152c = d.f3145b;
            this.f3153d = d.f3146c;
        } else {
            int f4 = d.f(i4);
            this.f3152c = new long[f4];
            this.f3153d = new Object[f4];
        }
    }

    private void e() {
        int i4 = this.f3154e;
        long[] jArr = this.f3152c;
        Object[] objArr = this.f3153d;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != f3150f) {
                if (i6 != i5) {
                    jArr[i5] = jArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.f3151b = false;
        this.f3154e = i5;
    }

    public void b(long j2, Object obj) {
        int i4 = this.f3154e;
        if (i4 != 0 && j2 <= this.f3152c[i4 - 1]) {
            j(j2, obj);
            return;
        }
        if (this.f3151b && i4 >= this.f3152c.length) {
            e();
        }
        int i5 = this.f3154e;
        if (i5 >= this.f3152c.length) {
            int f4 = d.f(i5 + 1);
            long[] jArr = new long[f4];
            Object[] objArr = new Object[f4];
            long[] jArr2 = this.f3152c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f3153d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3152c = jArr;
            this.f3153d = objArr;
        }
        this.f3152c[i5] = j2;
        this.f3153d[i5] = obj;
        this.f3154e = i5 + 1;
    }

    public void c() {
        int i4 = this.f3154e;
        Object[] objArr = this.f3153d;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f3154e = 0;
        this.f3151b = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public f clone() {
        try {
            f fVar = (f) super.clone();
            fVar.f3152c = (long[]) this.f3152c.clone();
            fVar.f3153d = (Object[]) this.f3153d.clone();
            return fVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public Object f(long j2) {
        return g(j2, null);
    }

    public Object g(long j2, Object obj) {
        Object obj2;
        int b2 = d.b(this.f3152c, this.f3154e, j2);
        return (b2 < 0 || (obj2 = this.f3153d[b2]) == f3150f) ? obj : obj2;
    }

    public int h(long j2) {
        if (this.f3151b) {
            e();
        }
        return d.b(this.f3152c, this.f3154e, j2);
    }

    public long i(int i4) {
        if (this.f3151b) {
            e();
        }
        return this.f3152c[i4];
    }

    public void j(long j2, Object obj) {
        int b2 = d.b(this.f3152c, this.f3154e, j2);
        if (b2 >= 0) {
            this.f3153d[b2] = obj;
            return;
        }
        int i4 = ~b2;
        int i5 = this.f3154e;
        if (i4 < i5) {
            Object[] objArr = this.f3153d;
            if (objArr[i4] == f3150f) {
                this.f3152c[i4] = j2;
                objArr[i4] = obj;
                return;
            }
        }
        if (this.f3151b && i5 >= this.f3152c.length) {
            e();
            i4 = ~d.b(this.f3152c, this.f3154e, j2);
        }
        int i6 = this.f3154e;
        if (i6 >= this.f3152c.length) {
            int f4 = d.f(i6 + 1);
            long[] jArr = new long[f4];
            Object[] objArr2 = new Object[f4];
            long[] jArr2 = this.f3152c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f3153d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3152c = jArr;
            this.f3153d = objArr2;
        }
        int i7 = this.f3154e;
        if (i7 - i4 != 0) {
            long[] jArr3 = this.f3152c;
            int i8 = i4 + 1;
            System.arraycopy(jArr3, i4, jArr3, i8, i7 - i4);
            Object[] objArr4 = this.f3153d;
            System.arraycopy(objArr4, i4, objArr4, i8, this.f3154e - i4);
        }
        this.f3152c[i4] = j2;
        this.f3153d[i4] = obj;
        this.f3154e++;
    }

    public void k(long j2) {
        int b2 = d.b(this.f3152c, this.f3154e, j2);
        if (b2 >= 0) {
            Object[] objArr = this.f3153d;
            Object obj = objArr[b2];
            Object obj2 = f3150f;
            if (obj != obj2) {
                objArr[b2] = obj2;
                this.f3151b = true;
            }
        }
    }

    public void l(int i4) {
        Object[] objArr = this.f3153d;
        Object obj = objArr[i4];
        Object obj2 = f3150f;
        if (obj != obj2) {
            objArr[i4] = obj2;
            this.f3151b = true;
        }
    }

    public int m() {
        if (this.f3151b) {
            e();
        }
        return this.f3154e;
    }

    public Object n(int i4) {
        if (this.f3151b) {
            e();
        }
        return this.f3153d[i4];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3154e * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3154e; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(i(i4));
            sb.append('=');
            Object n4 = n(i4);
            if (n4 != this) {
                sb.append(n4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
