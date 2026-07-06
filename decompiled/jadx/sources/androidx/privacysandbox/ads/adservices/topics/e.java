package androidx.privacysandbox.ads.adservices.topics;

/* loaded from: classes.dex */
public final class e {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final long f7613b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7614c;

    public e(long j2, long j4, int i4) {
        this.a = j2;
        this.f7613b = j4;
        this.f7614c = i4;
    }

    public final long a() {
        return this.f7613b;
    }

    public final long b() {
        return this.a;
    }

    public final int c() {
        return this.f7614c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.f7613b == eVar.f7613b && this.f7614c == eVar.f7614c;
    }

    public int hashCode() {
        return (((d.a(this.a) * 31) + d.a(this.f7613b)) * 31) + this.f7614c;
    }

    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.a + ", ModelVersion=" + this.f7613b + ", TopicCode=" + this.f7614c + " }");
    }
}
