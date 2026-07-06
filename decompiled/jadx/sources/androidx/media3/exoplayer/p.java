package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class p {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.a f6745b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.a f6746c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6747d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6748e;

    public p(String str, androidx.media3.common.a aVar, androidx.media3.common.a aVar2, int i4, int i5) {
        y0.a.a(i4 == 0 || i5 == 0);
        this.a = y0.a.d(str);
        this.f6745b = (androidx.media3.common.a) y0.a.e(aVar);
        this.f6746c = (androidx.media3.common.a) y0.a.e(aVar2);
        this.f6747d = i4;
        this.f6748e = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.f6747d == pVar.f6747d && this.f6748e == pVar.f6748e && this.a.equals(pVar.a) && this.f6745b.equals(pVar.f6745b) && this.f6746c.equals(pVar.f6746c);
    }

    public int hashCode() {
        return ((((((((527 + this.f6747d) * 31) + this.f6748e) * 31) + this.a.hashCode()) * 31) + this.f6745b.hashCode()) * 31) + this.f6746c.hashCode();
    }
}
