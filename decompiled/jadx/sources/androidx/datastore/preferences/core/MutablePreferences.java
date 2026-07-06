package androidx.datastore.preferences.core;

import a7.j;
import a7.r;
import androidx.datastore.preferences.core.c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import l7.l;

/* loaded from: classes.dex */
public final class MutablePreferences extends c {
    private final Map a;

    /* renamed from: b, reason: collision with root package name */
    private final b f4880b;

    public MutablePreferences(Map map, boolean z4) {
        p.i(map, "preferencesMap");
        this.a = map;
        this.f4880b = new b(z4);
    }

    public /* synthetic */ MutablePreferences(Map map, boolean z4, int i4, i iVar) {
        this((i4 & 1) != 0 ? new LinkedHashMap() : map, (i4 & 2) != 0 ? true : z4);
    }

    @Override // androidx.datastore.preferences.core.c
    public Map a() {
        Pair pair;
        Set<Map.Entry> entrySet = this.a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(r.u(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                p.h(copyOf, "copyOf(this, size)");
                pair = new Pair(key, copyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.c(), pair.d());
        }
        return a.b(linkedHashMap);
    }

    @Override // androidx.datastore.preferences.core.c
    public boolean b(c.a aVar) {
        p.i(aVar, "key");
        return this.a.containsKey(aVar);
    }

    @Override // androidx.datastore.preferences.core.c
    public Object c(c.a aVar) {
        p.i(aVar, "key");
        Object obj = this.a.get(aVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        p.h(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:0: B:16:0x002f->B:31:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.preferences.core.MutablePreferences
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.datastore.preferences.core.MutablePreferences r6 = (androidx.datastore.preferences.core.MutablePreferences) r6
            java.util.Map r0 = r6.a
            java.util.Map r2 = r5.a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            java.util.Map r2 = r5.a
            int r2 = r2.size()
            if (r0 == r2) goto L1d
            return r1
        L1d:
            java.util.Map r6 = r6.a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L27
        L25:
            r1 = r3
            goto L67
        L27:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2f:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map r2 = r5.a
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L64
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5f
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L64
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L64
            r0 = r3
            goto L65
        L5f:
            boolean r0 = kotlin.jvm.internal.p.e(r0, r2)
            goto L65
        L64:
            r0 = r1
        L65:
            if (r0 != 0) goto L2f
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.core.MutablePreferences.equals(java.lang.Object):boolean");
    }

    public final void f() {
        if (this.f4880b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void g() {
        this.f4880b.b(true);
    }

    public final void h(c.b... bVarArr) {
        p.i(bVarArr, "pairs");
        f();
        if (bVarArr.length <= 0) {
            return;
        }
        c.b bVar = bVarArr[0];
        throw null;
    }

    public int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i4 += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i4;
    }

    public final Object i(c.a aVar) {
        p.i(aVar, "key");
        f();
        return this.a.remove(aVar);
    }

    public final void j(c.a aVar, Object obj) {
        p.i(aVar, "key");
        k(aVar, obj);
    }

    public final void k(c.a aVar, Object obj) {
        p.i(aVar, "key");
        f();
        if (obj == null) {
            i(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.a.put(aVar, a.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.a.put(aVar, obj);
            return;
        }
        Map map = this.a;
        byte[] bArr = (byte[]) obj;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        p.h(copyOf, "copyOf(this, size)");
        map.put(aVar, copyOf);
    }

    public String toString() {
        return r.j0(this.a.entrySet(), ",\n", "{\n", "\n}", 0, (CharSequence) null, new l() { // from class: androidx.datastore.preferences.core.MutablePreferences$toString$1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Map.Entry entry) {
                p.i(entry, "entry");
                Object value = entry.getValue();
                return "  " + ((c.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? j.Y((byte[]) value, ", ", "[", "]", 0, (CharSequence) null, (l) null, 56, (Object) null) : String.valueOf(entry.getValue()));
            }
        }, 24, (Object) null);
    }
}
