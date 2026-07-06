package v0;

import android.net.Uri;
import java.util.Arrays;
import v0.r;
import y0.n0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f13759g = new a(null, new C0134a[0], 0, -9223372036854775807L, 0);

    /* renamed from: h, reason: collision with root package name */
    private static final C0134a f13760h = new C0134a(0).i(0);

    /* renamed from: i, reason: collision with root package name */
    private static final String f13761i = n0.t0(1);

    /* renamed from: j, reason: collision with root package name */
    private static final String f13762j = n0.t0(2);

    /* renamed from: k, reason: collision with root package name */
    private static final String f13763k = n0.t0(3);

    /* renamed from: l, reason: collision with root package name */
    private static final String f13764l = n0.t0(4);
    public final Object a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13765b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13766c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13767d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13768e;

    /* renamed from: f, reason: collision with root package name */
    private final C0134a[] f13769f;

    /* renamed from: v0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0134a {

        /* renamed from: j, reason: collision with root package name */
        private static final String f13770j = n0.t0(0);

        /* renamed from: k, reason: collision with root package name */
        private static final String f13771k = n0.t0(1);

        /* renamed from: l, reason: collision with root package name */
        private static final String f13772l = n0.t0(2);

        /* renamed from: m, reason: collision with root package name */
        private static final String f13773m = n0.t0(3);

        /* renamed from: n, reason: collision with root package name */
        private static final String f13774n = n0.t0(4);

        /* renamed from: o, reason: collision with root package name */
        private static final String f13775o = n0.t0(5);

        /* renamed from: p, reason: collision with root package name */
        private static final String f13776p = n0.t0(6);

        /* renamed from: q, reason: collision with root package name */
        private static final String f13777q = n0.t0(7);

        /* renamed from: r, reason: collision with root package name */
        static final String f13778r = n0.t0(8);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13779b;

        /* renamed from: c, reason: collision with root package name */
        public final int f13780c;

        /* renamed from: d, reason: collision with root package name */
        public final Uri[] f13781d;

        /* renamed from: e, reason: collision with root package name */
        public final r[] f13782e;

        /* renamed from: f, reason: collision with root package name */
        public final int[] f13783f;

        /* renamed from: g, reason: collision with root package name */
        public final long[] f13784g;

        /* renamed from: h, reason: collision with root package name */
        public final long f13785h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f13786i;

        public C0134a(long j2) {
            this(j2, -1, -1, new int[0], new r[0], new long[0], 0L, false);
        }

        private C0134a(long j2, int i4, int i5, int[] iArr, r[] rVarArr, long[] jArr, long j4, boolean z4) {
            int i6 = 0;
            y0.a.a(iArr.length == rVarArr.length);
            this.a = j2;
            this.f13779b = i4;
            this.f13780c = i5;
            this.f13783f = iArr;
            this.f13782e = rVarArr;
            this.f13784g = jArr;
            this.f13785h = j4;
            this.f13786i = z4;
            this.f13781d = new Uri[rVarArr.length];
            while (true) {
                Uri[] uriArr = this.f13781d;
                if (i6 >= uriArr.length) {
                    return;
                }
                r rVar = rVarArr[i6];
                uriArr[i6] = rVar == null ? null : ((r.h) y0.a.e(rVar.f13986b)).a;
                i6++;
            }
        }

        private static long[] b(long[] jArr, int i4) {
            int length = jArr.length;
            int max = Math.max(i4, length);
            long[] copyOf = Arrays.copyOf(jArr, max);
            Arrays.fill(copyOf, length, max, -9223372036854775807L);
            return copyOf;
        }

        private static int[] c(int[] iArr, int i4) {
            int length = iArr.length;
            int max = Math.max(i4, length);
            int[] copyOf = Arrays.copyOf(iArr, max);
            Arrays.fill(copyOf, length, max, 0);
            return copyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean g() {
            return this.f13786i && this.a == Long.MIN_VALUE && this.f13779b == -1;
        }

        public int d() {
            return e(-1);
        }

        public int e(int i4) {
            int i5;
            int i6 = i4 + 1;
            while (true) {
                int[] iArr = this.f13783f;
                if (i6 >= iArr.length || this.f13786i || (i5 = iArr[i6]) == 0 || i5 == 1) {
                    break;
                }
                i6++;
            }
            return i6;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0134a.class != obj.getClass()) {
                return false;
            }
            C0134a c0134a = (C0134a) obj;
            return this.a == c0134a.a && this.f13779b == c0134a.f13779b && this.f13780c == c0134a.f13780c && Arrays.equals(this.f13782e, c0134a.f13782e) && Arrays.equals(this.f13783f, c0134a.f13783f) && Arrays.equals(this.f13784g, c0134a.f13784g) && this.f13785h == c0134a.f13785h && this.f13786i == c0134a.f13786i;
        }

        public boolean f() {
            if (this.f13779b == -1) {
                return true;
            }
            for (int i4 = 0; i4 < this.f13779b; i4++) {
                int i5 = this.f13783f[i4];
                if (i5 == 0 || i5 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean h() {
            return this.f13779b == -1 || d() < this.f13779b;
        }

        public int hashCode() {
            int i4 = ((this.f13779b * 31) + this.f13780c) * 31;
            long j2 = this.a;
            int hashCode = (((((((i4 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Arrays.hashCode(this.f13782e)) * 31) + Arrays.hashCode(this.f13783f)) * 31) + Arrays.hashCode(this.f13784g)) * 31;
            long j4 = this.f13785h;
            return ((hashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f13786i ? 1 : 0);
        }

        public C0134a i(int i4) {
            int[] c2 = c(this.f13783f, i4);
            long[] b2 = b(this.f13784g, i4);
            return new C0134a(this.a, i4, this.f13780c, c2, (r[]) Arrays.copyOf(this.f13782e, i4), b2, this.f13785h, this.f13786i);
        }
    }

    private a(Object obj, C0134a[] c0134aArr, long j2, long j4, int i4) {
        this.a = obj;
        this.f13766c = j2;
        this.f13767d = j4;
        this.f13765b = c0134aArr.length + i4;
        this.f13769f = c0134aArr;
        this.f13768e = i4;
    }

    private boolean e(long j2, long j4, int i4) {
        if (j2 == Long.MIN_VALUE) {
            return false;
        }
        C0134a a = a(i4);
        long j5 = a.a;
        return j5 == Long.MIN_VALUE ? j4 == -9223372036854775807L || (a.f13786i && a.f13779b == -1) || j2 < j4 : j2 < j5;
    }

    public C0134a a(int i4) {
        int i5 = this.f13768e;
        return i4 < i5 ? f13760h : this.f13769f[i4 - i5];
    }

    public int b(long j2, long j4) {
        if (j2 == Long.MIN_VALUE) {
            return -1;
        }
        if (j4 != -9223372036854775807L && j2 >= j4) {
            return -1;
        }
        int i4 = this.f13768e;
        while (i4 < this.f13765b && ((a(i4).a != Long.MIN_VALUE && a(i4).a <= j2) || !a(i4).h())) {
            i4++;
        }
        if (i4 < this.f13765b) {
            return i4;
        }
        return -1;
    }

    public int c(long j2, long j4) {
        int i4 = this.f13765b - 1;
        int i5 = i4 - (d(i4) ? 1 : 0);
        while (i5 >= 0 && e(j2, j4, i5)) {
            i5--;
        }
        if (i5 < 0 || !a(i5).f()) {
            return -1;
        }
        return i5;
    }

    public boolean d(int i4) {
        return i4 == this.f13765b - 1 && a(i4).g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return n0.c(this.a, aVar.a) && this.f13765b == aVar.f13765b && this.f13766c == aVar.f13766c && this.f13767d == aVar.f13767d && this.f13768e == aVar.f13768e && Arrays.equals(this.f13769f, aVar.f13769f);
    }

    public int hashCode() {
        int i4 = this.f13765b * 31;
        Object obj = this.a;
        return ((((((((i4 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f13766c)) * 31) + ((int) this.f13767d)) * 31) + this.f13768e) * 31) + Arrays.hashCode(this.f13769f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f13766c);
        sb.append(", adGroups=[");
        for (int i4 = 0; i4 < this.f13769f.length; i4++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f13769f[i4].a);
            sb.append(", ads=[");
            for (int i5 = 0; i5 < this.f13769f[i4].f13783f.length; i5++) {
                sb.append("ad(state=");
                int i6 = this.f13769f[i4].f13783f[i5];
                if (i6 == 0) {
                    sb.append('_');
                } else if (i6 == 1) {
                    sb.append('R');
                } else if (i6 == 2) {
                    sb.append('S');
                } else if (i6 == 3) {
                    sb.append('P');
                } else if (i6 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f13769f[i4].f13784g[i5]);
                sb.append(')');
                if (i5 < this.f13769f[i4].f13783f.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i4 < this.f13769f.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
