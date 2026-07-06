package androidx.collection;

/* loaded from: classes.dex */
public class i implements Cloneable {

    /* renamed from: f, reason: collision with root package name */
    private static final Object f3162f = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f3163b;

    /* renamed from: c, reason: collision with root package name */
    private int[] f3164c;

    /* renamed from: d, reason: collision with root package name */
    private Object[] f3165d;

    /* renamed from: e, reason: collision with root package name */
    private int f3166e;

    public i() {
        this(10);
    }

    public i(int i4) {
        this.f3163b = false;
        if (i4 == 0) {
            this.f3164c = d.a;
            this.f3165d = d.f3146c;
        } else {
            int e4 = d.e(i4);
            this.f3164c = new int[e4];
            this.f3165d = new Object[e4];
        }
    }

    private void e() {
        int i4 = this.f3166e;
        int[] iArr = this.f3164c;
        Object[] objArr = this.f3165d;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            Object obj = objArr[i6];
            if (obj != f3162f) {
                if (i6 != i5) {
                    iArr[i5] = iArr[i6];
                    objArr[i5] = obj;
                    objArr[i6] = null;
                }
                i5++;
            }
        }
        this.f3163b = false;
        this.f3166e = i5;
    }

    public void b(int i4, Object obj) {
        int i5 = this.f3166e;
        if (i5 != 0 && i4 <= this.f3164c[i5 - 1]) {
            j(i4, obj);
            return;
        }
        if (this.f3163b && i5 >= this.f3164c.length) {
            e();
        }
        int i6 = this.f3166e;
        if (i6 >= this.f3164c.length) {
            int e4 = d.e(i6 + 1);
            int[] iArr = new int[e4];
            Object[] objArr = new Object[e4];
            int[] iArr2 = this.f3164c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f3165d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f3164c = iArr;
            this.f3165d = objArr;
        }
        this.f3164c[i6] = i4;
        this.f3165d[i6] = obj;
        this.f3166e = i6 + 1;
    }

    public void c() {
        int i4 = this.f3166e;
        Object[] objArr = this.f3165d;
        for (int i5 = 0; i5 < i4; i5++) {
            objArr[i5] = null;
        }
        this.f3166e = 0;
        this.f3163b = false;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public i clone() {
        try {
            i iVar = (i) super.clone();
            iVar.f3164c = (int[]) this.f3164c.clone();
            iVar.f3165d = (Object[]) this.f3165d.clone();
            return iVar;
        } catch (CloneNotSupportedException e4) {
            throw new AssertionError(e4);
        }
    }

    public Object f(int i4) {
        return g(i4, null);
    }

    public Object g(int i4, Object obj) {
        Object obj2;
        int a = d.a(this.f3164c, this.f3166e, i4);
        return (a < 0 || (obj2 = this.f3165d[a]) == f3162f) ? obj : obj2;
    }

    public int h(Object obj) {
        if (this.f3163b) {
            e();
        }
        for (int i4 = 0; i4 < this.f3166e; i4++) {
            if (this.f3165d[i4] == obj) {
                return i4;
            }
        }
        return -1;
    }

    public int i(int i4) {
        if (this.f3163b) {
            e();
        }
        return this.f3164c[i4];
    }

    public void j(int i4, Object obj) {
        int a = d.a(this.f3164c, this.f3166e, i4);
        if (a >= 0) {
            this.f3165d[a] = obj;
            return;
        }
        int i5 = ~a;
        int i6 = this.f3166e;
        if (i5 < i6) {
            Object[] objArr = this.f3165d;
            if (objArr[i5] == f3162f) {
                this.f3164c[i5] = i4;
                objArr[i5] = obj;
                return;
            }
        }
        if (this.f3163b && i6 >= this.f3164c.length) {
            e();
            i5 = ~d.a(this.f3164c, this.f3166e, i4);
        }
        int i7 = this.f3166e;
        if (i7 >= this.f3164c.length) {
            int e4 = d.e(i7 + 1);
            int[] iArr = new int[e4];
            Object[] objArr2 = new Object[e4];
            int[] iArr2 = this.f3164c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f3165d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f3164c = iArr;
            this.f3165d = objArr2;
        }
        int i8 = this.f3166e;
        if (i8 - i5 != 0) {
            int[] iArr3 = this.f3164c;
            int i9 = i5 + 1;
            System.arraycopy(iArr3, i5, iArr3, i9, i8 - i5);
            Object[] objArr4 = this.f3165d;
            System.arraycopy(objArr4, i5, objArr4, i9, this.f3166e - i5);
        }
        this.f3164c[i5] = i4;
        this.f3165d[i5] = obj;
        this.f3166e++;
    }

    public int k() {
        if (this.f3163b) {
            e();
        }
        return this.f3166e;
    }

    public Object l(int i4) {
        if (this.f3163b) {
            e();
        }
        return this.f3165d[i4];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3166e * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3166e; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(i(i4));
            sb.append('=');
            Object l4 = l(i4);
            if (l4 != this) {
                sb.append(l4);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
