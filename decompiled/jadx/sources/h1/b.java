package h1;

import com.google.common.base.Objects;

/* loaded from: classes.dex */
public final class b {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9311b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9312c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9313d;

    public b(String str, String str2, int i4, int i5) {
        this.a = str;
        this.f9311b = str2;
        this.f9312c = i4;
        this.f9313d = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9312c == bVar.f9312c && this.f9313d == bVar.f9313d && Objects.equal(this.a, bVar.a) && Objects.equal(this.f9311b, bVar.f9311b);
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.a, this.f9311b, Integer.valueOf(this.f9312c), Integer.valueOf(this.f9313d)});
    }
}
