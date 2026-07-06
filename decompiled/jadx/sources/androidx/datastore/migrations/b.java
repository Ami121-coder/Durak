package androidx.datastore.migrations;

import a7.r;
import android.content.SharedPreferences;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.c;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public final class b {
    private final SharedPreferences a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f4863b;

    public b(SharedPreferences sharedPreferences, Set set) {
        p.i(sharedPreferences, "prefs");
        this.a = sharedPreferences;
        this.f4863b = set;
    }

    public final Map a() {
        Map<String, ?> all = this.a.getAll();
        p.h(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Set set = this.f4863b;
            if (set != null ? set.contains(key) : true) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(c.f(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key2 = entry2.getKey();
            Object value = entry2.getValue();
            if (value instanceof Set) {
                value = r.J0((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        return linkedHashMap2;
    }
}
