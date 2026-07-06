package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class z0 extends AbstractMap {

    /* renamed from: b, reason: collision with root package name */
    private List f5102b;

    /* renamed from: c, reason: collision with root package name */
    private Map f5103c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5104d;

    /* renamed from: e, reason: collision with root package name */
    private volatile f f5105e;

    /* renamed from: f, reason: collision with root package name */
    private Map f5106f;

    /* renamed from: g, reason: collision with root package name */
    private volatile c f5107g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends z0 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.t((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        public void r() {
            if (!q()) {
                if (l() > 0) {
                    androidx.appcompat.app.b0.a(k(0).getKey());
                    throw null;
                }
                Iterator it = o().iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.b0.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.r();
        }
    }

    /* loaded from: classes.dex */
    private class b implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        private int f5108b;

        /* renamed from: c, reason: collision with root package name */
        private Iterator f5109c;

        private b() {
            this.f5108b = z0.this.f5102b.size();
        }

        /* synthetic */ b(z0 z0Var, a aVar) {
            this();
        }

        private Iterator a() {
            if (this.f5109c == null) {
                this.f5109c = z0.this.f5106f.entrySet().iterator();
            }
            return this.f5109c;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (a().hasNext()) {
                return (Map.Entry) a().next();
            }
            List list = z0.this.f5102b;
            int i4 = this.f5108b - 1;
            this.f5108b = i4;
            return (Map.Entry) list.get(i4);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i4 = this.f5108b;
            return (i4 > 0 && i4 <= z0.this.f5102b.size()) || a().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    private class c extends f {
        private c() {
            super(z0.this, null);
        }

        /* synthetic */ c(z0 z0Var, a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.z0.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(z0.this, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements Map.Entry, Comparable {

        /* renamed from: b, reason: collision with root package name */
        private final Comparable f5112b;

        /* renamed from: c, reason: collision with root package name */
        private Object f5113c;

        d(Comparable comparable, Object obj) {
            this.f5112b = comparable;
            this.f5113c = obj;
        }

        d(z0 z0Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean b(Object obj, Object obj2) {
            return obj == null ? obj2 == null : obj.equals(obj2);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f5112b;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return b(this.f5112b, entry.getKey()) && b(this.f5113c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f5113c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f5112b;
            int hashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f5113c;
            return hashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            z0.this.g();
            Object obj2 = this.f5113c;
            this.f5113c = obj;
            return obj2;
        }

        public String toString() {
            return this.f5112b + "=" + this.f5113c;
        }
    }

    /* loaded from: classes.dex */
    private class e implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        private int f5115b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f5116c;

        /* renamed from: d, reason: collision with root package name */
        private Iterator f5117d;

        private e() {
            this.f5115b = -1;
        }

        /* synthetic */ e(z0 z0Var, a aVar) {
            this();
        }

        private Iterator a() {
            if (this.f5117d == null) {
                this.f5117d = z0.this.f5103c.entrySet().iterator();
            }
            return this.f5117d;
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f5116c = true;
            int i4 = this.f5115b + 1;
            this.f5115b = i4;
            return i4 < z0.this.f5102b.size() ? (Map.Entry) z0.this.f5102b.get(this.f5115b) : (Map.Entry) a().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f5115b + 1 >= z0.this.f5102b.size()) {
                return !z0.this.f5103c.isEmpty() && a().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f5116c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f5116c = false;
            z0.this.g();
            if (this.f5115b >= z0.this.f5102b.size()) {
                a().remove();
                return;
            }
            z0 z0Var = z0.this;
            int i4 = this.f5115b;
            this.f5115b = i4 - 1;
            z0Var.u(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends AbstractSet {
        private f() {
        }

        /* synthetic */ f(z0 z0Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            z0.this.t((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            z0.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = z0.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(z0.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            z0.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z0.this.size();
        }
    }

    private z0() {
        this.f5102b = Collections.emptyList();
        this.f5103c = Collections.emptyMap();
        this.f5106f = Collections.emptyMap();
    }

    /* synthetic */ z0(a aVar) {
        this();
    }

    private int f(Comparable comparable) {
        int i4;
        int size = this.f5102b.size();
        int i5 = size - 1;
        if (i5 >= 0) {
            int compareTo = comparable.compareTo(((d) this.f5102b.get(i5)).getKey());
            if (compareTo > 0) {
                i4 = size + 1;
                return -i4;
            }
            if (compareTo == 0) {
                return i5;
            }
        }
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) / 2;
            int compareTo2 = comparable.compareTo(((d) this.f5102b.get(i7)).getKey());
            if (compareTo2 < 0) {
                i5 = i7 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i7;
                }
                i6 = i7 + 1;
            }
        }
        i4 = i6 + 1;
        return -i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f5104d) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f5102b.isEmpty() || (this.f5102b instanceof ArrayList)) {
            return;
        }
        this.f5102b = new ArrayList(16);
    }

    private SortedMap p() {
        g();
        if (this.f5103c.isEmpty() && !(this.f5103c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5103c = treeMap;
            this.f5106f = treeMap.descendingMap();
        }
        return (SortedMap) this.f5103c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z0 s() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object u(int i4) {
        g();
        Object value = ((d) this.f5102b.remove(i4)).getValue();
        if (!this.f5103c.isEmpty()) {
            Iterator it = p().entrySet().iterator();
            this.f5102b.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f5102b.isEmpty()) {
            this.f5102b.clear();
        }
        if (this.f5103c.isEmpty()) {
            return;
        }
        this.f5103c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f5103c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f5105e == null) {
            this.f5105e = new f(this, null);
        }
        return this.f5105e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return super.equals(obj);
        }
        z0 z0Var = (z0) obj;
        int size = size();
        if (size != z0Var.size()) {
            return false;
        }
        int l4 = l();
        if (l4 != z0Var.l()) {
            return entrySet().equals(z0Var.entrySet());
        }
        for (int i4 = 0; i4 < l4; i4++) {
            if (!k(i4).equals(z0Var.k(i4))) {
                return false;
            }
        }
        if (l4 != size) {
            return this.f5103c.equals(z0Var.f5103c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int f4 = f(comparable);
        return f4 >= 0 ? ((d) this.f5102b.get(f4)).getValue() : this.f5103c.get(comparable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set h() {
        if (this.f5107g == null) {
            this.f5107g = new c(this, null);
        }
        return this.f5107g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int l4 = l();
        int i4 = 0;
        for (int i5 = 0; i5 < l4; i5++) {
            i4 += ((d) this.f5102b.get(i5)).hashCode();
        }
        return n() > 0 ? i4 + this.f5103c.hashCode() : i4;
    }

    public Map.Entry k(int i4) {
        return (Map.Entry) this.f5102b.get(i4);
    }

    public int l() {
        return this.f5102b.size();
    }

    public int n() {
        return this.f5103c.size();
    }

    public Iterable o() {
        return this.f5103c.isEmpty() ? Collections.emptySet() : this.f5103c.entrySet();
    }

    public boolean q() {
        return this.f5104d;
    }

    public void r() {
        if (this.f5104d) {
            return;
        }
        this.f5103c = this.f5103c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f5103c);
        this.f5106f = this.f5106f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f5106f);
        this.f5104d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int f4 = f(comparable);
        if (f4 >= 0) {
            return u(f4);
        }
        if (this.f5103c.isEmpty()) {
            return null;
        }
        return this.f5103c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f5102b.size() + this.f5103c.size();
    }

    public Object t(Comparable comparable, Object obj) {
        g();
        int f4 = f(comparable);
        if (f4 >= 0) {
            return ((d) this.f5102b.get(f4)).setValue(obj);
        }
        i();
        int i4 = -(f4 + 1);
        if (i4 >= 16) {
            return p().put(comparable, obj);
        }
        if (this.f5102b.size() == 16) {
            d dVar = (d) this.f5102b.remove(15);
            p().put(dVar.getKey(), dVar.getValue());
        }
        this.f5102b.add(i4, new d(comparable, obj));
        return null;
    }
}
