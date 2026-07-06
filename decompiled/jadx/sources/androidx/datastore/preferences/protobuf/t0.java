package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
final class t0 extends c implements RandomAccess {

    /* renamed from: e, reason: collision with root package name */
    private static final t0 f5087e = new t0(new Object[0], 0, false);

    /* renamed from: c, reason: collision with root package name */
    private Object[] f5088c;

    /* renamed from: d, reason: collision with root package name */
    private int f5089d;

    private t0(Object[] objArr, int i4, boolean z4) {
        super(z4);
        this.f5088c = objArr;
        this.f5089d = i4;
    }

    private static Object[] b(int i4) {
        return new Object[i4];
    }

    public static t0 d() {
        return f5087e;
    }

    private void e(int i4) {
        if (i4 < 0 || i4 >= this.f5089d) {
            throw new IndexOutOfBoundsException(f(i4));
        }
    }

    private String f(int i4) {
        return "Index:" + i4 + ", Size:" + this.f5089d;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i4, Object obj) {
        int i5;
        a();
        if (i4 < 0 || i4 > (i5 = this.f5089d)) {
            throw new IndexOutOfBoundsException(f(i4));
        }
        Object[] objArr = this.f5088c;
        if (i5 < objArr.length) {
            System.arraycopy(objArr, i4, objArr, i4 + 1, i5 - i4);
        } else {
            Object[] b2 = b(((i5 * 3) / 2) + 1);
            System.arraycopy(this.f5088c, 0, b2, 0, i4);
            System.arraycopy(this.f5088c, i4, b2, i4 + 1, this.f5089d - i4);
            this.f5088c = b2;
        }
        this.f5088c[i4] = obj;
        this.f5089d++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        a();
        int i4 = this.f5089d;
        Object[] objArr = this.f5088c;
        if (i4 == objArr.length) {
            this.f5088c = Arrays.copyOf(objArr, ((i4 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f5088c;
        int i5 = this.f5089d;
        this.f5089d = i5 + 1;
        objArr2[i5] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.u.b
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public t0 mutableCopyWithCapacity(int i4) {
        if (i4 >= this.f5089d) {
            return new t0(Arrays.copyOf(this.f5088c, i4), this.f5089d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i4) {
        e(i4);
        return this.f5088c[i4];
    }

    @Override // androidx.datastore.preferences.protobuf.c, java.util.AbstractList, java.util.List
    public Object remove(int i4) {
        a();
        e(i4);
        Object[] objArr = this.f5088c;
        Object obj = objArr[i4];
        if (i4 < this.f5089d - 1) {
            System.arraycopy(objArr, i4 + 1, objArr, i4, (r2 - i4) - 1);
        }
        this.f5089d--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i4, Object obj) {
        a();
        e(i4);
        Object[] objArr = this.f5088c;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f5089d;
    }
}
