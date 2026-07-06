package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class f {
    private SparseIntArray a = new SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    private HashMap f4386b = new HashMap();

    /* loaded from: classes.dex */
    public interface a {
    }

    public void a(int i4, a aVar) {
        HashSet hashSet = (HashSet) this.f4386b.get(Integer.valueOf(i4));
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f4386b.put(Integer.valueOf(i4), hashSet);
        }
        hashSet.add(new WeakReference(aVar));
    }

    public void b(int i4, a aVar) {
        HashSet hashSet = (HashSet) this.f4386b.get(Integer.valueOf(i4));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            a aVar2 = (a) weakReference.get();
            if (aVar2 == null || aVar2 == aVar) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }
}
