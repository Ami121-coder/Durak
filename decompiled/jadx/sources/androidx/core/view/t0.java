package androidx.core.view;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class t0 implements Iterator, m7.a {

    /* renamed from: b, reason: collision with root package name */
    private final l7.l f4700b;

    /* renamed from: c, reason: collision with root package name */
    private final List f4701c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private Iterator f4702d;

    public t0(Iterator it, l7.l lVar) {
        this.f4700b = lVar;
        this.f4702d = it;
    }

    private final void a(Object obj) {
        Iterator it = (Iterator) this.f4700b.invoke(obj);
        if (it != null && it.hasNext()) {
            this.f4701c.add(this.f4702d);
            this.f4702d = it;
        } else {
            while (!this.f4702d.hasNext() && !this.f4701c.isEmpty()) {
                this.f4702d = (Iterator) a7.r.l0(this.f4701c);
                a7.r.I(this.f4701c);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4702d.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f4702d.next();
        a(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
