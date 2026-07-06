package h1;

import android.net.Uri;
import y0.i0;

/* loaded from: classes.dex */
public final class i {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9352b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9353c;

    /* renamed from: d, reason: collision with root package name */
    private int f9354d;

    public i(String str, long j2, long j4) {
        this.f9353c = str == null ? "" : str;
        this.a = j2;
        this.f9352b = j4;
    }

    public i a(i iVar, String str) {
        String c2 = c(str);
        if (iVar != null && c2.equals(iVar.c(str))) {
            long j2 = this.f9352b;
            if (j2 != -1) {
                long j4 = this.a;
                if (j4 + j2 == iVar.a) {
                    long j5 = iVar.f9352b;
                    return new i(c2, j4, j5 != -1 ? j2 + j5 : -1L);
                }
            }
            long j6 = iVar.f9352b;
            if (j6 != -1) {
                long j7 = iVar.a;
                if (j7 + j6 == this.a) {
                    return new i(c2, j7, j2 != -1 ? j6 + j2 : -1L);
                }
            }
        }
        return null;
    }

    public Uri b(String str) {
        return i0.f(str, this.f9353c);
    }

    public String c(String str) {
        return i0.e(str, this.f9353c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.f9352b == iVar.f9352b && this.f9353c.equals(iVar.f9353c);
    }

    public int hashCode() {
        if (this.f9354d == 0) {
            this.f9354d = ((((527 + ((int) this.a)) * 31) + ((int) this.f9352b)) * 31) + this.f9353c.hashCode();
        }
        return this.f9354d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f9353c + ", start=" + this.a + ", length=" + this.f9352b + ")";
    }
}
