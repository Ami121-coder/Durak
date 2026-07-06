package v0;

import y0.n0;

/* loaded from: classes.dex */
public class q {

    /* renamed from: c, reason: collision with root package name */
    private static final String f13976c = n0.t0(0);

    /* renamed from: d, reason: collision with root package name */
    private static final String f13977d = n0.t0(1);
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13978b;

    public q(String str, String str2) {
        this.a = n0.I0(str);
        this.f13978b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return n0.c(this.a, qVar.a) && n0.c(this.f13978b, qVar.f13978b);
    }

    public int hashCode() {
        int hashCode = this.f13978b.hashCode() * 31;
        String str = this.a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
