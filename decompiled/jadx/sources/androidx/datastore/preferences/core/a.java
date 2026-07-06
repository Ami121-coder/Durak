package androidx.datastore.preferences.core;

import a7.r;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public abstract class a {
    public static final Set a(Set set) {
        p.i(set, "set");
        Set unmodifiableSet = Collections.unmodifiableSet(r.J0(set));
        p.h(unmodifiableSet, "unmodifiableSet(set.toSet())");
        return unmodifiableSet;
    }

    public static final Map b(Map map) {
        p.i(map, "map");
        Map unmodifiableMap = Collections.unmodifiableMap(map);
        p.h(unmodifiableMap, "unmodifiableMap(map)");
        return unmodifiableMap;
    }
}
