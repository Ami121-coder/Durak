package n1;

import android.net.Uri;
import v0.b0;
import v0.r;
import y0.a;

/* loaded from: classes.dex */
public final class v extends b0 {

    /* renamed from: r, reason: collision with root package name */
    private static final Object f12833r = new Object();

    /* renamed from: s, reason: collision with root package name */
    private static final r f12834s = new r.c().c("SinglePeriodTimeline").f(Uri.EMPTY).a();

    /* renamed from: e, reason: collision with root package name */
    private final long f12835e;

    /* renamed from: f, reason: collision with root package name */
    private final long f12836f;

    /* renamed from: g, reason: collision with root package name */
    private final long f12837g;

    /* renamed from: h, reason: collision with root package name */
    private final long f12838h;

    /* renamed from: i, reason: collision with root package name */
    private final long f12839i;

    /* renamed from: j, reason: collision with root package name */
    private final long f12840j;

    /* renamed from: k, reason: collision with root package name */
    private final long f12841k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f12842l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f12843m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f12844n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f12845o;

    /* renamed from: p, reason: collision with root package name */
    private final r f12846p;

    /* renamed from: q, reason: collision with root package name */
    private final r.g f12847q;

    public v(long j2, long j4, long j5, long j6, long j7, long j8, long j9, boolean z4, boolean z5, boolean z6, Object obj, r rVar, r.g gVar) {
        this.f12835e = j2;
        this.f12836f = j4;
        this.f12837g = j5;
        this.f12838h = j6;
        this.f12839i = j7;
        this.f12840j = j8;
        this.f12841k = j9;
        this.f12842l = z4;
        this.f12843m = z5;
        this.f12844n = z6;
        this.f12845o = obj;
        this.f12846p = (r) a.e(rVar);
        this.f12847q = gVar;
    }

    public v(long j2, long j4, long j5, long j6, boolean z4, boolean z5, boolean z6, Object obj, r rVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j2, j4, j5, j6, z4, z5, false, obj, rVar, z6 ? rVar.f13988d : null);
    }

    public v(long j2, boolean z4, boolean z5, boolean z6, Object obj, r rVar) {
        this(j2, j2, 0L, 0L, z4, z5, z6, obj, rVar);
    }

    @Override // v0.b0
    public int b(Object obj) {
        return f12833r.equals(obj) ? 0 : -1;
    }

    @Override // v0.b0
    public b0.b g(int i4, b0.b bVar, boolean z4) {
        a.c(i4, 0, 1);
        return bVar.s(null, z4 ? f12833r : null, 0, this.f12838h, -this.f12840j);
    }

    @Override // v0.b0
    public int i() {
        return 1;
    }

    @Override // v0.b0
    public Object m(int i4) {
        a.c(i4, 0, 1);
        return f12833r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1 > r3) goto L10;
     */
    @Override // v0.b0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v0.b0.c o(int r25, v0.b0.c r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            y0.a.c(r3, r1, r2)
            long r1 = r0.f12841k
            boolean r14 = r0.f12843m
            if (r14 == 0) goto L2e
            boolean r3 = r0.f12844n
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f12839i
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r5
            goto L30
        L27:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = v0.b0.c.f13816q
            v0.r r5 = r0.f12846p
            java.lang.Object r6 = r0.f12845o
            long r7 = r0.f12835e
            long r9 = r0.f12836f
            long r11 = r0.f12837g
            boolean r13 = r0.f12842l
            v0.r$g r15 = r0.f12847q
            long r1 = r0.f12839i
            r18 = r1
            r21 = 0
            long r1 = r0.f12840j
            r22 = r1
            r20 = 0
            r3 = r26
            v0.b0$c r1 = r3.g(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.v.o(int, v0.b0$c, long):v0.b0$c");
    }

    @Override // v0.b0
    public int p() {
        return 1;
    }
}
