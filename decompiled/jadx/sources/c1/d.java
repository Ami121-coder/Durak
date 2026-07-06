package c1;

import java.io.File;

/* loaded from: classes.dex */
public abstract class d implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public final String f8751b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8752c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8753d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8754e;

    /* renamed from: f, reason: collision with root package name */
    public final File f8755f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8756g;

    public d(String str, long j2, long j4, long j5, File file) {
        this.f8751b = str;
        this.f8752c = j2;
        this.f8753d = j4;
        this.f8754e = file != null;
        this.f8755f = file;
        this.f8756g = j5;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        if (!this.f8751b.equals(dVar.f8751b)) {
            return this.f8751b.compareTo(dVar.f8751b);
        }
        long j2 = this.f8752c - dVar.f8752c;
        if (j2 == 0) {
            return 0;
        }
        return j2 < 0 ? -1 : 1;
    }

    public boolean b() {
        return !this.f8754e;
    }

    public boolean c() {
        return this.f8753d == -1;
    }

    public String toString() {
        return "[" + this.f8752c + ", " + this.f8753d + "]";
    }
}
