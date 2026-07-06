package androidx.media3.exoplayer.source;

import androidx.media3.common.DrmInitData;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.drm.i;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.source.e0;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import v1.r0;
import v1.s0;
import y0.n0;

/* loaded from: classes.dex */
public class e0 implements s0 {
    private androidx.media3.common.a A;
    private androidx.media3.common.a B;
    private long C;
    private boolean E;
    private long F;
    private boolean G;
    private final c0 a;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f6932d;

    /* renamed from: e, reason: collision with root package name */
    private final h.a f6933e;

    /* renamed from: f, reason: collision with root package name */
    private d f6934f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.media3.common.a f6935g;

    /* renamed from: h, reason: collision with root package name */
    private DrmSession f6936h;

    /* renamed from: p, reason: collision with root package name */
    private int f6944p;

    /* renamed from: q, reason: collision with root package name */
    private int f6945q;

    /* renamed from: r, reason: collision with root package name */
    private int f6946r;

    /* renamed from: s, reason: collision with root package name */
    private int f6947s;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6951w;

    /* renamed from: z, reason: collision with root package name */
    private boolean f6954z;

    /* renamed from: b, reason: collision with root package name */
    private final b f6930b = new b();

    /* renamed from: i, reason: collision with root package name */
    private int f6937i = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;

