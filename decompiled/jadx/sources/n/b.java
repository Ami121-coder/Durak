package n;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class b implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    c f12795b;

    /* renamed from: c, reason: collision with root package name */
    private c f12796c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f12797d = new WeakHashMap();

    /* renamed from: e, reason: collision with root package name */
    private int f12798e = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // n.b.e
        c b(c cVar) {
            return cVar.f12802e;
        }

        @Override // n.b.e
        c c(c cVar) {
            return cVar.f12801d;
        }
    }

    /* renamed from: n.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0117b extends e {
        C0117b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // n.b.e
        c b(c cVar) {
            return cVar.f12801d;
        }

        @Override // n.b.e
        c c(c cVar) {
            return cVar.f12802e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements Map.Entry {

        /* renamed from: b, reason: collision with root package name */
        final Object f12799b;

        /* renamed from: c, reason: collision with root package name */
        final Object f12800c;

        /* renamed from: d, reason: collision with root package name */
        c f12801d;

        /* renamed from: e, reason: collision with root package name */
        c f12802e;

        c(Object obj, Object obj2) {
            this.f12799b = obj;
            this.f12800c = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f12799b.equals(cVar.f12799b) && this.f12800c.equals(cVar.f12800c);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f12799b;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f12800c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f12799b.hashCode() ^ this.f12800c.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f12799b + "=" + this.f12800c;
        }
    }

    /* loaded from: classes.dex */
    public class d extends f implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        private c f12803b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f12804c = true;

        d() {
        }

        @Override // n.b.f
        void a(c cVar) {
            c cVar2 = this.f12803b;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f12802e;
                this.f12803b = cVar3;
                this.f12804c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f12804c) {
                this.f12804c = false;
                this.f12803b = b.this.f12795b;
            } else {
                c cVar = this.f12803b;
                this.f12803b = cVar != null ? cVar.f12801d : null;
            }
            return this.f12803b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f12804c) {
                return b.this.f12795b != null;
            }
            c cVar = this.f12803b;
            return (cVar == null || cVar.f12801d == null) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    private static abstract class e extends f implements Iterator {

        /* renamed from: b, reason: collision with root package name */
        c f12806b;

        /* renamed from: c, reason: collision with root package name */
        c f12807c;

        e(c cVar, c cVar2) {
            this.f12806b = cVar2;
            this.f12807c = cVar;
        }

        private c e() {
            c cVar = this.f12807c;
            c cVar2 = this.f12806b;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // n.b.f
        public void a(c cVar) {
            if (this.f12806b == cVar && cVar == this.f12807c) {
                this.f12807c = null;
                this.f12806b = null;
            }
            c cVar2 = this.f12806b;
            if (cVar2 == cVar) {
                this.f12806b = b(cVar2);
            }
            if (this.f12807c == cVar) {
                this.f12807c = e();
            }
        }

        abstract c b(c cVar);

        abstract c c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f12807c;
            this.f12807c = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12807c != null;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        abstract void a(c cVar);
    }

    public Map.Entry a() {
        return this.f12795b;
    }

    protected c b(Object obj) {
        c cVar = this.f12795b;
        while (cVar != null && !cVar.f12799b.equals(obj)) {
            cVar = cVar.f12801d;
        }
        return cVar;
    }

    public d d() {
        d dVar = new d();
        this.f12797d.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Iterator descendingIterator() {
        C0117b c0117b = new C0117b(this.f12796c, this.f12795b);
        this.f12797d.put(c0117b, Boolean.FALSE);
        return c0117b;
    }

    public Map.Entry e() {
        return this.f12796c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c f(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f12798e++;
        c cVar2 = this.f12796c;
        if (cVar2 == null) {
            this.f12795b = cVar;
            this.f12796c = cVar;
            return cVar;
        }
        cVar2.f12801d = cVar;
        cVar.f12802e = cVar2;
        this.f12796c = cVar;
        return cVar;
    }

    public Object g(Object obj, Object obj2) {
        c b2 = b(obj);
        if (b2 != null) {
            return b2.f12800c;
        }
        f(obj, obj2);
        return null;
    }

    public Object h(Object obj) {
        c b2 = b(obj);
        if (b2 == null) {
            return null;
        }
        this.f12798e--;
        if (!this.f12797d.isEmpty()) {
            Iterator it = this.f12797d.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(b2);
            }
        }
        c cVar = b2.f12802e;
        if (cVar != null) {
            cVar.f12801d = b2.f12801d;
        } else {
            this.f12795b = b2.f12801d;
        }
        c cVar2 = b2.f12801d;
        if (cVar2 != null) {
            cVar2.f12802e = cVar;
        } else {
            this.f12796c = cVar;
        }
        b2.f12801d = null;
        b2.f12802e = null;
        return b2.f12800c;
    }

    public int hashCode() {
        Iterator it = iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 += ((Map.Entry) it.next()).hashCode();
        }
        return i4;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f12795b, this.f12796c);
        this.f12797d.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public int size() {
        return this.f12798e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
