package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class b implements Collection, Set {

    /* renamed from: e, reason: collision with root package name */
    private static Object[] f3132e;

    /* renamed from: f, reason: collision with root package name */
    private static int f3133f;

    /* renamed from: g, reason: collision with root package name */
    private static Object[] f3134g;

    /* renamed from: h, reason: collision with root package name */
    private static int f3135h;

    /* renamed from: i, reason: collision with root package name */
    private static final Object f3136i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private static final Object f3137j = new Object();

    /* renamed from: b, reason: collision with root package name */
    private int[] f3138b;

    /* renamed from: c, reason: collision with root package name */
    Object[] f3139c;

    /* renamed from: d, reason: collision with root package name */
    int f3140d;

    /* loaded from: classes.dex */
    private class a extends e {
        a() {
            super(b.this.f3140d);
        }

        @Override // androidx.collection.e
        protected Object a(int i4) {
            return b.this.i(i4);
        }

        @Override // androidx.collection.e
        protected void b(int i4) {
            b.this.h(i4);
        }
    }

    public b() {
        this(0);
    }

    public b(int i4) {
        if (i4 == 0) {
            this.f3138b = d.a;
            this.f3139c = d.f3146c;
        } else {
            a(i4);
        }
        this.f3140d = 0;
    }

    private void a(int i4) {
        if (i4 == 8) {
            synchronized (f3137j) {
                try {
                    Object[] objArr = f3134g;
                    if (objArr != null) {
                        try {
                            this.f3139c = objArr;
                            f3134g = (Object[]) objArr[0];
                            int[] iArr = (int[]) objArr[1];
                            this.f3138b = iArr;
                            if (iArr != null) {
                                objArr[1] = null;
                                objArr[0] = null;
                                f3135h--;
                                return;
                            }
                        } catch (ClassCastException unused) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr[0] + " [1]=" + objArr[1]);
                        f3134g = null;
                        f3135h = 0;
                    }
                } finally {
                }
            }
        } else if (i4 == 4) {
            synchronized (f3136i) {
                try {
                    Object[] objArr2 = f3132e;
                    if (objArr2 != null) {
                        try {
                            this.f3139c = objArr2;
                            f3132e = (Object[]) objArr2[0];
                            int[] iArr2 = (int[]) objArr2[1];
                            this.f3138b = iArr2;
                            if (iArr2 != null) {
                                objArr2[1] = null;
                                objArr2[0] = null;
                                f3133f--;
                                return;
                            }
                        } catch (ClassCastException unused2) {
                        }
                        System.out.println("ArraySet Found corrupt ArraySet cache: [0]=" + objArr2[0] + " [1]=" + objArr2[1]);
                        f3132e = null;
                        f3133f = 0;
                    }
                } finally {
                }
            }
        }
        this.f3138b = new int[i4];
        this.f3139c = new Object[i4];
    }

    private int b(int i4) {
        try {
            return d.a(this.f3138b, this.f3140d, i4);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void e(int[] iArr, Object[] objArr, int i4) {
        if (iArr.length == 8) {
            synchronized (f3137j) {
                try {
                    if (f3135h < 10) {
                        objArr[0] = f3134g;
                        objArr[1] = iArr;
                        for (int i5 = i4 - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f3134g = objArr;
                        f3135h++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (f3136i) {
                try {
                    if (f3133f < 10) {
                        objArr[0] = f3132e;
                        objArr[1] = iArr;
                        for (int i6 = i4 - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f3132e = objArr;
                        f3133f++;
                    }
                } finally {
                }
            }
        }
    }

    private int f(Object obj, int i4) {
        int i5 = this.f3140d;
        if (i5 == 0) {
            return -1;
        }
        int b2 = b(i4);
        if (b2 < 0 || obj.equals(this.f3139c[b2])) {
            return b2;
        }
        int i6 = b2 + 1;
        while (i6 < i5 && this.f3138b[i6] == i4) {
            if (obj.equals(this.f3139c[i6])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = b2 - 1; i7 >= 0 && this.f3138b[i7] == i4; i7--) {
            if (obj.equals(this.f3139c[i7])) {
                return i7;
            }
        }
        return ~i6;
    }

    private int g() {
        int i4 = this.f3140d;
        if (i4 == 0) {
            return -1;
        }
        int b2 = b(0);
        if (b2 < 0 || this.f3139c[b2] == null) {
            return b2;
        }
        int i5 = b2 + 1;
        while (i5 < i4 && this.f3138b[i5] == 0) {
            if (this.f3139c[i5] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = b2 - 1; i6 >= 0 && this.f3138b[i6] == 0; i6--) {
            if (this.f3139c[i6] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i4;
        int f4;
        int i5 = this.f3140d;
        if (obj == null) {
            f4 = g();
            i4 = 0;
        } else {
            int hashCode = obj.hashCode();
            i4 = hashCode;
            f4 = f(obj, hashCode);
        }
        if (f4 >= 0) {
            return false;
        }
        int i6 = ~f4;
        int[] iArr = this.f3138b;
        if (i5 >= iArr.length) {
            int i7 = 8;
            if (i5 >= 8) {
                i7 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i7 = 4;
            }
            Object[] objArr = this.f3139c;
            a(i7);
            if (i5 != this.f3140d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3138b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f3139c, 0, objArr.length);
            }
            e(iArr, objArr, i5);
        }
        if (i6 < i5) {
            int[] iArr3 = this.f3138b;
            int i8 = i6 + 1;
            int i9 = i5 - i6;
            System.arraycopy(iArr3, i6, iArr3, i8, i9);
            Object[] objArr2 = this.f3139c;
            System.arraycopy(objArr2, i6, objArr2, i8, i9);
        }
        int i10 = this.f3140d;
        if (i5 == i10) {
            int[] iArr4 = this.f3138b;
            if (i6 < iArr4.length) {
                iArr4[i6] = i4;
                this.f3139c[i6] = obj;
                this.f3140d = i10 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        d(this.f3140d + collection.size());
        Iterator it = collection.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 |= add(it.next());
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i4 = this.f3140d;
        if (i4 != 0) {
            int[] iArr = this.f3138b;
            Object[] objArr = this.f3139c;
            this.f3138b = d.a;
            this.f3139c = d.f3146c;
            this.f3140d = 0;
            e(iArr, objArr, i4);
        }
        if (this.f3140d != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public void d(int i4) {
        int i5 = this.f3140d;
        int[] iArr = this.f3138b;
        if (iArr.length < i4) {
            Object[] objArr = this.f3139c;
            a(i4);
            int i6 = this.f3140d;
            if (i6 > 0) {
                System.arraycopy(iArr, 0, this.f3138b, 0, i6);
                System.arraycopy(objArr, 0, this.f3139c, 0, this.f3140d);
            }
            e(iArr, objArr, this.f3140d);
        }
        if (this.f3140d != i5) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i4 = 0; i4 < this.f3140d; i4++) {
                try {
                    if (!set.contains(i(i4))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public Object h(int i4) {
        int i5 = this.f3140d;
        Object[] objArr = this.f3139c;
        Object obj = objArr[i4];
        if (i5 <= 1) {
            clear();
        } else {
            int i6 = i5 - 1;
            int[] iArr = this.f3138b;
            if (iArr.length <= 8 || i5 >= iArr.length / 3) {
                if (i4 < i6) {
                    int i7 = i4 + 1;
                    int i8 = i6 - i4;
                    System.arraycopy(iArr, i7, iArr, i4, i8);
                    Object[] objArr2 = this.f3139c;
                    System.arraycopy(objArr2, i7, objArr2, i4, i8);
                }
                this.f3139c[i6] = null;
            } else {
                a(i5 > 8 ? i5 + (i5 >> 1) : 8);
                if (i4 > 0) {
                    System.arraycopy(iArr, 0, this.f3138b, 0, i4);
                    System.arraycopy(objArr, 0, this.f3139c, 0, i4);
                }
                if (i4 < i6) {
                    int i9 = i4 + 1;
                    int i10 = i6 - i4;
                    System.arraycopy(iArr, i9, this.f3138b, i4, i10);
                    System.arraycopy(objArr, i9, this.f3139c, i4, i10);
                }
            }
            if (i5 != this.f3140d) {
                throw new ConcurrentModificationException();
            }
            this.f3140d = i6;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f3138b;
        int i4 = this.f3140d;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += iArr[i6];
        }
        return i5;
    }

    public Object i(int i4) {
        return this.f3139c[i4];
    }

    public int indexOf(Object obj) {
        return obj == null ? g() : f(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f3140d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new a();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        h(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            z4 |= remove(it.next());
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        boolean z4 = false;
        for (int i4 = this.f3140d - 1; i4 >= 0; i4--) {
            if (!collection.contains(this.f3139c[i4])) {
                h(i4);
                z4 = true;
            }
        }
        return z4;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f3140d;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i4 = this.f3140d;
        Object[] objArr = new Object[i4];
        System.arraycopy(this.f3139c, 0, objArr, 0, i4);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray(Object[] objArr) {
        if (objArr.length < this.f3140d) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.f3140d);
        }
        System.arraycopy(this.f3139c, 0, objArr, 0, this.f3140d);
        int length = objArr.length;
        int i4 = this.f3140d;
        if (length > i4) {
            objArr[i4] = null;
        }
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3140d * 14);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3140d; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object i5 = i(i4);
            if (i5 != this) {
                sb.append(i5);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
