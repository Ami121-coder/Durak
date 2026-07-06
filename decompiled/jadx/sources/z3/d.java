package z3;

/* loaded from: classes.dex */
public class d {
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public Long f15006b;

    public d(String str, long j2) {
        this.a = str;
        this.f15006b = Long.valueOf(j2);
    }

    public d(String str, boolean z4) {
        this(str, z4 ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!this.a.equals(dVar.a)) {
            return false;
        }
        Long l4 = this.f15006b;
        Long l5 = dVar.f15006b;
        return l4 != null ? l4.equals(l5) : l5 == null;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        Long l4 = this.f15006b;
        return hashCode + (l4 != null ? l4.hashCode() : 0);
    }
}
