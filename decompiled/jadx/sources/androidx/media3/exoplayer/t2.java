package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class t2 {

    /* renamed from: c, reason: collision with root package name */
    public static final t2 f7103c = new t2(0, false);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7104b;

    public t2(int i4, boolean z4) {
        this.a = i4;
        this.f7104b = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t2.class != obj.getClass()) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return this.a == t2Var.a && this.f7104b == t2Var.f7104b;
    }

    public int hashCode() {
        return (this.a << 1) + (this.f7104b ? 1 : 0);
    }
}
