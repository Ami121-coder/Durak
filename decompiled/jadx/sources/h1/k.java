package h1;

import com.google.common.math.BigIntegerMath;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public abstract class k {
    final i a;

    /* renamed from: b, reason: collision with root package name */
    final long f9368b;

    /* renamed from: c, reason: collision with root package name */
    final long f9369c;

    /* loaded from: classes.dex */
    public static abstract class a extends k {

        /* renamed from: d, reason: collision with root package name */
        final long f9370d;

        /* renamed from: e, reason: collision with root package name */
        final long f9371e;

        /* renamed from: f, reason: collision with root package name */
        final List f9372f;

        /* renamed from: g, reason: collision with root package name */
        private final long f9373g;

        /* renamed from: h, reason: collision with root package name */
        private final long f9374h;

        /* renamed from: i, reason: collision with root package name */
        final long f9375i;

        public a(i iVar, long j2, long j4, long j5, long j6, List list, long j7, long j8, long j9) {
            super(iVar, j2, j4);
            this.f9370d = j5;
            this.f9371e = j6;
            this.f9372f = list;
            this.f9375i = j7;
            this.f9373g = j8;
            this.f9374h = j9;
        }

        public long c(long j2, long j4) {
            long g4 = g(j2);
            return g4 != -1 ? g4 : (int) (i((j4 - this.f9374h) + this.f9375i, j2) - d(j2, j4));
        }

        public long d(long j2, long j4) {
            if (g(j2) == -1) {
                long j5 = this.f9373g;
                if (j5 != -9223372036854775807L) {
                    return Math.max(e(), i((j4 - this.f9374h) - j5, j2));
                }
            }
            return e();
        }

        public long e() {
            return this.f9370d;
        }

        public long f(long j2, long j4) {
            if (this.f9372f != null) {
                return -9223372036854775807L;
            }
            long d3 = d(j2, j4) + c(j2, j4);
            return (j(d3) + h(d3, j2)) - this.f9375i;
        }

        public abstract long g(long j2);

        public final long h(long j2, long j4) {
            List list = this.f9372f;
            if (list != null) {
                return (((d) list.get((int) (j2 - this.f9370d))).f9380b * 1000000) / this.f9368b;
            }
            long g4 = g(j4);
            return (g4 == -1 || j2 != (e() + g4) - 1) ? (this.f9371e * 1000000) / this.f9368b : j4 - j(j2);
        }

        public long i(long j2, long j4) {
            long e4 = e();
            long g4 = g(j4);
            if (g4 == 0) {
                return e4;
            }
            if (this.f9372f == null) {
                long j5 = this.f9370d + (j2 / ((this.f9371e * 1000000) / this.f9368b));
                return j5 < e4 ? e4 : g4 == -1 ? j5 : Math.min(j5, (e4 + g4) - 1);
            }
            long j6 = (g4 + e4) - 1;
            long j7 = e4;
            while (j7 <= j6) {
                long j8 = ((j6 - j7) / 2) + j7;
                long j9 = j(j8);
                if (j9 < j2) {
                    j7 = j8 + 1;
                } else {
                    if (j9 <= j2) {
                        return j8;
                    }
                    j6 = j8 - 1;
                }
            }
            return j7 == e4 ? j7 : j6;
        }

        public final long j(long j2) {
            List list = this.f9372f;
            return n0.S0(list != null ? ((d) list.get((int) (j2 - this.f9370d))).a - this.f9369c : (j2 - this.f9370d) * this.f9371e, 1000000L, this.f9368b);
        }

        public abstract i k(j jVar, long j2);

        public boolean l() {
            return this.f9372f != null;
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends a {

        /* renamed from: j, reason: collision with root package name */
        final List f9376j;

        public b(i iVar, long j2, long j4, long j5, long j6, List list, long j7, List list2, long j8, long j9) {
            super(iVar, j2, j4, j5, j6, list, j7, j8, j9);
            this.f9376j = list2;
        }

        @Override // h1.k.a
        public long g(long j2) {
            return this.f9376j.size();
        }

        @Override // h1.k.a
        public i k(j jVar, long j2) {
            return (i) this.f9376j.get((int) (j2 - this.f9370d));
        }

        @Override // h1.k.a
        public boolean l() {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static final class c extends a {

        /* renamed from: j, reason: collision with root package name */
        final n f9377j;

        /* renamed from: k, reason: collision with root package name */
        final n f9378k;

        /* renamed from: l, reason: collision with root package name */
        final long f9379l;

        public c(i iVar, long j2, long j4, long j5, long j6, long j7, List list, long j8, n nVar, n nVar2, long j9, long j10) {
            super(iVar, j2, j4, j5, j7, list, j8, j9, j10);
            this.f9377j = nVar;
            this.f9378k = nVar2;
            this.f9379l = j6;
        }

        @Override // h1.k
        public i a(j jVar) {
            n nVar = this.f9377j;
            if (nVar == null) {
                return super.a(jVar);
            }
            androidx.media3.common.a aVar = jVar.f9355b;
            return new i(nVar.a(aVar.a, 0L, aVar.f5721i, 0L), 0L, -1L);
        }

        @Override // h1.k.a
        public long g(long j2) {
            if (this.f9372f != null) {
                return r0.size();
            }
            long j4 = this.f9379l;
            if (j4 != -1) {
                return (j4 - this.f9370d) + 1;
            }
            if (j2 != -9223372036854775807L) {
                return BigIntegerMath.divide(BigInteger.valueOf(j2).multiply(BigInteger.valueOf(this.f9368b)), BigInteger.valueOf(this.f9371e).multiply(BigInteger.valueOf(1000000L)), RoundingMode.CEILING).longValue();
            }
            return -1L;
        }

        @Override // h1.k.a
        public i k(j jVar, long j2) {
            List list = this.f9372f;
            long j4 = list != null ? ((d) list.get((int) (j2 - this.f9370d))).a : (j2 - this.f9370d) * this.f9371e;
            n nVar = this.f9378k;
            androidx.media3.common.a aVar = jVar.f9355b;
            return new i(nVar.a(aVar.a, j2, aVar.f5721i, j4), 0L, -1L);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        final long a;

        /* renamed from: b, reason: collision with root package name */
        final long f9380b;

        public d(long j2, long j4) {
            this.a = j2;
            this.f9380b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.a == dVar.a && this.f9380b == dVar.f9380b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.f9380b);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends k {

        /* renamed from: d, reason: collision with root package name */
        final long f9381d;

        /* renamed from: e, reason: collision with root package name */
        final long f9382e;

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }

        public e(i iVar, long j2, long j4, long j5, long j6) {
            super(iVar, j2, j4);
            this.f9381d = j5;
            this.f9382e = j6;
        }

        public i c() {
            long j2 = this.f9382e;
            if (j2 <= 0) {
                return null;
            }
            return new i(null, this.f9381d, j2);
        }
    }

    public k(i iVar, long j2, long j4) {
        this.a = iVar;
        this.f9368b = j2;
        this.f9369c = j4;
    }

    public i a(j jVar) {
        return this.a;
    }

    public long b() {
        return n0.S0(this.f9369c, 1000000L, this.f9368b);
    }
}
