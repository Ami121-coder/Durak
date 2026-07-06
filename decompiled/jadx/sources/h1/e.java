package h1;

import y0.n0;

/* loaded from: classes.dex */
public final class e {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9338b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9339c;

    public e(String str, String str2, String str3) {
        this.a = str;
        this.f9338b = str2;
        this.f9339c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return n0.c(this.a, eVar.a) && n0.c(this.f9338b, eVar.f9338b) && n0.c(this.f9339c, eVar.f9339c);
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f9338b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9339c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
