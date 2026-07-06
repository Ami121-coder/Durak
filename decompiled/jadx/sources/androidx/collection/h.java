package androidx.collection;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public class h {

    /* renamed from: e, reason: collision with root package name */
    static Object[] f3155e;

    /* renamed from: f, reason: collision with root package name */
    static int f3156f;

    /* renamed from: g, reason: collision with root package name */
    static Object[] f3157g;

    /* renamed from: h, reason: collision with root package name */
    static int f3158h;

    /* renamed from: b, reason: collision with root package name */
    int[] f3159b;

    /* renamed from: c, reason: collision with root package name */
    Object[] f3160c;

    /* renamed from: d, reason: collision with root package name */
    int f3161d;

    public h() {
        this.f3159b = d.a;
        this.f3160c = d.f3146c;
        this.f3161d = 0;
    }

    public h(int i4) {
        if (i4 == 0) {
            this.f3159b = d.a;
            this.f3160c = d.f3146c;
        } else {
            a(i4);
        }
        this.f3161d = 0;
    }

    public h(h hVar) {
        this();
        if (hVar != null) {
            k(hVar);
        }
    }

    private void a(int i4) {
        if (i4 == 8) {
            synchronized (h.class) {
                try {
                    Object[] objArr = f3157g;
                    if (objArr != null) {
                        this.f3160c = objArr;
                        f3157g = (Object[]) objArr[0];
                        this.f3159b = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        f3158h--;
                        return;
                    }
                } finally {
                }
            }
        } else if (i4 == 4) {
            synchronized (h.class) {
                try {
                    Object[] objArr2 = f3155e;
                    if (objArr2 != null) {
                        this.f3160c = objArr2;
                        f3155e = (Object[]) objArr2[0];
                        this.f3159b = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        f3156f--;
                        return;
                    }
                } finally {
                }
            }
        }
        this.f3159b = new int[i4];
        this.f3160c = new Object[i4 << 1];
    }

    private static int b(int[] iArr, int i4, int i5) {
        try {
            return d.a(iArr, i4, i5);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i4) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                try {
                    if (f3158h < 10) {
                        objArr[0] = f3157g;
                        objArr[1] = iArr;
                        for (int i5 = (i4 << 1) - 1; i5 >= 2; i5--) {
                            objArr[i5] = null;
                        }
                        f3157g = objArr;
                        f3158h++;
                    }
                } finally {
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (h.class) {
                try {
                    if (f3156f < 10) {
                        objArr[0] = f3155e;
                        objArr[1] = iArr;
                        for (int i6 = (i4 << 1) - 1; i6 >= 2; i6--) {
                            objArr[i6] = null;
                        }
                        f3155e = objArr;
                        f3156f++;
                    }
                } finally {
                }
            }
        }
    }

    public void c(int i4) {
        int i5 = this.f3161d;
        int[] iArr = this.f3159b;
        if (iArr.length < i4) {
            Object[] objArr = this.f3160c;
            a(i4);
            if (this.f3161d > 0) {
                System.arraycopy(iArr, 0, this.f3159b, 0, i5);
                System.arraycopy(objArr, 0, this.f3160c, 0, i5 << 1);
            }
            d(iArr, objArr, i5);
        }
        if (this.f3161d != i5) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i4 = this.f3161d;
        if (i4 > 0) {
            int[] iArr = this.f3159b;
            Object[] objArr = this.f3160c;
            this.f3159b = d.a;
            this.f3160c = d.f3146c;
            this.f3161d = 0;
            d(iArr, objArr, i4);
        }
        if (this.f3161d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    int e(Object obj, int i4) {
        int i5 = this.f3161d;
        if (i5 == 0) {
            return -1;
        }
        int b2 = b(this.f3159b, i5, i4);
        if (b2 < 0 || obj.equals(this.f3160c[b2 << 1])) {
            return b2;
        }
        int i6 = b2 + 1;
        while (i6 < i5 && this.f3159b[i6] == i4) {
            if (obj.equals(this.f3160c[i6 << 1])) {
                return i6;
            }
            i6++;
        }
        for (int i7 = b2 - 1; i7 >= 0 && this.f3159b[i7] == i4; i7--) {
            if (obj.equals(this.f3160c[i7 << 1])) {
                return i7;
            }
        }
        return ~i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (size() != hVar.size()) {
                return false;
            }
            for (int i4 = 0; i4 < this.f3161d; i4++) {
                Object i5 = i(i4);
                Object o2 = o(i4);
                Object obj2 = hVar.get(i5);
                if (o2 == null) {
                    if (obj2 != null || !hVar.containsKey(i5)) {
                        return false;
                    }
                } else if (!o2.equals(obj2)) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i6 = 0; i6 < this.f3161d; i6++) {
                Object i7 = i(i6);
                Object o4 = o(i6);
                Object obj3 = map.get(i7);
                if (o4 == null) {
                    if (obj3 != null || !map.containsKey(i7)) {
                        return false;
                    }
                } else if (!o4.equals(obj3)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    int g() {
        int i4 = this.f3161d;
        if (i4 == 0) {
            return -1;
        }
        int b2 = b(this.f3159b, i4, 0);
        if (b2 < 0 || this.f3160c[b2 << 1] == null) {
            return b2;
        }
        int i5 = b2 + 1;
        while (i5 < i4 && this.f3159b[i5] == 0) {
            if (this.f3160c[i5 << 1] == null) {
                return i5;
            }
            i5++;
        }
        for (int i6 = b2 - 1; i6 >= 0 && this.f3159b[i6] == 0; i6--) {
            if (this.f3160c[i6 << 1] == null) {
                return i6;
            }
        }
        return ~i5;
    }

    public Object get(Object obj) {
        return getOrDefault(obj, null);
    }

    public Object getOrDefault(Object obj, Object obj2) {
        int f4 = f(obj);
        return f4 >= 0 ? this.f3160c[(f4 << 1) + 1] : obj2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h(Object obj) {
        int i4 = this.f3161d * 2;
        Object[] objArr = this.f3160c;
        if (obj == null) {
            for (int i5 = 1; i5 < i4; i5 += 2) {
                if (objArr[i5] == null) {
                    return i5 >> 1;
                }
            }
            return -1;
        }
        for (int i6 = 1; i6 < i4; i6 += 2) {
            if (obj.equals(objArr[i6])) {
                return i6 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f3159b;
        Object[] objArr = this.f3160c;
        int i4 = this.f3161d;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i4) {
            Object obj = objArr[i5];
            i7 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i6];
            i6++;
            i5 += 2;
        }
        return i7;
    }

    public Object i(int i4) {
        return this.f3160c[i4 << 1];
    }

    public boolean isEmpty() {
        return this.f3161d <= 0;
    }

    public void k(h hVar) {
        int i4 = hVar.f3161d;
        c(this.f3161d + i4);
        if (this.f3161d != 0) {
            for (int i5 = 0; i5 < i4; i5++) {
                put(hVar.i(i5), hVar.o(i5));
            }
        } else if (i4 > 0) {
            System.arraycopy(hVar.f3159b, 0, this.f3159b, 0, i4);
            System.arraycopy(hVar.f3160c, 0, this.f3160c, 0, i4 << 1);
            this.f3161d = i4;
        }
    }

    public Object l(int i4) {
        Object[] objArr = this.f3160c;
        int i5 = i4 << 1;
        Object obj = objArr[i5 + 1];
        int i6 = this.f3161d;
        if (i6 <= 1) {
            clear();
        } else {
            int i7 = i6 - 1;
            int[] iArr = this.f3159b;
            if (iArr.length <= 8 || i6 >= iArr.length / 3) {
                if (i4 < i7) {
                    int i8 = i4 + 1;
                    int i9 = i7 - i4;
                    System.arraycopy(iArr, i8, iArr, i4, i9);
                    Object[] objArr2 = this.f3160c;
                    System.arraycopy(objArr2, i8 << 1, objArr2, i5, i9 << 1);
                }
                Object[] objArr3 = this.f3160c;
                int i10 = i7 << 1;
                objArr3[i10] = null;
                objArr3[i10 + 1] = null;
            } else {
                a(i6 > 8 ? i6 + (i6 >> 1) : 8);
                if (i6 != this.f3161d) {
                    throw new ConcurrentModificationException();
                }
                if (i4 > 0) {
                    System.arraycopy(iArr, 0, this.f3159b, 0, i4);
                    System.arraycopy(objArr, 0, this.f3160c, 0, i5);
                }
                if (i4 < i7) {
                    int i11 = i4 + 1;
                    int i12 = i7 - i4;
                    System.arraycopy(iArr, i11, this.f3159b, i4, i12);
                    System.arraycopy(objArr, i11 << 1, this.f3160c, i5, i12 << 1);
                }
            }
            if (i6 != this.f3161d) {
                throw new ConcurrentModificationException();
            }
            this.f3161d = i7;
        }
        return obj;
    }

    public Object n(int i4, Object obj) {
        int i5 = (i4 << 1) + 1;
        Object[] objArr = this.f3160c;
        Object obj2 = objArr[i5];
        objArr[i5] = obj;
        return obj2;
    }

    public Object o(int i4) {
        return this.f3160c[(i4 << 1) + 1];
    }

    public Object put(Object obj, Object obj2) {
        int i4;
        int e4;
        int i5 = this.f3161d;
        if (obj == null) {
            e4 = g();
            i4 = 0;
        } else {
            int hashCode = obj.hashCode();
            i4 = hashCode;
            e4 = e(obj, hashCode);
        }
        if (e4 >= 0) {
            int i6 = (e4 << 1) + 1;
            Object[] objArr = this.f3160c;
            Object obj3 = objArr[i6];
            objArr[i6] = obj2;
            return obj3;
        }
        int i7 = ~e4;
        int[] iArr = this.f3159b;
        if (i5 >= iArr.length) {
            int i8 = 8;
            if (i5 >= 8) {
                i8 = (i5 >> 1) + i5;
            } else if (i5 < 4) {
                i8 = 4;
            }
            Object[] objArr2 = this.f3160c;
            a(i8);
            if (i5 != this.f3161d) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f3159b;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.f3160c, 0, objArr2.length);
            }
            d(iArr, objArr2, i5);
        }
        if (i7 < i5) {
            int[] iArr3 = this.f3159b;
            int i9 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i9, i5 - i7);
            Object[] objArr3 = this.f3160c;
            System.arraycopy(objArr3, i7 << 1, objArr3, i9 << 1, (this.f3161d - i7) << 1);
        }
        int i10 = this.f3161d;
        if (i5 == i10) {
            int[] iArr4 = this.f3159b;
            if (i7 < iArr4.length) {
                iArr4[i7] = i4;
                Object[] objArr4 = this.f3160c;
                int i11 = i7 << 1;
                objArr4[i11] = obj;
                objArr4[i11 + 1] = obj2;
                this.f3161d = i10 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int f4 = f(obj);
        if (f4 >= 0) {
            return l(f4);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int f4 = f(obj);
        if (f4 < 0) {
            return false;
        }
        Object o2 = o(f4);
        if (obj2 != o2 && (obj2 == null || !obj2.equals(o2))) {
            return false;
        }
        l(f4);
        return true;
    }

    public Object replace(Object obj, Object obj2) {
        int f4 = f(obj);
        if (f4 >= 0) {
            return n(f4, obj2);
        }
        return null;
    }

    public boolean replace(Object obj, Object obj2, Object obj3) {
        int f4 = f(obj);
        if (f4 < 0) {
            return false;
        }
        Object o2 = o(f4);
        if (o2 != obj2 && (obj2 == null || !obj2.equals(o2))) {
            return false;
        }
        n(f4, obj3);
        return true;
    }

    public int size() {
        return this.f3161d;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f3161d * 28);
        sb.append('{');
        for (int i4 = 0; i4 < this.f3161d; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object i5 = i(i4);
            if (i5 != this) {
                sb.append(i5);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object o2 = o(i4);
            if (o2 != this) {
                sb.append(o2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
