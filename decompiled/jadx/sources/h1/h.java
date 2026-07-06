package h1;

import y0.n0;

/* loaded from: classes.dex */
public final class h {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9348b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9349c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9350d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9351e;

    public h(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.f9348b = str2;
        this.f9349c = str3;
        this.f9350d = str4;
        this.f9351e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return n0.c(this.a, hVar.a) && n0.c(this.f9348b, hVar.f9348b) && n0.c(this.f9349c, hVar.f9349c) && n0.c(this.f9350d, hVar.f9350d) && n0.c(this.f9351e, hVar.f9351e);
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9348b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9349c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f9350d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f9351e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
