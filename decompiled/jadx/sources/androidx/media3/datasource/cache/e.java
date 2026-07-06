package androidx.media3.datasource.cache;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import y0.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6013b;

    /* renamed from: c, reason: collision with root package name */
    private final TreeSet f6014c;

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f6015d;

    /* renamed from: e, reason: collision with root package name */
    private c1.h f6016e;

    /* loaded from: classes.dex */
    private static final class a {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6017b;

        public a(long j2, long j4) {
            this.a = j2;
            this.f6017b = j4;
        }

        public boolean a(long j2, long j4) {
            long j5 = this.f6017b;
            if (j5 == -1) {
                return j2 >= this.a;
            }
            if (j4 == -1) {
                return false;
            }
            long j6 = this.a;
            return j6 <= j2 && j2 + j4 <= j6 + j5;
        }

        public boolean b(long j2, long j4) {
            long j5 = this.a;
            if (j5 > j2) {
                return j4 == -1 || j2 + j4 > j5;
            }
            long j6 = this.f6017b;
            return j6 == -1 || j5 + j6 > j2;
        }
    }

    public e(int i4, String str) {
        this(i4, str, c1.h.f8758c);
    }

    public e(int i4, String str, c1.h hVar) {
        this.a = i4;
        this.f6013b = str;
        this.f6016e = hVar;
        this.f6014c = new TreeSet();
        this.f6015d = new ArrayList();
    }

    public void a(i iVar) {
        this.f6014c.add(iVar);
    }

    public boolean b(c1.g gVar) {
        this.f6016e = this.f6016e.e(gVar);
        return !r2.equals(r0);
    }

    public c1.h c() {
        return this.f6016e;
    }

    public i d(long j2, long j4) {
        i i4 = i.i(this.f6013b, j2);
        i iVar = (i) this.f6014c.floor(i4);
        if (iVar != null && iVar.f8752c + iVar.f8753d > j2) {
            return iVar;
        }
        i iVar2 = (i) this.f6014c.ceiling(i4);
        if (iVar2 != null) {
            long j5 = iVar2.f8752c - j2;
            j4 = j4 == -1 ? j5 : Math.min(j5, j4);
        }
        return i.h(this.f6013b, j2, j4);
    }

    public TreeSet e() {
        return this.f6014c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f6013b.equals(eVar.f6013b) && this.f6014c.equals(eVar.f6014c) && this.f6016e.equals(eVar.f6016e);
    }

    public boolean f() {
        return this.f6014c.isEmpty();
    }

    public boolean g(long j2, long j4) {
        for (int i4 = 0; i4 < this.f6015d.size(); i4++) {
            if (((a) this.f6015d.get(i4)).a(j2, j4)) {
                return true;
            }
        }
        return false;
    }

    public boolean h() {
        return this.f6015d.isEmpty();
    }

    public int hashCode() {
        return (((this.a * 31) + this.f6013b.hashCode()) * 31) + this.f6016e.hashCode();
    }

    public boolean i(long j2, long j4) {
        for (int i4 = 0; i4 < this.f6015d.size(); i4++) {
            if (((a) this.f6015d.get(i4)).b(j2, j4)) {
                return false;
            }
        }
        this.f6015d.add(new a(j2, j4));
        return true;
    }

    public boolean j(c1.d dVar) {
        if (!this.f6014c.remove(dVar)) {
            return false;
        }
        File file = dVar.f8755f;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    public i k(i iVar, long j2, boolean z4) {
        y0.a.g(this.f6014c.remove(iVar));
        File file = (File) y0.a.e(iVar.f8755f);
        if (z4) {
            File j4 = i.j((File) y0.a.e(file.getParentFile()), this.a, iVar.f8752c, j2);
            if (file.renameTo(j4)) {
                file = j4;
            } else {
                n.h("CachedContent", "Failed to rename " + file + " to " + j4);
            }
        }
        i e4 = iVar.e(file, j2);
        this.f6014c.add(e4);
        return e4;
    }

    public void l(long j2) {
        for (int i4 = 0; i4 < this.f6015d.size(); i4++) {
            if (((a) this.f6015d.get(i4)).a == j2) {
                this.f6015d.remove(i4);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
