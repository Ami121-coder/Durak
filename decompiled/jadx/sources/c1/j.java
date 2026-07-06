package c1;

import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.b;
import java.util.Comparator;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class j implements b {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final TreeSet f8760b = new TreeSet((Comparator) new i());

    /* renamed from: c, reason: collision with root package name */
    private long f8761c;

    public j(long j2) {
        this.a = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(d dVar, d dVar2) {
        long j2 = dVar.f8756g;
        long j4 = dVar2.f8756g;
        return j2 - j4 == 0 ? dVar.compareTo(dVar2) : j2 < j4 ? -1 : 1;
    }

    private void i(Cache cache, long j2) {
        while (this.f8761c + j2 > this.a && !this.f8760b.isEmpty()) {
            cache.b((d) this.f8760b.first());
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void a(Cache cache, d dVar) {
        this.f8760b.remove(dVar);
        this.f8761c -= dVar.f8753d;
    }

    @Override // androidx.media3.datasource.cache.b
    public boolean b() {
        return true;
    }

    @Override // androidx.media3.datasource.cache.b
    public void c(Cache cache, String str, long j2, long j4) {
        if (j4 != -1) {
            i(cache, j4);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void d(Cache cache, d dVar) {
        this.f8760b.add(dVar);
        this.f8761c += dVar.f8753d;
        i(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.b
    public void e() {
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void f(Cache cache, d dVar, d dVar2) {
        a(cache, dVar);
        d(cache, dVar2);
    }
}
