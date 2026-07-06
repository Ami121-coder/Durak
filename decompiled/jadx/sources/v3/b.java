package v3;

/* loaded from: classes.dex */
public class b {
    private boolean a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14341b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14342c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14343d;

    public b(boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z4;
        this.f14341b = z5;
        this.f14342c = z6;
        this.f14343d = z7;
    }

    public boolean a() {
        return this.a;
    }

    public boolean b() {
        return this.f14342c;
    }

    public boolean c() {
        return this.f14343d;
    }

    public boolean d() {
        return this.f14341b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.f14341b == bVar.f14341b && this.f14342c == bVar.f14342c && this.f14343d == bVar.f14343d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r0 = this.a;
        int i4 = r0;
        if (this.f14341b) {
            i4 = r0 + 16;
        }
        int i5 = i4;
        if (this.f14342c) {
            i5 = i4 + 256;
        }
        return this.f14343d ? i5 + 4096 : i5;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.a), Boolean.valueOf(this.f14341b), Boolean.valueOf(this.f14342c), Boolean.valueOf(this.f14343d));
    }
}
