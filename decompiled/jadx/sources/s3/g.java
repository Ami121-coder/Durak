package s3;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.m;
import androidx.work.q;
import androidx.work.s;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class g extends q {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13581j = androidx.work.k.f("WorkContinuationImpl");
    private final j a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13582b;

    /* renamed from: c, reason: collision with root package name */
    private final ExistingWorkPolicy f13583c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13584d;

    /* renamed from: e, reason: collision with root package name */
    private final List f13585e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13586f;

    /* renamed from: g, reason: collision with root package name */
    private final List f13587g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13588h;

    /* renamed from: i, reason: collision with root package name */
    private m f13589i;

    public g(j jVar, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.a = jVar;
        this.f13582b = str;
        this.f13583c = existingWorkPolicy;
        this.f13584d = list;
        this.f13587g = list2;
        this.f13585e = new ArrayList(list.size());
        this.f13586f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f13586f.addAll(((g) it.next()).f13586f);
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            String a = ((s) list.get(i4)).a();
            this.f13585e.add(a);
            this.f13586f.add(a);
        }
    }

    public g(j jVar, List list) {
        this(jVar, null, ExistingWorkPolicy.KEEP, list, null);
    }

    private static boolean i(g gVar, Set set) {
        set.addAll(gVar.c());
        Set l4 = l(gVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (l4.contains((String) it.next())) {
                return true;
            }
        }
        List e4 = gVar.e();
        if (e4 != null && !e4.isEmpty()) {
            Iterator it2 = e4.iterator();
            while (it2.hasNext()) {
                if (i((g) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.c());
        return false;
    }

    public static Set l(g gVar) {
        HashSet hashSet = new HashSet();
        List e4 = gVar.e();
        if (e4 != null && !e4.isEmpty()) {
            Iterator it = e4.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((g) it.next()).c());
            }
        }
        return hashSet;
    }

    public m a() {
        if (this.f13588h) {
            androidx.work.k.c().h(f13581j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f13585e)), new Throwable[0]);
        } else {
            a4.b bVar = new a4.b(this);
            this.a.p().b(bVar);
            this.f13589i = bVar.d();
        }
        return this.f13589i;
    }

    public ExistingWorkPolicy b() {
        return this.f13583c;
    }

    public List c() {
        return this.f13585e;
    }

    public String d() {
        return this.f13582b;
    }

    public List e() {
        return this.f13587g;
    }

    public List f() {
        return this.f13584d;
    }

    public j g() {
        return this.a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f13588h;
    }

    public void k() {
        this.f13588h = true;
    }
}
