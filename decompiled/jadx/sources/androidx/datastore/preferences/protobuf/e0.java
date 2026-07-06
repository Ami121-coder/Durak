package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.c0;
import java.util.Map;

/* loaded from: classes.dex */
final class e0 implements d0 {
    private static int a(int i4, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        c0 c0Var = (c0) obj2;
        int i5 = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : mapFieldLite.entrySet()) {
            i5 += c0Var.a(i4, entry.getKey(), entry.getValue());
        }
        return i5;
    }

    private static MapFieldLite b(Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapFieldLite mapFieldLite2 = (MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.i()) {
                mapFieldLite = mapFieldLite.n();
            }
            mapFieldLite.l(mapFieldLite2);
        }
        return mapFieldLite;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public Map forMapData(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public c0.a forMapMetadata(Object obj) {
        return ((c0) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public Map forMutableMapData(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public int getSerializedSize(int i4, Object obj, Object obj2) {
        return a(i4, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public boolean isImmutable(Object obj) {
        return !((MapFieldLite) obj).i();
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public Object mergeFrom(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public Object newMapField(Object obj) {
        return MapFieldLite.e().n();
    }

    @Override // androidx.datastore.preferences.protobuf.d0
    public Object toImmutable(Object obj) {
        ((MapFieldLite) obj).k();
        return obj;
    }
}
