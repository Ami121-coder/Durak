package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.u;
import java.util.List;

/* loaded from: classes.dex */
final class y implements x {
    static u.b d(Object obj, long j2) {
        return (u.b) f1.z(obj, j2);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public void a(Object obj, long j2) {
        d(obj, j2).makeImmutable();
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public void b(Object obj, Object obj2, long j2) {
        u.b d3 = d(obj, j2);
        u.b d4 = d(obj2, j2);
        int size = d3.size();
        int size2 = d4.size();
        if (size > 0 && size2 > 0) {
            if (!d3.isModifiable()) {
                d3 = d3.mutableCopyWithCapacity(size2 + size);
            }
            d3.addAll(d4);
        }
        if (size > 0) {
            d4 = d3;
        }
        f1.O(obj, j2, d4);
    }

    @Override // androidx.datastore.preferences.protobuf.x
    public List c(Object obj, long j2) {
        u.b d3 = d(obj, j2);
        if (d3.isModifiable()) {
            return d3;
        }
        int size = d3.size();
        u.b mutableCopyWithCapacity = d3.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        f1.O(obj, j2, mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
