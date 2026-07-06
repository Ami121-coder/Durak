package androidx.collection;

import java.lang.reflect.Array;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public class a extends h implements Map {

    /* renamed from: i, reason: collision with root package name */
    C0011a f3120i;

    /* renamed from: j, reason: collision with root package name */
    c f3121j;

    /* renamed from: k, reason: collision with root package name */
    e f3122k;

    /* renamed from: androidx.collection.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    final class C0011a extends AbstractSet {
        C0011a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a.this.f3161d;
        }
    }

    /* loaded from: classes.dex */
    final class b extends androidx.collection.e {
        b() {
            super(a.this.f3161d);
        }

        @Override // androidx.collection.e
        protected Object a(int i4) {
            return a.this.i(i4);
        }

        @Override // androidx.collection.e
        protected void b(int i4) {
            a.this.l(i4);
        }
    }

    /* loaded from: classes.dex */
    final class c implements Set {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return a.this.containsKey(obj);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection collection) {
            return a.this.p(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return a.q(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int i4 = 0;
            for (int i5 = a.this.f3161d - 1; i5 >= 0; i5--) {
                Object i6 = a.this.i(i5);
                i4 += i6 == null ? 0 : i6.hashCode();
            }
            return i4;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new b();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int f4 = a.this.f(obj);
            if (f4 < 0) {
                return false;
            }
            a.this.l(f4);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection collection) {
            return a.this.r(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection collection) {
            return a.this.s(collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return a.this.f3161d;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            int i4 = a.this.f3161d;
            Object[] objArr = new Object[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                objArr[i5] = a.this.i(i5);
            }
            return objArr;
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return a.this.t(objArr, 0);
        }
    }

    /* loaded from: classes.dex */
    final class d implements Iterator, Map.Entry {

        /* renamed from: b, reason: collision with root package name */
        int f3126b;

        /* renamed from: c, reason: collision with root package name */
        int f3127c = -1;

        /* renamed from: d, reason: collision with root package name */
        boolean f3128d;

        d() {
            this.f3126b = a.this.f3161d - 1;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.f3127c++;
            this.f3128d = true;
            return this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.f3128d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return androidx.collection.d.c(entry.getKey(), a.this.i(this.f3127c)) && androidx.collection.d.c(entry.getValue(), a.this.o(this.f3127c));
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            if (this.f3128d) {
                return a.this.i(this.f3127c);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            if (this.f3128d) {
                return a.this.o(this.f3127c);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3127c < this.f3126b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.f3128d) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object i4 = a.this.i(this.f3127c);
            Object o2 = a.this.o(this.f3127c);
            return (i4 == null ? 0 : i4.hashCode()) ^ (o2 != null ? o2.hashCode() : 0);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3128d) {
                throw new IllegalStateException();
            }
            a.this.l(this.f3127c);
            this.f3127c--;
            this.f3126b--;
            this.f3128d = false;
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (this.f3128d) {
                return a.this.n(this.f3127c, obj);
            }
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    /* loaded from: classes.dex */
    final class e implements Collection {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return a.this.h(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return a.this.isEmpty();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new f();
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int h4 = a.this.h(obj);
            if (h4 < 0) {
                return false;
            }
            a.this.l(h4);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection collection) {
            int i4 = a.this.f3161d;
            int i5 = 0;
            boolean z4 = false;
            while (i5 < i4) {
                if (collection.contains(a.this.o(i5))) {
                    a.this.l(i5);
                    i5--;
                    i4--;
                    z4 = true;
                }
                i5++;
            }
            return z4;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection collection) {
            int i4 = a.this.f3161d;
            int i5 = 0;
            boolean z4 = false;
            while (i5 < i4) {
                if (!collection.contains(a.this.o(i5))) {
                    a.this.l(i5);
                    i5--;
                    i4--;
                    z4 = true;
                }
                i5++;
            }
            return z4;
        }

        @Override // java.util.Collection
        public int size() {
            return a.this.f3161d;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            int i4 = a.this.f3161d;
            Object[] objArr = new Object[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                objArr[i5] = a.this.o(i5);
            }
            return objArr;
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return a.this.t(objArr, 1);
        }
    }

    /* loaded from: classes.dex */
    final class f extends androidx.collection.e {
        f() {
            super(a.this.f3161d);
        }

        @Override // androidx.collection.e
        protected Object a(int i4) {
            return a.this.o(i4);
        }

        @Override // androidx.collection.e
        protected void b(int i4) {
            a.this.l(i4);
        }
    }

    public a() {
    }

    public a(int i4) {
        super(i4);
    }

    public a(h hVar) {
        super(hVar);
    }

    static boolean q(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Map
    public Set entrySet() {
        C0011a c0011a = this.f3120i;
        if (c0011a != null) {
            return c0011a;
        }
        C0011a c0011a2 = new C0011a();
        this.f3120i = c0011a2;
        return c0011a2;
    }

    @Override // java.util.Map
    public Set keySet() {
        c cVar = this.f3121j;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f3121j = cVar2;
        return cVar2;
    }

    public boolean p(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        c(this.f3161d + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean r(Collection collection) {
        int i4 = this.f3161d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i4 != this.f3161d;
    }

    public boolean s(Collection collection) {
        int i4 = this.f3161d;
        for (int i5 = i4 - 1; i5 >= 0; i5--) {
            if (!collection.contains(i(i5))) {
                l(i5);
            }
        }
        return i4 != this.f3161d;
    }

    Object[] t(Object[] objArr, int i4) {
        int i5 = this.f3161d;
        if (objArr.length < i5) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i5);
        }
        for (int i6 = 0; i6 < i5; i6++) {
            objArr[i6] = this.f3160c[(i6 << 1) + i4];
        }
        if (objArr.length > i5) {
            objArr[i5] = null;
        }
        return objArr;
    }

    @Override // java.util.Map
    public Collection values() {
        e eVar = this.f3122k;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        this.f3122k = eVar2;
        return eVar2;
    }
}
