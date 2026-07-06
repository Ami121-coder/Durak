package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class v implements Iterator {

    /* renamed from: b, reason: collision with root package name */
    private Iterator f5098b;

    public v(Iterator it) {
        this.f5098b = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f5098b.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5098b.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f5098b.remove();
    }
}
