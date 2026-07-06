package g1;

import android.os.SystemClock;
import android.util.Pair;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import y0.n0;

/* loaded from: classes.dex */
public final class b {
    private final Map a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f9298b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f9299c;

    /* renamed from: d, reason: collision with root package name */
    private final Random f9300d;

    public b() {
        this(new Random());
    }

    b(Random random) {
        this.f9299c = new HashMap();
        this.f9300d = random;
        this.a = new HashMap();
        this.f9298b = new HashMap();
    }

    private static void b(Object obj, long j2, Map map) {
        if (map.containsKey(obj)) {
            j2 = Math.max(j2, ((Long) n0.h((Long) map.get(obj))).longValue());
        }
        map.put(obj, Long.valueOf(j2));
    }

    private List c(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        h(elapsedRealtime, this.a);
        h(elapsedRealtime, this.f9298b);
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            h1.b bVar = (h1.b) list.get(i4);
            if (!this.a.containsKey(bVar.f9311b) && !this.f9298b.containsKey(Integer.valueOf(bVar.f9312c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(h1.b bVar, h1.b bVar2) {
        int compare = Integer.compare(bVar.f9312c, bVar2.f9312c);
        return compare != 0 ? compare : bVar.f9311b.compareTo(bVar2.f9311b);
    }

    public static int f(List list) {
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < list.size(); i4++) {
            hashSet.add(Integer.valueOf(((h1.b) list.get(i4)).f9312c));
        }
        return hashSet.size();
    }

    private static void h(long j2, Map map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j2) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            map.remove(arrayList.get(i4));
        }
    }

    private h1.b k(List list) {
        int i4 = 0;
        for (int i5 = 0; i5 < list.size(); i5++) {
            i4 += ((h1.b) list.get(i5)).f9313d;
        }
        int nextInt = this.f9300d.nextInt(i4);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            h1.b bVar = (h1.b) list.get(i7);
            i6 += bVar.f9313d;
            if (nextInt < i6) {
                return bVar;
            }
        }
        return (h1.b) Iterables.getLast(list);
    }

    public void e(h1.b bVar, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() + j2;
        b(bVar.f9311b, elapsedRealtime, this.a);
        int i4 = bVar.f9312c;
        if (i4 != Integer.MIN_VALUE) {
            b(Integer.valueOf(i4), elapsedRealtime, this.f9298b);
        }
    }

    public int g(List list) {
        HashSet hashSet = new HashSet();
        List c2 = c(list);
        for (int i4 = 0; i4 < c2.size(); i4++) {
            hashSet.add(Integer.valueOf(((h1.b) c2.get(i4)).f9312c));
        }
        return hashSet.size();
    }

    public void i() {
        this.a.clear();
        this.f9298b.clear();
        this.f9299c.clear();
    }

    public h1.b j(List list) {
        List c2 = c(list);
        if (c2.size() < 2) {
            return (h1.b) Iterables.getFirst(c2, (Object) null);
        }
        Collections.sort(c2, new a());
        ArrayList arrayList = new ArrayList();
        int i4 = ((h1.b) c2.get(0)).f9312c;
        int i5 = 0;
        while (true) {
            if (i5 >= c2.size()) {
                break;
            }
            h1.b bVar = (h1.b) c2.get(i5);
            if (i4 == bVar.f9312c) {
                arrayList.add(new Pair(bVar.f9311b, Integer.valueOf(bVar.f9313d)));
                i5++;
            } else if (arrayList.size() == 1) {
                return (h1.b) c2.get(0);
            }
        }
        h1.b bVar2 = (h1.b) this.f9299c.get(arrayList);
        if (bVar2 != null) {
            return bVar2;
        }
        h1.b k4 = k(c2.subList(0, arrayList.size()));
        this.f9299c.put(arrayList, k4);
        return k4;
    }
}
