package y0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class i implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    private final Object f14591b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private final Map f14592c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private Set f14593d = Collections.emptySet();

    /* renamed from: e, reason: collision with root package name */
    private List f14594e = Collections.emptyList();

    public void a(Object obj) {
        synchronized (this.f14591b) {
            try {
                ArrayList arrayList = new ArrayList(this.f14594e);
                arrayList.add(obj);
                this.f14594e = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f14592c.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f14593d);
                    hashSet.add(obj);
                    this.f14593d = Collections.unmodifiableSet(hashSet);
                }
                this.f14592c.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(Object obj) {
        synchronized (this.f14591b) {
            try {
                Integer num = (Integer) this.f14592c.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f14594e);
                arrayList.remove(obj);
                this.f14594e = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f14592c.remove(obj);
                    HashSet hashSet = new HashSet(this.f14593d);
                    hashSet.remove(obj);
                    this.f14593d = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f14592c.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int count(Object obj) {
        int intValue;
        synchronized (this.f14591b) {
            try {
                intValue = this.f14592c.containsKey(obj) ? ((Integer) this.f14592c.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    public Set elementSet() {
        Set set;
        synchronized (this.f14591b) {
            set = this.f14593d;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f14591b) {
            it = this.f14594e.iterator();
        }
        return it;
    }
}
