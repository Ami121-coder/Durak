package v1;

import java.util.Arrays;

/* loaded from: classes.dex */
public interface s0 {

    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final byte[] f14261b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14262c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14263d;

        public a(int i4, byte[] bArr, int i5, int i6) {
            this.a = i4;
            this.f14261b = bArr;
            this.f14262c = i5;
            this.f14263d = i6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f14262c == aVar.f14262c && this.f14263d == aVar.f14263d && Arrays.equals(this.f14261b, aVar.f14261b);
        }

        public int hashCode() {
            return (((((this.a * 31) + Arrays.hashCode(this.f14261b)) * 31) + this.f14262c) * 31) + this.f14263d;
        }
    }

    void a(long j2, int i4, int i5, int i6, a aVar);

    void b(androidx.media3.common.a aVar);

    void c(y0.b0 b0Var, int i4, int i5);

    int d(v0.i iVar, int i4, boolean z4);

    void e(y0.b0 b0Var, int i4);

    int f(v0.i iVar, int i4, boolean z4, int i5);
}