    /* renamed from: j, reason: collision with root package name */
    private long[] f6938j = new long[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: k, reason: collision with root package name */
    private long[] f6939k = new long[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: n, reason: collision with root package name */
    private long[] f6942n = new long[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: m, reason: collision with root package name */
    private int[] f6941m = new int[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: l, reason: collision with root package name */
    private int[] f6940l = new int[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: o, reason: collision with root package name */
    private s0.a[] f6943o = new s0.a[AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT];

    /* renamed from: c, reason: collision with root package name */
    private final i0 f6931c = new i0(new y0.h() { // from class: androidx.media3.exoplayer.source.d0
        @Override // y0.h
        public final void accept(Object obj) {
            e0.M((e0.c) obj);
        }
    });

    /* renamed from: t, reason: collision with root package name */
    private long f6948t = Long.MIN_VALUE;

    /* renamed from: u, reason: collision with root package name */
    private long f6949u = Long.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    private long f6950v = Long.MIN_VALUE;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6953y = true;

    /* renamed from: x, reason: collision with root package name */
    private boolean f6952x = true;
    private boolean D = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public long f6955b;

        /* renamed from: c, reason: collision with root package name */
        public s0.a f6956c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {
        public final androidx.media3.common.a a;

        /* renamed from: b, reason: collision with root package name */
        public final i.b f6957b;

        private c(androidx.media3.common.a aVar, i.b bVar) {
            this.a = aVar;
            this.f6957b = bVar;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(androidx.media3.common.a aVar);
    }

    protected e0(r1.b bVar, androidx.media3.exoplayer.drm.i iVar, h.a aVar) {
        this.f6932d = iVar;
        this.f6933e = aVar;
        this.a = new c0(bVar);
    }

    private long C(int i4) {
        long j2 = Long.MIN_VALUE;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int E = E(i4 - 1);
        for (int i5 = 0; i5 < i4; i5++) {
            j2 = Math.max(j2, this.f6942n[E]);
            if ((this.f6941m[E] & 1) != 0) {
                break;
            }
            E--;
            if (E == -1) {
                E = this.f6937i - 1;
            }
        }
        return j2;
    }

    private int E(int i4) {
        int i5 = this.f6946r + i4;
        int i6 = this.f6937i;
        return i5 < i6 ? i5 : i5 - i6;
    }

    private boolean I() {
        return this.f6947s != this.f6944p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(c cVar) {
        cVar.f6957b.release();
    }

    private boolean N(int i4) {
        DrmSession drmSession = this.f6936h;
        return drmSession == null || drmSession.getState() == 4 || ((this.f6941m[i4] & 1073741824) == 0 && this.f6936h.b());
    }

    private void P(androidx.media3.common.a aVar, n1 n1Var) {
        androidx.media3.common.a aVar2 = this.f6935g;
        boolean z4 = aVar2 == null;
        DrmInitData drmInitData = aVar2 == null ? null : aVar2.f5730r;
        this.f6935g = aVar;
        DrmInitData drmInitData2 = aVar.f5730r;
        androidx.media3.exoplayer.drm.i iVar = this.f6932d;
        n1Var.f6694b = iVar != null ? aVar.b(iVar.c(aVar)) : aVar;
        n1Var.a = this.f6936h;
        if (this.f6932d == null) {
            return;
        }
        if (z4 || !n0.c(drmInitData, drmInitData2)) {
            DrmSession drmSession = this.f6936h;
            DrmSession b2 = this.f6932d.b(this.f6933e, aVar);
            this.f6936h = b2;
            n1Var.a = b2;
            if (drmSession != null) {
                drmSession.f(this.f6933e);
            }
        }
    }

    private synchronized int Q(n1 n1Var, DecoderInputBuffer decoderInputBuffer, boolean z4, boolean z5, b bVar) {
        try {
            decoderInputBuffer.f6054f = false;
            if (!I()) {
                if (!z5 && !this.f6951w) {
                    androidx.media3.common.a aVar = this.B;
                    if (aVar == null || (!z4 && aVar == this.f6935g)) {
                        return -3;
                    }
                    P((androidx.media3.common.a) y0.a.e(aVar), n1Var);
                    return -5;
                }
                decoderInputBuffer.n(4);
                decoderInputBuffer.f6055g = Long.MIN_VALUE;
                return -4;
            }
            androidx.media3.common.a aVar2 = ((c) this.f6931c.e(D())).a;
            if (!z4 && aVar2 == this.f6935g) {
                int E = E(this.f6947s);
                if (!N(E)) {
                    decoderInputBuffer.f6054f = true;
                    return -3;
                }
                decoderInputBuffer.n(this.f6941m[E]);
                if (this.f6947s == this.f6944p - 1 && (z5 || this.f6951w)) {
                    decoderInputBuffer.f(536870912);
                }
                decoderInputBuffer.f6055g = this.f6942n[E];
                bVar.a = this.f6940l[E];
                bVar.f6955b = this.f6939k[E];
                bVar.f6956c = this.f6943o[E];
                return -4;
            }
            P(aVar2, n1Var);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void U() {
        DrmSession drmSession = this.f6936h;
        if (drmSession != null) {
            drmSession.f(this.f6933e);
            this.f6936h = null;
            this.f6935g = null;
        }
    }

    private synchronized void X() {
        this.f6947s = 0;
        this.a.o();
    }

    private synchronized boolean c0(androidx.media3.common.a aVar) {
        try {
            this.f6953y = false;
            if (n0.c(aVar, this.B)) {
                return false;
            }
            if (this.f6931c.g() || !((c) this.f6931c.f()).a.equals(aVar)) {
                this.B = aVar;
            } else {
                this.B = ((c) this.f6931c.f()).a;
            }
            boolean z4 = this.D;
            androidx.media3.common.a aVar2 = this.B;
            this.D = z4 & v0.u.a(aVar2.f5726n, aVar2.f5722j);
            this.E = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean h(long j2) {
        if (this.f6944p == 0) {
            return j2 > this.f6949u;
        }
        if (B() >= j2) {
            return false;
        }
        t(this.f6945q + j(j2));
        return true;
    }

    private synchronized void i(long j2, int i4, long j4, int i5, s0.a aVar) {
        try {
            int i6 = this.f6944p;
            if (i6 > 0) {
                int E = E(i6 - 1);
                y0.a.a(this.f6939k[E] + ((long) this.f6940l[E]) <= j4);
            }
            this.f6951w = (536870912 & i4) != 0;
            this.f6950v = Math.max(this.f6950v, j2);
            int E2 = E(this.f6944p);
            this.f6942n[E2] = j2;
            this.f6939k[E2] = j4;
            this.f6940l[E2] = i5;
            this.f6941m[E2] = i4;
            this.f6943o[E2] = aVar;
            this.f6938j[E2] = this.C;
            if (this.f6931c.g() || !((c) this.f6931c.f()).a.equals(this.B)) {
                androidx.media3.common.a aVar2 = (androidx.media3.common.a) y0.a.e(this.B);
                androidx.media3.exoplayer.drm.i iVar = this.f6932d;
                this.f6931c.a(H(), new c(aVar2, iVar != null ? iVar.d(this.f6933e, aVar2) : i.b.a));
            }
            int i7 = this.f6944p + 1;
            this.f6944p = i7;
            int i8 = this.f6937i;
            if (i7 == i8) {
                int i9 = i8 + AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
                long[] jArr = new long[i9];
                long[] jArr2 = new long[i9];
                long[] jArr3 = new long[i9];
                int[] iArr = new int[i9];
                int[] iArr2 = new int[i9];
                s0.a[] aVarArr = new s0.a[i9];
                int i10 = this.f6946r;
                int i11 = i8 - i10;
                System.arraycopy(this.f6939k, i10, jArr2, 0, i11);
                System.arraycopy(this.f6942n, this.f6946r, jArr3, 0, i11);
                System.arraycopy(this.f6941m, this.f6946r, iArr, 0, i11);
                System.arraycopy(this.f6940l, this.f6946r, iArr2, 0, i11);
                System.arraycopy(this.f6943o, this.f6946r, aVarArr, 0, i11);
                System.arraycopy(this.f6938j, this.f6946r, jArr, 0, i11);
                int i12 = this.f6946r;
                System.arraycopy(this.f6939k, 0, jArr2, i11, i12);
                System.arraycopy(this.f6942n, 0, jArr3, i11, i12);
                System.arraycopy(this.f6941m, 0, iArr, i11, i12);
                System.arraycopy(this.f6940l, 0, iArr2, i11, i12);
                System.arraycopy(this.f6943o, 0, aVarArr, i11, i12);
                System.arraycopy(this.f6938j, 0, jArr, i11, i12);
                this.f6939k = jArr2;
                this.f6942n = jArr3;
                this.f6941m = iArr;
                this.f6940l = iArr2;
                this.f6943o = aVarArr;
                this.f6938j = jArr;
                this.f6946r = 0;
                this.f6937i = i9;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int j(long j2) {
        int i4 = this.f6944p;
        int E = E(i4 - 1);
        while (i4 > this.f6947s && this.f6942n[E] >= j2) {
            i4--;
            E--;
            if (E == -1) {
                E = this.f6937i - 1;
            }
        }
        return i4;
    }

    public static e0 k(r1.b bVar, androidx.media3.exoplayer.drm.i iVar, h.a aVar) {
        return new e0(bVar, (androidx.media3.exoplayer.drm.i) y0.a.e(iVar), (h.a) y0.a.e(aVar));
    }

    public static e0 l(r1.b bVar) {
        return new e0(bVar, null, null);
    }

    private synchronized long m(long j2, boolean z4, boolean z5) {
        int i4;
        try {
            int i5 = this.f6944p;
            if (i5 != 0) {
                long[] jArr = this.f6942n;
                int i6 = this.f6946r;
                if (j2 >= jArr[i6]) {
                    if (z5 && (i4 = this.f6947s) != i5) {
                        i5 = i4 + 1;
                    }
                    int w2 = w(i6, i5, j2, z4);
                    if (w2 == -1) {
                        return -1L;
                    }
                    return p(w2);
                }
            }
            return -1L;
        } finally {
        }
    }

    private synchronized long n() {
        int i4 = this.f6944p;
        if (i4 == 0) {
            return -1L;
        }
        return p(i4);
    }

    private long p(int i4) {
        this.f6949u = Math.max(this.f6949u, C(i4));
        this.f6944p -= i4;
        int i5 = this.f6945q + i4;
        this.f6945q = i5;
        int i6 = this.f6946r + i4;
        this.f6946r = i6;
        int i7 = this.f6937i;
        if (i6 >= i7) {
            this.f6946r = i6 - i7;
        }
        int i8 = this.f6947s - i4;
        this.f6947s = i8;
        if (i8 < 0) {
            this.f6947s = 0;
        }
        this.f6931c.d(i5);
        if (this.f6944p != 0) {
            return this.f6939k[this.f6946r];
        }
        int i9 = this.f6946r;
        if (i9 == 0) {
            i9 = this.f6937i;
        }
        return this.f6939k[i9 - 1] + this.f6940l[r6];
    }

    private long t(int i4) {
        int H = H() - i4;
        boolean z4 = false;
        y0.a.a(H >= 0 && H <= this.f6944p - this.f6947s);
        int i5 = this.f6944p - H;
        this.f6944p = i5;
        this.f6950v = Math.max(this.f6949u, C(i5));
        if (H == 0 && this.f6951w) {
            z4 = true;
        }
        this.f6951w = z4;
        this.f6931c.c(i4);
        int i6 = this.f6944p;
        if (i6 == 0) {
            return 0L;
        }
        return this.f6939k[E(i6 - 1)] + this.f6940l[r9];
    }

    private int v(int i4, int i5, long j2, boolean z4) {
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f6942n[i4] >= j2) {
                return i6;
            }
            i4++;
            if (i4 == this.f6937i) {
                i4 = 0;
            }
        }
        if (z4) {
            return i5;
        }
        return -1;
    }

    private int w(int i4, int i5, long j2, boolean z4) {
        int i6 = -1;
        for (int i7 = 0; i7 < i5; i7++) {
            long j4 = this.f6942n[i4];
            if (j4 > j2) {
                return i6;
            }
            if (!z4 || (this.f6941m[i4] & 1) != 0) {
                if (j4 == j2) {
                    return i7;
                }
                i6 = i7;
            }
            i4++;
            if (i4 == this.f6937i) {
                i4 = 0;
            }
        }
        return i6;
    }

    public final synchronized long A() {
        return this.f6950v;
    }

    public final synchronized long B() {
        return Math.max(this.f6949u, C(this.f6947s));
    }

    public final int D() {
        return this.f6945q + this.f6947s;
    }

    public final synchronized int F(long j2, boolean z4) {
        int E = E(this.f6947s);
        if (I() && j2 >= this.f6942n[E]) {
            if (j2 > this.f6950v && z4) {
                return this.f6944p - this.f6947s;
            }
            int w2 = w(E, this.f6944p - this.f6947s, j2, true);
            if (w2 == -1) {
                return 0;
            }
            return w2;
        }
        return 0;
    }

    public final synchronized androidx.media3.common.a G() {
        return this.f6953y ? null : this.B;
    }

    public final int H() {
        return this.f6945q + this.f6944p;
    }

    protected final void J() {
        this.f6954z = true;
    }

    public final synchronized boolean K() {
        return this.f6951w;
    }

    public synchronized boolean L(boolean z4) {
        androidx.media3.common.a aVar;
        boolean z5 = true;
        if (I()) {
            if (((c) this.f6931c.e(D())).a != this.f6935g) {
                return true;
            }
            return N(E(this.f6947s));
        }
        if (!z4 && !this.f6951w && ((aVar = this.B) == null || aVar == this.f6935g)) {
            z5 = false;
        }
        return z5;
    }

    public void O() {
        DrmSession drmSession = this.f6936h;
        if (drmSession != null && drmSession.getState() == 1) {
            throw ((DrmSession.DrmSessionException) y0.a.e(this.f6936h.getError()));
        }
    }

    public void R() {
        r();
        U();
    }

    public int S(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4, boolean z4) {
        int Q = Q(n1Var, decoderInputBuffer, (i4 & 2) != 0, z4, this.f6930b);
        if (Q == -4 && !decoderInputBuffer.j()) {
            boolean z5 = (i4 & 1) != 0;
            if ((i4 & 4) == 0) {
                if (z5) {
                    this.a.f(decoderInputBuffer, this.f6930b);
                } else {
                    this.a.m(decoderInputBuffer, this.f6930b);
                }
            }
            if (!z5) {
                this.f6947s++;
            }
        }
        return Q;
    }

    public void T() {
        W(true);
        U();
    }

    public final void V() {
        W(false);
    }

    public void W(boolean z4) {
        this.a.n();
        this.f6944p = 0;
        this.f6945q = 0;
        this.f6946r = 0;
        this.f6947s = 0;
        this.f6952x = true;
        this.f6948t = Long.MIN_VALUE;
        this.f6949u = Long.MIN_VALUE;
        this.f6950v = Long.MIN_VALUE;
        this.f6951w = false;
        this.f6931c.b();
        if (z4) {
            this.A = null;
            this.B = null;
            this.f6953y = true;
            this.D = true;
        }
    }

    public final synchronized boolean Y(int i4) {
        X();
        int i5 = this.f6945q;
        if (i4 >= i5 && i4 <= this.f6944p + i5) {
            this.f6948t = Long.MIN_VALUE;
            this.f6947s = i4 - i5;
            return true;
        }
        return false;
    }

    public final synchronized boolean Z(long j2, boolean z4) {
        try {
            X();
            int E = E(this.f6947s);
            if (I() && j2 >= this.f6942n[E] && (j2 <= this.f6950v || z4)) {
                int v4 = this.D ? v(E, this.f6944p - this.f6947s, j2, z4) : w(E, this.f6944p - this.f6947s, j2, true);
                if (v4 == -1) {
                    return false;
                }
                this.f6948t = j2;
                this.f6947s += v4;
                return true;
            }
            return false;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    @Override // v1.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r12, int r14, int r15, int r16, v1.s0.a r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f6954z
            if (r0 == 0) goto L10
            androidx.media3.common.a r0 = r8.A
            java.lang.Object r0 = y0.a.i(r0)
            androidx.media3.common.a r0 = (androidx.media3.common.a) r0
            r11.b(r0)
        L10:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            r3 = r2
            goto L19
        L18:
            r3 = r1
        L19:
            boolean r4 = r8.f6952x
            if (r4 == 0) goto L22
            if (r3 != 0) goto L20
            return
        L20:
            r8.f6952x = r1
        L22:
            long r4 = r8.F
            long r4 = r4 + r12
            boolean r6 = r8.D
            if (r6 == 0) goto L54
            long r6 = r8.f6948t
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L30
            return
        L30:
            if (r0 != 0) goto L54
            boolean r0 = r8.E
            if (r0 != 0) goto L50
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r0.append(r6)
            androidx.media3.common.a r6 = r8.B
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r6 = "SampleQueue"
            y0.n.h(r6, r0)
            r8.E = r2
        L50:
            r0 = r14 | 1
            r6 = r0
            goto L55
        L54:
            r6 = r14
        L55:
            boolean r0 = r8.G
            if (r0 == 0) goto L66
            if (r3 == 0) goto L65
            boolean r0 = r11.h(r4)
            if (r0 != 0) goto L62
            goto L65
        L62:
            r8.G = r1
            goto L66
        L65:
            return
        L66:
            androidx.media3.exoplayer.source.c0 r0 = r8.a
            long r0 = r0.e()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.i(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.e0.a(long, int, int, int, v1.s0$a):void");
    }

    public final void a0(long j2) {
        if (this.F != j2) {
            this.F = j2;
            J();
        }
    }

    @Override // v1.s0
    public final void b(androidx.media3.common.a aVar) {
        androidx.media3.common.a x4 = x(aVar);
        this.f6954z = false;
        this.A = aVar;
        boolean c02 = c0(x4);
        d dVar = this.f6934f;
        if (dVar == null || !c02) {
            return;
        }
        dVar.a(x4);
    }

    public final void b0(long j2) {
        this.f6948t = j2;
    }

    @Override // v1.s0
    public final void c(y0.b0 b0Var, int i4, int i5) {
        this.a.q(b0Var, i4);
    }

    @Override // v1.s0
    public /* synthetic */ int d(v0.i iVar, int i4, boolean z4) {
        return r0.a(this, iVar, i4, z4);
    }

    public final void d0(d dVar) {
        this.f6934f = dVar;
    }

    @Override // v1.s0
    public /* synthetic */ void e(y0.b0 b0Var, int i4) {
        r0.b(this, b0Var, i4);
    }

    public final synchronized void e0(int i4) {
        boolean z4;
        if (i4 >= 0) {
            try {
                if (this.f6947s + i4 <= this.f6944p) {
                    z4 = true;
                    y0.a.a(z4);
                    this.f6947s += i4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z4 = false;
        y0.a.a(z4);
        this.f6947s += i4;
    }

    @Override // v1.s0
    public final int f(v0.i iVar, int i4, boolean z4, int i5) {
        return this.a.p(iVar, i4, z4);
    }

    public synchronized long o() {
        int i4 = this.f6947s;
        if (i4 == 0) {
            return -1L;
        }
        return p(i4);
    }

    public final void q(long j2, boolean z4, boolean z5) {
        this.a.b(m(j2, z4, z5));
    }

    public final void r() {
        this.a.b(n());
    }

    public final void s() {
        this.a.b(o());
    }

    public final void u(int i4) {
        this.a.c(t(i4));
    }

    protected androidx.media3.common.a x(androidx.media3.common.a aVar) {
        return (this.F == 0 || aVar.f5731s == Long.MAX_VALUE) ? aVar : aVar.a().s0(aVar.f5731s + this.F).K();
    }

    public final int y() {
        return this.f6945q;
    }

    public final synchronized long z() {
        return this.f6944p == 0 ? Long.MIN_VALUE : this.f6942n[this.f6946r];
    }
}
