package v1;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: c, reason: collision with root package name */
    public static final n0 f14243c = new n0(0, 0);
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14244b;

    public n0(long j2, long j4) {
        this.a = j2;
        this.f14244b = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.a == n0Var.a && this.f14244b == n0Var.f14244b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.f14244b);
    }

    public String toString() {
        return "[timeUs=" + this.a + ", position=" + this.f14244b + "]";
    }
}
