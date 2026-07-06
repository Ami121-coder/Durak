package q1;

import androidx.media3.exoplayer.source.r;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.MultimapBuilder;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o1.l;
import o1.m;
import q1.y;
import y0.d;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: h, reason: collision with root package name */
    private final r1.e f13129h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13130i;

    /* renamed from: j, reason: collision with root package name */
    private final long f13131j;

    /* renamed from: k, reason: collision with root package name */
    private final long f13132k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13133l;

    /* renamed from: m, reason: collision with root package name */
    private final int f13134m;

    /* renamed from: n, reason: collision with root package name */
    private final float f13135n;

    /* renamed from: o, reason: collision with root package name */
    private final float f13136o;

    /* renamed from: p, reason: collision with root package name */
    private final ImmutableList f13137p;

    /* renamed from: q, reason: collision with root package name */
    private final d f13138q;

    /* renamed from: r, reason: collision with root package name */
    private float f13139r;

    /* renamed from: s, reason: collision with root package name */
    private int f13140s;

    /* renamed from: t, reason: collision with root package name */
    private int f13141t;

    /* renamed from: u, reason: collision with root package name */
    private long f13142u;

    /* renamed from: v, reason: collision with root package name */
    private l f13143v;

    /* renamed from: w, reason: collision with root package name */
    private long f13144w;

    /* renamed from: q1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0122a {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f13145b;

        public C0122a(long j2, long j4) {
            this.a = j2;
            this.f13145b = j4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0122a)) {
                return false;
            }
            C0122a c0122a = (C0122a) obj;
            return this.a == c0122a.a && this.f13145b == c0122a.f13145b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.f13145b);
        }
    }

    /* loaded from: classes.dex */
    public static class b implements y.b {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final int f13146b;

        /* renamed from: c, reason: collision with root package name */
        private final int f13147c;

        /* renamed from: d, reason: collision with root package name */
        private final int f13148d;

        /* renamed from: e, reason: collision with root package name */
        private final int f13149e;

        /* renamed from: f, reason: collision with root package name */
        private final float f13150f;

        /* renamed from: g, reason: collision with root package name */
        private final float f13151g;

        /* renamed from: h, reason: collision with root package name */
        private final d f13152h;

        public b() {
            this(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND, 25000, 25000, 0.7f);
        }

        public b(int i4, int i5, int i6, float f4) {
            this(i4, i5, i6, 1279, 719, f4, 0.75f, d.a);
        }

        public b(int i4, int i5, int i6, int i7, int i8, float f4, float f5, d dVar) {
            this.a = i4;
            this.f13146b = i5;
            this.f13147c = i6;
            this.f13148d = i7;
            this.f13149e = i8;
            this.f13150f = f4;
            this.f13151g = f5;
            this.f13152h = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // q1.y.b
        public final y[] a(y.a[] aVarArr, r1.e eVar, r.b bVar, v0.b0 b0Var) {
            ImmutableList A = a.A(aVarArr);
            y[] yVarArr = new y[aVarArr.length];
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                y.a aVar = aVarArr[i4];
                if (aVar != null) {
                    int[] iArr = aVar.f13241b;
                    if (iArr.length != 0) {
                        yVarArr[i4] = iArr.length == 1 ? new z(aVar.a, iArr[0], aVar.f13242c) : b(aVar.a, iArr, aVar.f13242c, eVar, (ImmutableList) A.get(i4));
                    }
                }
            }
            return yVarArr;
        }

        protected a b(v0.c0 c0Var, int[] iArr, int i4, r1.e eVar, ImmutableList immutableList) {
            return new a(c0Var, iArr, i4, eVar, this.a, this.f13146b, this.f13147c, this.f13148d, this.f13149e, this.f13150f, this.f13151g, immutableList, this.f13152h);
        }
    }

    protected a(v0.c0 c0Var, int[] iArr, int i4, r1.e eVar, long j2, long j4, long j5, int i5, int i6, float f4, float f5, List list, d dVar) {
        super(c0Var, iArr, i4);
        r1.e eVar2;
        long j6;
        if (j5 < j2) {
            n.h("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            eVar2 = eVar;
            j6 = j2;
        } else {
            eVar2 = eVar;
            j6 = j5;
        }
        this.f13129h = eVar2;
        this.f13130i = j2 * 1000;
        this.f13131j = j4 * 1000;
        this.f13132k = j6 * 1000;
        this.f13133l = i5;
        this.f13134m = i6;
        this.f13135n = f4;
        this.f13136o = f5;
        this.f13137p = ImmutableList.copyOf(list);
        this.f13138q = dVar;
        this.f13139r = 1.0f;
        this.f13141t = 0;
        this.f13142u = -9223372036854775807L;
        this.f13144w = -2147483647L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ImmutableList A(y.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (y.a aVar : aVarArr) {
            if (aVar == null || aVar.f13241b.length <= 1) {
                arrayList.add(null);
            } else {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add(new C0122a(0L, 0L));
                arrayList.add(builder);
            }
        }
        long[][] F = F(aVarArr);
        int[] iArr = new int[F.length];
        long[] jArr = new long[F.length];
        for (int i4 = 0; i4 < F.length; i4++) {
            long[] jArr2 = F[i4];
            jArr[i4] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        x(arrayList, jArr);
        ImmutableList G = G(F);
        for (int i5 = 0; i5 < G.size(); i5++) {
            int intValue = ((Integer) G.get(i5)).intValue();
            int i6 = iArr[intValue] + 1;
            iArr[intValue] = i6;
            jArr[intValue] = F[intValue][i6];
            x(arrayList, jArr);
        }
        for (int i7 = 0; i7 < aVarArr.length; i7++) {
            if (arrayList.get(i7) != null) {
                jArr[i7] = jArr[i7] * 2;
            }
        }
        x(arrayList, jArr);
        ImmutableList.Builder builder2 = ImmutableList.builder();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ImmutableList.Builder builder3 = (ImmutableList.Builder) arrayList.get(i8);
            builder2.add(builder3 == null ? ImmutableList.of() : builder3.build());
        }
        return builder2.build();
    }

    private long B(long j2) {
        long H = H(j2);
        if (this.f13137p.isEmpty()) {
            return H;
        }
        int i4 = 1;
        while (i4 < this.f13137p.size() - 1 && ((C0122a) this.f13137p.get(i4)).a < H) {
            i4++;
        }
        C0122a c0122a = (C0122a) this.f13137p.get(i4 - 1);
        C0122a c0122a2 = (C0122a) this.f13137p.get(i4);
        long j4 = c0122a.a;
        float f4 = ((float) (H - j4)) / ((float) (c0122a2.a - j4));
        return c0122a.f13145b + (f4 * ((float) (c0122a2.f13145b - r2)));
    }

    private long C(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        l lVar = (l) Iterables.getLast(list);
        long j2 = lVar.f12965g;
        if (j2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j4 = lVar.f12966h;
        if (j4 != -9223372036854775807L) {
            return j4 - j2;
        }
        return -9223372036854775807L;
    }

    private long E(m[] mVarArr, List list) {
        int i4 = this.f13140s;
        if (i4 < mVarArr.length && mVarArr[i4].next()) {
            m mVar = mVarArr[this.f13140s];
            return mVar.b() - mVar.a();
        }
        for (m mVar2 : mVarArr) {
            if (mVar2.next()) {
                return mVar2.b() - mVar2.a();
            }
        }
        return C(list);
    }

    private static long[][] F(y.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length];
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            y.a aVar = aVarArr[i4];
            if (aVar == null) {
                jArr[i4] = new long[0];
            } else {
                jArr[i4] = new long[aVar.f13241b.length];
                int i5 = 0;
                while (true) {
                    int[] iArr = aVar.f13241b;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    long j2 = aVar.a.a(iArr[i5]).f5721i;
                    long[] jArr2 = jArr[i4];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr2[i5] = j2;
                    i5++;
                }
                Arrays.sort(jArr[i4]);
            }
        }
        return jArr;
    }

    private static ImmutableList G(long[][] jArr) {
        ListMultimap build = MultimapBuilder.treeKeys().arrayListValues().build();
        for (int i4 = 0; i4 < jArr.length; i4++) {
            long[] jArr2 = jArr[i4];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i5 = 0;
                while (true) {
                    long[] jArr3 = jArr[i4];
                    double d3 = 0.0d;
                    if (i5 >= jArr3.length) {
                        break;
                    }
                    long j2 = jArr3[i5];
                    if (j2 != -1) {
                        d3 = Math.log(j2);
                    }
                    dArr[i5] = d3;
                    i5++;
                }
                int i6 = length - 1;
                double d4 = dArr[i6] - dArr[0];
                int i7 = 0;
                while (i7 < i6) {
                    double d5 = dArr[i7];
                    i7++;
                    build.put(Double.valueOf(d4 == 0.0d ? 1.0d : (((d5 + dArr[i7]) * 0.5d) - dArr[0]) / d4), Integer.valueOf(i4));
                }
            }
        }
        return ImmutableList.copyOf(build.values());
    }

    private long H(long j2) {
        long c2 = this.f13129h.c();
        this.f13144w = c2;
        long j4 = ((float) c2) * this.f13135n;
        if (this.f13129h.a() == -9223372036854775807L || j2 == -9223372036854775807L) {
            return ((float) j4) / this.f13139r;
        }
        float f4 = (float) j2;
        return (((float) j4) * Math.max((f4 / this.f13139r) - ((float) r2), 0.0f)) / f4;
    }

    private long I(long j2, long j4) {
        if (j2 == -9223372036854775807L) {
            return this.f13130i;
        }
        if (j4 != -9223372036854775807L) {
            j2 -= j4;
        }
        return Math.min(((float) j2) * this.f13136o, this.f13130i);
    }

    private static void x(List list, long[] jArr) {
        long j2 = 0;
        for (long j4 : jArr) {
            j2 += j4;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            ImmutableList.Builder builder = (ImmutableList.Builder) list.get(i4);
            if (builder != null) {
                builder.add(new C0122a(j2, jArr[i4]));
            }
        }
    }

    private int z(long j2, long j4) {
        long B = B(j4);
        int i4 = 0;
        for (int i5 = 0; i5 < ((c) this).b; i5++) {
            if (j2 == Long.MIN_VALUE || !a(i5, j2)) {
                androidx.media3.common.a e4 = e(i5);
                if (y(e4, e4.f5721i, B)) {
                    return i5;
                }
                i4 = i5;
            }
        }
        return i4;
    }

    protected long D() {
        return this.f13132k;
    }

    protected boolean J(long j2, List list) {
        long j4 = this.f13142u;
        return j4 == -9223372036854775807L || j2 - j4 >= 1000 || !(list.isEmpty() || ((l) Iterables.getLast(list)).equals(this.f13143v));
    }

    public int c() {
        return this.f13140s;
    }

    public void d(long j2, long j4, long j5, List list, m[] mVarArr) {
        long elapsedRealtime = this.f13138q.elapsedRealtime();
        long E = E(mVarArr, list);
        int i4 = this.f13141t;
        if (i4 == 0) {
            this.f13141t = 1;
            this.f13140s = z(elapsedRealtime, E);
            return;
        }
        int i5 = this.f13140s;
        int b2 = list.isEmpty() ? -1 : b(((l) Iterables.getLast(list)).f12962d);
        if (b2 != -1) {
            i4 = ((l) Iterables.getLast(list)).f12963e;
            i5 = b2;
        }
        int z4 = z(elapsedRealtime, E);
        if (z4 != i5 && !a(i5, elapsedRealtime)) {
            androidx.media3.common.a e4 = e(i5);
            androidx.media3.common.a e5 = e(z4);
            long I = I(j5, E);
            int i6 = e5.f5721i;
            int i7 = e4.f5721i;
            if ((i6 > i7 && j4 < I) || (i6 < i7 && j4 >= this.f13131j)) {
                z4 = i5;
            }
        }
        if (z4 != i5) {
            i4 = 3;
        }
        this.f13141t = i4;
        this.f13140s = z4;
    }

    public void disable() {
        this.f13143v = null;
    }

    public void h(float f4) {
        this.f13139r = f4;
    }

    public Object i() {
        return null;
    }

    public void n() {
        this.f13142u = -9223372036854775807L;
        this.f13143v = null;
    }

    public int p(long j2, List list) {
        int i4;
        int i5;
        long elapsedRealtime = this.f13138q.elapsedRealtime();
        if (!J(elapsedRealtime, list)) {
            return list.size();
        }
        this.f13142u = elapsedRealtime;
        this.f13143v = list.isEmpty() ? null : (l) Iterables.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long f02 = n0.f0(((l) list.get(size - 1)).f12965g - j2, this.f13139r);
        long D = D();
        if (f02 < D) {
            return size;
        }
        androidx.media3.common.a e4 = e(z(elapsedRealtime, C(list)));
        for (int i6 = 0; i6 < size; i6++) {
            l lVar = (l) list.get(i6);
            androidx.media3.common.a aVar = lVar.f12962d;
            if (n0.f0(lVar.f12965g - j2, this.f13139r) >= D && aVar.f5721i < e4.f5721i && (i4 = aVar.f5733u) != -1 && i4 <= this.f13134m && (i5 = aVar.f5732t) != -1 && i5 <= this.f13133l && i4 < e4.f5733u) {
                return i6;
            }
        }
        return size;
    }

    public int s() {
        return this.f13141t;
    }

    protected boolean y(androidx.media3.common.a aVar, int i4, long j2) {
        return ((long) i4) <= j2;
    }
}
