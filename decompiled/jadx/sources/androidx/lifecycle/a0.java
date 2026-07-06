package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: f, reason: collision with root package name */
    public static final a f5584f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Class[] f5585g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};
    private final Map a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f5586b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f5587c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f5588d;

    /* renamed from: e, reason: collision with root package name */
    private final a.c f5589e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final a0 a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new a0();
                }
                HashMap hashMap = new HashMap();
                for (String str : bundle2.keySet()) {
                    kotlin.jvm.internal.p.h(str, "key");
                    hashMap.put(str, bundle2.get(str));
                }
                return new a0(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                Object obj = parcelableArrayList.get(i4);
                kotlin.jvm.internal.p.g(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i4));
            }
            return new a0(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : a0.f5585g) {
                kotlin.jvm.internal.p.f(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public a0() {
        this.a = new LinkedHashMap();
        this.f5586b = new LinkedHashMap();
        this.f5587c = new LinkedHashMap();
        this.f5588d = new LinkedHashMap();
        this.f5589e = new a.c() { // from class: androidx.lifecycle.z
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle d3;
                d3 = a0.d(a0.this);
                return d3;
            }
        };
    }

    public a0(Map map) {
        kotlin.jvm.internal.p.i(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.f5586b = new LinkedHashMap();
        this.f5587c = new LinkedHashMap();
        this.f5588d = new LinkedHashMap();
        this.f5589e = new a.c() { // from class: androidx.lifecycle.z
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle d3;
                d3 = a0.d(a0.this);
                return d3;
            }
        };
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(a0 a0Var) {
        kotlin.jvm.internal.p.i(a0Var, "this$0");
        for (Map.Entry entry : kotlin.collections.c.x(a0Var.f5586b).entrySet()) {
            a0Var.e((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> keySet = a0Var.a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(a0Var.a.get(str));
        }
        return androidx.core.os.d.a(z6.g.a("keys", arrayList), z6.g.a("values", arrayList2));
    }

    public final a.c c() {
        return this.f5589e;
    }

    public final void e(String str, Object obj) {
        kotlin.jvm.internal.p.i(str, "key");
        if (!f5584f.b(obj)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            kotlin.jvm.internal.p.f(obj);
            sb.append(obj.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj2 = this.f5587c.get(str);
        s sVar = obj2 instanceof s ? (s) obj2 : null;
        if (sVar != null) {
            sVar.n(obj);
        } else {
            this.a.put(str, obj);
        }
        kotlinx.coroutines.flow.l lVar = (kotlinx.coroutines.flow.l) this.f5588d.get(str);
        if (lVar == null) {
            return;
        }
        lVar.setValue(obj);
    }
}
