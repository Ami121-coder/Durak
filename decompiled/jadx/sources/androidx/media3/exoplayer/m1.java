package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.l2;
import androidx.media3.exoplayer.n2;
import androidx.media3.exoplayer.p1;
import androidx.media3.exoplayer.q2;
import androidx.media3.exoplayer.s;
import androidx.media3.exoplayer.s2;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.t1;
import androidx.media3.exoplayer.v;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import e1.s3;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import q1.d0;
import v0.b0;
import v0.r;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m1 implements Handler.Callback, q.a, d0.a, l2.d, s.a, n2.a {
    private static final long Y = y0.n0.j1(10000);
    private m2 A;
    private e B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean H;
    private int I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private int N;
    private h O;
    private long P;
    private long Q;
    private int R;
    private boolean S;
    private ExoPlaybackException T;
    private long U;
    private v.c W;

    /* renamed from: b, reason: collision with root package name */
    private final q2[] f6513b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f6514c;

    /* renamed from: d, reason: collision with root package name */
    private final s2[] f6515d;

    /* renamed from: e, reason: collision with root package name */
    private final q1.d0 f6516e;

    /* renamed from: f, reason: collision with root package name */
    private final q1.e0 f6517f;

    /* renamed from: g, reason: collision with root package name */
    private final p1 f6518g;

    /* renamed from: h, reason: collision with root package name */
    private final r1.e f6519h;

    /* renamed from: i, reason: collision with root package name */
    private final y0.j f6520i;

    /* renamed from: j, reason: collision with root package name */
    private final HandlerThread f6521j;

    /* renamed from: k, reason: collision with root package name */
    private final Looper f6522k;

    /* renamed from: l, reason: collision with root package name */
    private final b0.c f6523l;

    /* renamed from: m, reason: collision with root package name */
    private final b0.b f6524m;

    /* renamed from: n, reason: collision with root package name */
    private final long f6525n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f6526o;

    /* renamed from: p, reason: collision with root package name */
    private final s f6527p;

    /* renamed from: q, reason: collision with root package name */
    private final ArrayList f6528q;

    /* renamed from: r, reason: collision with root package name */
    private final y0.d f6529r;

    /* renamed from: s, reason: collision with root package name */
    private final f f6530s;

    /* renamed from: t, reason: collision with root package name */
    private final w1 f6531t;

    /* renamed from: u, reason: collision with root package name */
    private final l2 f6532u;

    /* renamed from: v, reason: collision with root package name */
    private final o1 f6533v;

    /* renamed from: w, reason: collision with root package name */
    private final long f6534w;

    /* renamed from: x, reason: collision with root package name */
    private final s3 f6535x;

    /* renamed from: y, reason: collision with root package name */
    private final boolean f6536y;

    /* renamed from: z, reason: collision with root package name */
    private v2 f6537z;
    private long V = -9223372036854775807L;
    private long G = -9223372036854775807L;
    private v0.b0 X = v0.b0.a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements q2.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.q2.a
        public void a() {
            m1.this.L = true;
        }

        @Override // androidx.media3.exoplayer.q2.a
        public void b() {
            if (m1.this.f6536y || m1.this.M) {
                m1.this.f6520i.h(2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        private final List a;

        /* renamed from: b, reason: collision with root package name */
        private final n1.u f6538b;

        /* renamed from: c, reason: collision with root package name */
        private final int f6539c;

        /* renamed from: d, reason: collision with root package name */
        private final long f6540d;

        private b(List list, n1.u uVar, int i4, long j2) {
            this.a = list;
            this.f6538b = uVar;
            this.f6539c = i4;
            this.f6540d = j2;
        }

        /* synthetic */ b(List list, n1.u uVar, int i4, long j2, a aVar) {
            this(list, uVar, i4, j2);
        }
    }

    /* loaded from: classes.dex */
    private static class c {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        public final n2 f6541b;

        /* renamed from: c, reason: collision with root package name */
        public int f6542c;

        /* renamed from: d, reason: collision with root package name */
        public long f6543d;

        /* renamed from: e, reason: collision with root package name */
        public Object f6544e;

        public d(n2 n2Var) {
            this.f6541b = n2Var;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f6544e;
            if ((obj == null) != (dVar.f6544e == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i4 = this.f6542c - dVar.f6542c;
            return i4 != 0 ? i4 : y0.n0.m(this.f6543d, dVar.f6543d);
        }

        public void b(int i4, long j2, Object obj) {
            this.f6542c = i4;
            this.f6543d = j2;
            this.f6544e = obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class e {
        private boolean a;

        /* renamed from: b, reason: collision with root package name */
        public m2 f6545b;

        /* renamed from: c, reason: collision with root package name */
        public int f6546c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f6547d;

        /* renamed from: e, reason: collision with root package name */
        public int f6548e;

        public e(m2 m2Var) {
            this.f6545b = m2Var;
        }

        public void b(int i4) {
            this.a |= i4 > 0;
            this.f6546c += i4;
        }

        public void c(m2 m2Var) {
            this.a |= this.f6545b != m2Var;
            this.f6545b = m2Var;
        }

        public void d(int i4) {
            if (this.f6547d && this.f6548e != 5) {
                y0.a.a(i4 == 5);
                return;
            }
            this.a = true;
            this.f6547d = true;
            this.f6548e = i4;
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(e eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class g {
        public final r.b a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6549b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6550c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f6551d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f6552e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f6553f;

        public g(r.b bVar, long j2, long j4, boolean z4, boolean z5, boolean z6) {
            this.a = bVar;
            this.f6549b = j2;
            this.f6550c = j4;
            this.f6551d = z4;
            this.f6552e = z5;
            this.f6553f = z6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class h {
        public final v0.b0 a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6554b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6555c;

        public h(v0.b0 b0Var, int i4, long j2) {
            this.a = b0Var;
            this.f6554b = i4;
            this.f6555c = j2;
        }
    }

    public m1(q2[] q2VarArr, q1.d0 d0Var, q1.e0 e0Var, p1 p1Var, r1.e eVar, int i4, boolean z4, e1.a aVar, v2 v2Var, o1 o1Var, long j2, boolean z5, boolean z6, Looper looper, y0.d dVar, f fVar, s3 s3Var, Looper looper2, v.c cVar) {
        this.f6530s = fVar;
        this.f6513b = q2VarArr;
        this.f6516e = d0Var;
        this.f6517f = e0Var;
        this.f6518g = p1Var;
        this.f6519h = eVar;
        this.I = i4;
        this.J = z4;
        this.f6537z = v2Var;
        this.f6533v = o1Var;
        this.f6534w = j2;
        this.U = j2;
        this.D = z5;
        this.f6536y = z6;
        this.f6529r = dVar;
        this.f6535x = s3Var;
        this.W = cVar;
        this.f6525n = p1Var.b(s3Var);
        this.f6526o = p1Var.g(s3Var);
        m2 k4 = m2.k(e0Var);
        this.A = k4;
        this.B = new e(k4);
        this.f6515d = new s2[q2VarArr.length];
        s2.a c2 = d0Var.c();
        for (int i5 = 0; i5 < q2VarArr.length; i5++) {
            q2VarArr[i5].r(i5, s3Var, dVar);
            this.f6515d[i5] = q2VarArr[i5].s();
            if (c2 != null) {
                this.f6515d[i5].t(c2);
            }
        }
        this.f6527p = new s(this, dVar);
        this.f6528q = new ArrayList();
        this.f6514c = Sets.newIdentityHashSet();
        this.f6523l = new b0.c();
        this.f6524m = new b0.b();
        d0Var.d(this, eVar);
        this.S = true;
        y0.j a3 = dVar.a(looper, null);
        this.f6531t = new w1(aVar, a3, new t1.a() { // from class: androidx.media3.exoplayer.l1
            @Override // androidx.media3.exoplayer.t1.a
            public final t1 a(u1 u1Var, long j4) {
                t1 r4;
                r4 = m1.this.r(u1Var, j4);
                return r4;
            }
        }, cVar);
        this.f6532u = new l2(this, aVar, a3, s3Var);
        if (looper2 != null) {
            this.f6521j = null;
            this.f6522k = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f6521j = handlerThread;
            handlerThread.start();
            this.f6522k = handlerThread.getLooper();
        }
        this.f6520i = dVar.a(this.f6522k, this);
    }

    private ImmutableList A(q1.y[] yVarArr) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        boolean z4 = false;
        for (q1.y yVar : yVarArr) {
            if (yVar != null) {
                Metadata metadata = yVar.e(0).f5723k;
                if (metadata == null) {
                    builder.add(new Metadata(new Metadata.Entry[0]));
                } else {
                    builder.add(metadata);
                    z4 = true;
                }
            }
        }
        return z4 ? builder.build() : ImmutableList.of();
    }

    private void A0(long j2) {
        t1 t4 = this.f6531t.t();
        long B = t4 == null ? j2 + 1000000000000L : t4.B(j2);
        this.P = B;
        this.f6527p.c(B);
        for (q2 q2Var : this.f6513b) {
            if (V(q2Var)) {
                q2Var.A(this.P);
            }
        }
        l0();
    }

    private long B() {
        m2 m2Var = this.A;
        return D(m2Var.a, m2Var.f6557b.a, m2Var.f6574s);
    }

    private static void B0(v0.b0 b0Var, d dVar, b0.c cVar, b0.b bVar) {
        int i4 = b0Var.n(b0Var.h(dVar.f6544e, bVar).f13811c, cVar).f13839o;
        Object obj = b0Var.g(i4, bVar, true).f13810b;
        long j2 = bVar.f13812d;
        dVar.b(i4, j2 != -9223372036854775807L ? j2 - 1 : Long.MAX_VALUE, obj);
    }

    private static androidx.media3.common.a[] C(q1.y yVar) {
        int length = yVar != null ? yVar.length() : 0;
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[length];
        for (int i4 = 0; i4 < length; i4++) {
            aVarArr[i4] = yVar.e(i4);
        }
        return aVarArr;
    }

    private static boolean C0(d dVar, v0.b0 b0Var, v0.b0 b0Var2, int i4, boolean z4, b0.c cVar, b0.b bVar) {
        Object obj = dVar.f6544e;
        if (obj == null) {
            Pair F0 = F0(b0Var, new h(dVar.f6541b.h(), dVar.f6541b.d(), dVar.f6541b.f() == Long.MIN_VALUE ? -9223372036854775807L : y0.n0.G0(dVar.f6541b.f())), false, i4, z4, cVar, bVar);
            if (F0 == null) {
                return false;
            }
            dVar.b(b0Var.b(F0.first), ((Long) F0.second).longValue(), F0.first);
            if (dVar.f6541b.f() == Long.MIN_VALUE) {
                B0(b0Var, dVar, cVar, bVar);
            }
            return true;
        }
        int b2 = b0Var.b(obj);
        if (b2 == -1) {
            return false;
        }
        if (dVar.f6541b.f() == Long.MIN_VALUE) {
            B0(b0Var, dVar, cVar, bVar);
            return true;
        }
        dVar.f6542c = b2;
        b0Var2.h(dVar.f6544e, bVar);
        if (bVar.f13814f && b0Var2.n(bVar.f13811c, cVar).f13838n == b0Var2.b(dVar.f6544e)) {
            Pair j2 = b0Var.j(cVar, bVar, b0Var.h(dVar.f6544e, bVar).f13811c, dVar.f6543d + bVar.n());
            dVar.b(b0Var.b(j2.first), ((Long) j2.second).longValue(), j2.first);
        }
        return true;
    }

    private long D(v0.b0 b0Var, Object obj, long j2) {
        b0Var.n(b0Var.h(obj, this.f6524m).f13811c, this.f6523l);
        b0.c cVar = this.f6523l;
        if (cVar.f13830f != -9223372036854775807L && cVar.f()) {
            b0.c cVar2 = this.f6523l;
            if (cVar2.f13833i) {
                return y0.n0.G0(cVar2.a() - this.f6523l.f13830f) - (j2 + this.f6524m.n());
            }
        }
        return -9223372036854775807L;
    }

    private void D0(v0.b0 b0Var, v0.b0 b0Var2) {
        if (b0Var.q() && b0Var2.q()) {
            return;
        }
        for (int size = this.f6528q.size() - 1; size >= 0; size--) {
            if (!C0((d) this.f6528q.get(size), b0Var, b0Var2, this.I, this.J, this.f6523l, this.f6524m)) {
                ((d) this.f6528q.get(size)).f6541b.k(false);
                this.f6528q.remove(size);
            }
        }
        Collections.sort(this.f6528q);
    }

    private long E() {
        t1 u2 = this.f6531t.u();
        if (u2 == null) {
            return 0L;
        }
        long m4 = u2.m();
        if (!u2.f7091d) {
            return m4;
        }
        int i4 = 0;
        while (true) {
            q2[] q2VarArr = this.f6513b;
            if (i4 >= q2VarArr.length) {
                return m4;
            }
            if (V(q2VarArr[i4]) && this.f6513b[i4].y() == u2.f7090c[i4]) {
                long z4 = this.f6513b[i4].z();
                if (z4 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                m4 = Math.max(z4, m4);
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static androidx.media3.exoplayer.m1.g E0(v0.b0 r30, androidx.media3.exoplayer.m2 r31, androidx.media3.exoplayer.m1.h r32, androidx.media3.exoplayer.w1 r33, int r34, boolean r35, v0.b0.c r36, v0.b0.b r37) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.E0(v0.b0, androidx.media3.exoplayer.m2, androidx.media3.exoplayer.m1$h, androidx.media3.exoplayer.w1, int, boolean, v0.b0$c, v0.b0$b):androidx.media3.exoplayer.m1$g");
    }

    private Pair F(v0.b0 b0Var) {
        if (b0Var.q()) {
            return Pair.create(m2.l(), 0L);
        }
        Pair j2 = b0Var.j(this.f6523l, this.f6524m, b0Var.a(this.J), -9223372036854775807L);
        r.b L = this.f6531t.L(b0Var, j2.first, 0L);
        long longValue = ((Long) j2.second).longValue();
        if (L.b()) {
            b0Var.h(L.a, this.f6524m);
            longValue = L.f7059c == this.f6524m.k(L.f7058b) ? this.f6524m.g() : 0L;
        }
        return Pair.create(L, Long.valueOf(longValue));
    }

    private static Pair F0(v0.b0 b0Var, h hVar, boolean z4, int i4, boolean z5, b0.c cVar, b0.b bVar) {
        Pair j2;
        int G0;
        v0.b0 b0Var2 = hVar.a;
        if (b0Var.q()) {
            return null;
        }
        v0.b0 b0Var3 = b0Var2.q() ? b0Var : b0Var2;
        try {
            j2 = b0Var3.j(cVar, bVar, hVar.f6554b, hVar.f6555c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (b0Var.equals(b0Var3)) {
            return j2;
        }
        if (b0Var.b(j2.first) != -1) {
            return (b0Var3.h(j2.first, bVar).f13814f && b0Var3.n(bVar.f13811c, cVar).f13838n == b0Var3.b(j2.first)) ? b0Var.j(cVar, bVar, b0Var.h(j2.first, bVar).f13811c, hVar.f6555c) : j2;
        }
        if (z4 && (G0 = G0(cVar, bVar, i4, z5, j2.first, b0Var3, b0Var)) != -1) {
            return b0Var.j(cVar, bVar, G0, -9223372036854775807L);
        }
        return null;
    }

    static int G0(b0.c cVar, b0.b bVar, int i4, boolean z4, Object obj, v0.b0 b0Var, v0.b0 b0Var2) {
        Object obj2 = b0Var.n(b0Var.h(obj, bVar).f13811c, cVar).a;
        for (int i5 = 0; i5 < b0Var2.p(); i5++) {
            if (b0Var2.n(i5, cVar).a.equals(obj2)) {
                return i5;
            }
        }
        int b2 = b0Var.b(obj);
        int i6 = b0Var.i();
        int i7 = b2;
        int i8 = -1;
        for (int i9 = 0; i9 < i6 && i8 == -1; i9++) {
            i7 = b0Var.d(i7, bVar, cVar, i4, z4);
            if (i7 == -1) {
                break;
            }
            i8 = b0Var2.b(b0Var.m(i7));
        }
        if (i8 == -1) {
            return -1;
        }
        return b0Var2.f(i8, bVar).f13811c;
    }

    private long H() {
        return I(this.A.f6572q);
    }

    private void H0(long j2) {
        long j4 = (this.A.f6560e != 3 || (!this.f6536y && i1())) ? Y : 1000L;
        if (this.f6536y && i1()) {
            for (q2 q2Var : this.f6513b) {
                if (V(q2Var)) {
                    j4 = Math.min(j4, y0.n0.j1(q2Var.p(this.P, this.Q)));
                }
            }
        }
        this.f6520i.i(2, j2 + j4);
    }

    private long I(long j2) {
        t1 m4 = this.f6531t.m();
        if (m4 == null) {
            return 0L;
        }
        return Math.max(0L, j2 - m4.A(this.P));
    }

    private void I0(boolean z4) {
        r.b bVar = this.f6531t.t().f7093f.a;
        long L0 = L0(bVar, this.A.f6574s, true, false);
        if (L0 != this.A.f6574s) {
            m2 m2Var = this.A;
            this.A = Q(bVar, L0, m2Var.f6558c, m2Var.f6559d, z4, 5);
        }
    }

    private void J(androidx.media3.exoplayer.source.q qVar) {
        if (this.f6531t.B(qVar)) {
            this.f6531t.F(this.P);
            a0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac A[Catch: all -> 0x00af, TryCatch #1 {all -> 0x00af, blocks: (B:6:0x00a2, B:8:0x00ac, B:15:0x00b6, B:17:0x00bc, B:18:0x00bf, B:19:0x00c5, B:21:0x00cf, B:23:0x00d7, B:27:0x00df, B:28:0x00e9, B:30:0x00f9, B:34:0x0103, B:37:0x0115, B:40:0x011e), top: B:5:0x00a2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void J0(androidx.media3.exoplayer.m1.h r19) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.J0(androidx.media3.exoplayer.m1$h):void");
    }

    private void K(IOException iOException, int i4) {
        ExoPlaybackException d3 = ExoPlaybackException.d(iOException, i4);
        t1 t4 = this.f6531t.t();
        if (t4 != null) {
            d3 = d3.a(t4.f7093f.a);
        }
        y0.n.d("ExoPlayerImplInternal", "Playback error", d3);
        n1(false, false);
        this.A = this.A.f(d3);
    }

    private long K0(r.b bVar, long j2, boolean z4) {
        return L0(bVar, j2, this.f6531t.t() != this.f6531t.u(), z4);
    }

    private void L(boolean z4) {
        t1 m4 = this.f6531t.m();
        r.b bVar = m4 == null ? this.A.f6557b : m4.f7093f.a;
        boolean equals = this.A.f6566k.equals(bVar);
        if (!equals) {
            this.A = this.A.c(bVar);
        }
        m2 m2Var = this.A;
        m2Var.f6572q = m4 == null ? m2Var.f6574s : m4.j();
        this.A.f6573r = H();
        if ((!equals || z4) && m4 != null && m4.f7091d) {
            q1(m4.f7093f.a, m4.o(), m4.p());
        }
    }

    private long L0(r.b bVar, long j2, boolean z4, boolean z5) {
        o1();
        v1(false, true);
        if (z5 || this.A.f6560e == 3) {
            f1(2);
        }
        t1 t4 = this.f6531t.t();
        t1 t1Var = t4;
        while (t1Var != null && !bVar.equals(t1Var.f7093f.a)) {
            t1Var = t1Var.k();
        }
        if (z4 || t4 != t1Var || (t1Var != null && t1Var.B(j2) < 0)) {
            for (q2 q2Var : this.f6513b) {
                t(q2Var);
            }
            if (t1Var != null) {
                while (this.f6531t.t() != t1Var) {
                    this.f6531t.b();
                }
                this.f6531t.I(t1Var);
                t1Var.z(1000000000000L);
                w();
            }
        }
        if (t1Var != null) {
            this.f6531t.I(t1Var);
            if (!t1Var.f7091d) {
                t1Var.f7093f = t1Var.f7093f.b(j2);
            } else if (t1Var.f7092e) {
                j2 = t1Var.a.seekToUs(j2);
                t1Var.a.discardBuffer(j2 - this.f6525n, this.f6526o);
            }
            A0(j2);
            a0();
        } else {
            this.f6531t.f();
            A0(j2);
        }
        L(false);
        this.f6520i.h(2);
        return j2;
    }

    /* JADX WARN: Not initialized variable reg: 25, insn: 0x0093: MOVE (r5 I:??[long, double]) = (r25 I:??[long, double]), block:B:113:0x0092 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void M(v0.b0 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.M(v0.b0, boolean):void");
    }

    private void M0(n2 n2Var) {
        if (n2Var.f() == -9223372036854775807L) {
            N0(n2Var);
            return;
        }
        if (this.A.a.q()) {
            this.f6528q.add(new d(n2Var));
            return;
        }
        d dVar = new d(n2Var);
        v0.b0 b0Var = this.A.a;
        if (!C0(dVar, b0Var, b0Var, this.I, this.J, this.f6523l, this.f6524m)) {
            n2Var.k(false);
        } else {
            this.f6528q.add(dVar);
            Collections.sort(this.f6528q);
        }
    }

    private void N(androidx.media3.exoplayer.source.q qVar) {
        if (this.f6531t.B(qVar)) {
            t1 m4 = this.f6531t.m();
            m4.q(this.f6527p.getPlaybackParameters().a, this.A.a);
            q1(m4.f7093f.a, m4.o(), m4.p());
            if (m4 == this.f6531t.t()) {
                A0(m4.f7093f.f7106b);
                w();
                m2 m2Var = this.A;
                r.b bVar = m2Var.f6557b;
                long j2 = m4.f7093f.f7106b;
                this.A = Q(bVar, j2, m2Var.f6558c, j2, false, 5);
            }
            a0();
        }
    }

    private void N0(n2 n2Var) {
        if (n2Var.c() != this.f6522k) {
            this.f6520i.c(15, n2Var).a();
            return;
        }
        s(n2Var);
        int i4 = this.A.f6560e;
        if (i4 == 3 || i4 == 2) {
            this.f6520i.h(2);
        }
    }

    private void O(v0.v vVar, float f4, boolean z4, boolean z5) {
        if (z4) {
            if (z5) {
                this.B.b(1);
            }
            this.A = this.A.g(vVar);
        }
        w1(vVar.a);
        for (q2 q2Var : this.f6513b) {
            if (q2Var != null) {
                q2Var.v(f4, vVar.a);
            }
        }
    }

    private void O0(final n2 n2Var) {
        Looper c2 = n2Var.c();
        if (c2.getThread().isAlive()) {
            this.f6529r.a(c2, null).f(new Runnable() { // from class: androidx.media3.exoplayer.k1
                @Override // java.lang.Runnable
                public final void run() {
                    m1.this.Z(n2Var);
                }
            });
        } else {
            y0.n.h("TAG", "Trying to send message on a dead thread.");
            n2Var.k(false);
        }
    }

    private void P(v0.v vVar, boolean z4) {
        O(vVar, vVar.a, true, z4);
    }

    private void P0(long j2) {
        for (q2 q2Var : this.f6513b) {
            if (q2Var.y() != null) {
                Q0(q2Var, j2);
            }
        }
    }

    private m2 Q(r.b bVar, long j2, long j4, long j5, boolean z4, int i4) {
        List list;
        n1.y yVar;
        q1.e0 e0Var;
        this.S = (!this.S && j2 == this.A.f6574s && bVar.equals(this.A.f6557b)) ? false : true;
        z0();
        m2 m2Var = this.A;
        n1.y yVar2 = m2Var.f6563h;
        q1.e0 e0Var2 = m2Var.f6564i;
        List list2 = m2Var.f6565j;
        if (this.f6532u.t()) {
            t1 t4 = this.f6531t.t();
            n1.y o2 = t4 == null ? n1.y.f12849d : t4.o();
            q1.e0 p4 = t4 == null ? this.f6517f : t4.p();
            List A = A(p4.f13162c);
            if (t4 != null) {
                u1 u1Var = t4.f7093f;
                if (u1Var.f7107c != j4) {
                    t4.f7093f = u1Var.a(j4);
                }
            }
            e0();
            yVar = o2;
            e0Var = p4;
            list = A;
        } else if (bVar.equals(this.A.f6557b)) {
            list = list2;
            yVar = yVar2;
            e0Var = e0Var2;
        } else {
            yVar = n1.y.f12849d;
            e0Var = this.f6517f;
            list = ImmutableList.of();
        }
        if (z4) {
            this.B.d(i4);
        }
        return this.A.d(bVar, j2, j4, j5, H(), yVar, e0Var, list);
    }

    private void Q0(q2 q2Var, long j2) {
        q2Var.j();
        if (q2Var instanceof p1.i) {
            ((p1.i) q2Var).p0(j2);
        }
    }

    private boolean R(q2 q2Var, t1 t1Var) {
        t1 k4 = t1Var.k();
        return t1Var.f7093f.f7110f && k4.f7091d && ((q2Var instanceof p1.i) || (q2Var instanceof l1.c) || q2Var.z() >= k4.n());
    }

    private void R0(boolean z4, AtomicBoolean atomicBoolean) {
        if (this.K != z4) {
            this.K = z4;
            if (!z4) {
                for (q2 q2Var : this.f6513b) {
                    if (!V(q2Var) && this.f6514c.remove(q2Var)) {
                        q2Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private boolean S() {
        t1 u2 = this.f6531t.u();
        if (!u2.f7091d) {
            return false;
        }
        int i4 = 0;
        while (true) {
            q2[] q2VarArr = this.f6513b;
            if (i4 >= q2VarArr.length) {
                return true;
            }
            q2 q2Var = q2VarArr[i4];
            n1.t tVar = u2.f7090c[i4];
            if (q2Var.y() != tVar || (tVar != null && !q2Var.h() && !R(q2Var, u2))) {
                break;
            }
            i4++;
        }
        return false;
    }

    private void S0(v0.v vVar) {
        this.f6520i.j(16);
        this.f6527p.d(vVar);
    }

    private static boolean T(boolean z4, r.b bVar, long j2, r.b bVar2, b0.b bVar3, long j4) {
        if (!z4 && j2 == j4 && bVar.a.equals(bVar2.a)) {
            return (bVar.b() && bVar3.r(bVar.f7058b)) ? (bVar3.h(bVar.f7058b, bVar.f7059c) == 4 || bVar3.h(bVar.f7058b, bVar.f7059c) == 2) ? false : true : bVar2.b() && bVar3.r(bVar2.f7058b);
        }
        return false;
    }

    private void T0(b bVar) {
        this.B.b(1);
        if (bVar.f6539c != -1) {
            this.O = new h(new o2(bVar.a, bVar.f6538b), bVar.f6539c, bVar.f6540d);
        }
        M(this.f6532u.C(bVar.a, bVar.f6538b), false);
    }

    private boolean U() {
        t1 m4 = this.f6531t.m();
        return (m4 == null || m4.r() || m4.l() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean V(q2 q2Var) {
        return q2Var.getState() != 0;
    }

    private void V0(boolean z4) {
        if (z4 == this.M) {
            return;
        }
        this.M = z4;
        if (z4 || !this.A.f6571p) {
            return;
        }
        this.f6520i.h(2);
    }

    private boolean W() {
        t1 t4 = this.f6531t.t();
        long j2 = t4.f7093f.f7109e;
        return t4.f7091d && (j2 == -9223372036854775807L || this.A.f6574s < j2 || !i1());
    }

    private void W0(boolean z4) {
        this.D = z4;
        z0();
        if (!this.E || this.f6531t.u() == this.f6531t.t()) {
            return;
        }
        I0(true);
        L(false);
    }

    private static boolean X(m2 m2Var, b0.b bVar) {
        r.b bVar2 = m2Var.f6557b;
        v0.b0 b0Var = m2Var.a;
        return b0Var.q() || b0Var.h(bVar2.a, bVar).f13814f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean Y() {
        return Boolean.valueOf(this.C);
    }

    private void Y0(boolean z4, int i4, boolean z5, int i5) {
        this.B.b(z5 ? 1 : 0);
        this.A = this.A.e(z4, i5, i4);
        v1(false, false);
        m0(z4);
        if (!i1()) {
            o1();
            t1();
            return;
        }
        int i6 = this.A.f6560e;
        if (i6 == 3) {
            this.f6527p.f();
            l1();
            this.f6520i.h(2);
        } else if (i6 == 2) {
            this.f6520i.h(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(n2 n2Var) {
        try {
            s(n2Var);
        } catch (ExoPlaybackException e4) {
            y0.n.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e4);
            throw new RuntimeException(e4);
        }
    }

    private void Z0(v0.v vVar) {
        S0(vVar);
        P(this.f6527p.getPlaybackParameters(), true);
    }

    private void a0() {
        boolean h12 = h1();
        this.H = h12;
        if (h12) {
            this.f6531t.m().e(this.P, this.f6527p.getPlaybackParameters().a, this.G);
        }
        p1();
    }

    private void a1(v.c cVar) {
        this.W = cVar;
        this.f6531t.Q(this.A.a, cVar);
    }

    private void b0() {
        this.B.c(this.A);
        if (this.B.a) {
            this.f6530s.a(this.B);
            this.B = new e(this.A);
        }
    }

    private void b1(int i4) {
        this.I = i4;
        if (!this.f6531t.S(this.A.a, i4)) {
            I0(true);
        }
        L(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(long r9, long r11) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.c0(long, long):void");
    }

    private void c1(v2 v2Var) {
        this.f6537z = v2Var;
    }

    private boolean d0() {
        u1 s4;
        this.f6531t.F(this.P);
        boolean z4 = false;
        if (this.f6531t.O() && (s4 = this.f6531t.s(this.P, this.A)) != null) {
            t1 g4 = this.f6531t.g(s4);
            g4.a.j(this, s4.f7106b);
            if (this.f6531t.t() == g4) {
                A0(s4.f7106b);
            }
            L(false);
            z4 = true;
        }
        if (this.H) {
            this.H = U();
            p1();
        } else {
            a0();
        }
        return z4;
    }

    private void d1(boolean z4) {
        this.J = z4;
        if (!this.f6531t.T(this.A.a, z4)) {
            I0(true);
        }
        L(false);
    }

    private void e0() {
        boolean z4;
        t1 t4 = this.f6531t.t();
        if (t4 != null) {
            q1.e0 p4 = t4.p();
            boolean z5 = false;
            int i4 = 0;
            boolean z6 = false;
            while (true) {
                if (i4 >= this.f6513b.length) {
                    z4 = true;
                    break;
                }
                if (p4.c(i4)) {
                    if (this.f6513b[i4].c() != 1) {
                        z4 = false;
                        break;
                    } else if (p4.f13161b[i4].a != 0) {
                        z6 = true;
                    }
                }
                i4++;
            }
            if (z6 && z4) {
                z5 = true;
            }
            V0(z5);
        }
    }

    private void e1(n1.u uVar) {
        this.B.b(1);
        M(this.f6532u.D(uVar), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0() {
        /*
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r14.g1()
            if (r2 == 0) goto L6e
            if (r1 == 0) goto Ld
            r14.b0()
        Ld:
            androidx.media3.exoplayer.w1 r1 = r14.f6531t
            androidx.media3.exoplayer.t1 r1 = r1.b()
            java.lang.Object r1 = y0.a.e(r1)
            androidx.media3.exoplayer.t1 r1 = (androidx.media3.exoplayer.t1) r1
            androidx.media3.exoplayer.m2 r2 = r14.A
            androidx.media3.exoplayer.source.r$b r2 = r2.f6557b
            java.lang.Object r2 = r2.a
            androidx.media3.exoplayer.u1 r3 = r1.f7093f
            androidx.media3.exoplayer.source.r$b r3 = r3.a
            java.lang.Object r3 = r3.a
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L45
            androidx.media3.exoplayer.m2 r2 = r14.A
            androidx.media3.exoplayer.source.r$b r2 = r2.f6557b
            int r4 = r2.f7058b
            r5 = -1
            if (r4 != r5) goto L45
            androidx.media3.exoplayer.u1 r4 = r1.f7093f
            androidx.media3.exoplayer.source.r$b r4 = r4.a
            int r6 = r4.f7058b
            if (r6 != r5) goto L45
            int r2 = r2.f7061e
            int r4 = r4.f7061e
            if (r2 == r4) goto L45
            r2 = r3
            goto L46
        L45:
            r2 = r0
        L46:
            androidx.media3.exoplayer.u1 r1 = r1.f7093f
            androidx.media3.exoplayer.source.r$b r5 = r1.a
            long r10 = r1.f7106b
            long r8 = r1.f7107c
            r12 = r2 ^ 1
            r13 = 0
            r4 = r14
            r6 = r10
            androidx.media3.exoplayer.m2 r1 = r4.Q(r5, r6, r8, r10, r12, r13)
            r14.A = r1
            r14.z0()
            r14.t1()
            androidx.media3.exoplayer.m2 r1 = r14.A
            int r1 = r1.f6560e
            r2 = 3
            if (r1 != r2) goto L69
            r14.l1()
        L69:
            r14.p()
            r1 = r3
            goto L2
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.f0():void");
    }

    private void f1(int i4) {
        m2 m2Var = this.A;
        if (m2Var.f6560e != i4) {
            if (i4 != 2) {
                this.V = -9223372036854775807L;
            }
            this.A = m2Var.h(i4);
        }
    }

    private void g0(boolean z4) {
        if (this.W.a != -9223372036854775807L) {
            if (z4 || !this.A.a.equals(this.X)) {
                v0.b0 b0Var = this.A.a;
                this.X = b0Var;
                this.f6531t.x(b0Var);
            }
        }
    }

    private boolean g1() {
        t1 t4;
        t1 k4;
        return i1() && !this.E && (t4 = this.f6531t.t()) != null && (k4 = t4.k()) != null && this.P >= k4.n() && k4.f7094g;
    }

    private void h0() {
        t1 u2 = this.f6531t.u();
        if (u2 == null) {
            return;
        }
        int i4 = 0;
        if (u2.k() != null && !this.E) {
            if (S()) {
                if (u2.k().f7091d || this.P >= u2.k().n()) {
                    q1.e0 p4 = u2.p();
                    t1 c2 = this.f6531t.c();
                    q1.e0 p5 = c2.p();
                    v0.b0 b0Var = this.A.a;
                    u1(b0Var, c2.f7093f.a, b0Var, u2.f7093f.a, -9223372036854775807L, false);
                    if (c2.f7091d && c2.a.readDiscontinuity() != -9223372036854775807L) {
                        P0(c2.n());
                        if (c2.s()) {
                            return;
                        }
                        this.f6531t.I(c2);
                        L(false);
                        a0();
                        return;
                    }
                    for (int i5 = 0; i5 < this.f6513b.length; i5++) {
                        boolean c4 = p4.c(i5);
                        boolean c5 = p5.c(i5);
                        if (c4 && !this.f6513b[i5].n()) {
                            boolean z4 = this.f6515d[i5].c() == -2;
                            t2 t2Var = p4.f13161b[i5];
                            t2 t2Var2 = p5.f13161b[i5];
                            if (!c5 || !t2Var2.equals(t2Var) || z4) {
                                Q0(this.f6513b[i5], c2.n());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!u2.f7093f.f7113i && !this.E) {
            return;
        }
        while (true) {
            q2[] q2VarArr = this.f6513b;
            if (i4 >= q2VarArr.length) {
                return;
            }
            q2 q2Var = q2VarArr[i4];
            n1.t tVar = u2.f7090c[i4];
            if (tVar != null && q2Var.y() == tVar && q2Var.h()) {
                long j2 = u2.f7093f.f7109e;
                Q0(q2Var, (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? -9223372036854775807L : u2.m() + u2.f7093f.f7109e);
            }
            i4++;
        }
    }

    private boolean h1() {
        if (!U()) {
            return false;
        }
        t1 m4 = this.f6531t.m();
        long I = I(m4.l());
        p1.a aVar = new p1.a(this.f6535x, this.A.a, m4.f7093f.a, m4 == this.f6531t.t() ? m4.A(this.P) : m4.A(this.P) - m4.f7093f.f7106b, I, this.f6527p.getPlaybackParameters().a, this.A.f6567l, this.F, k1(this.A.a, m4.f7093f.a) ? this.f6533v.b() : -9223372036854775807L);
        boolean f4 = this.f6518g.f(aVar);
        t1 t4 = this.f6531t.t();
        if (f4 || !t4.f7091d || I >= 500000) {
            return f4;
        }
        if (this.f6525n <= 0 && !this.f6526o) {
            return f4;
        }
        t4.a.discardBuffer(this.A.f6574s, false);
        return this.f6518g.f(aVar);
    }

    private void i0() {
        t1 u2 = this.f6531t.u();
        if (u2 == null || this.f6531t.t() == u2 || u2.f7094g || !v0()) {
            return;
        }
        w();
    }

    private boolean i1() {
        m2 m2Var = this.A;
        return m2Var.f6567l && m2Var.f6569n == 0;
    }

    private void j0() {
        M(this.f6532u.i(), true);
    }

    private boolean j1(boolean z4) {
        if (this.N == 0) {
            return W();
        }
        if (!z4) {
            return false;
        }
        if (!this.A.f6562g) {
            return true;
        }
        t1 t4 = this.f6531t.t();
        long b2 = k1(this.A.a, t4.f7093f.a) ? this.f6533v.b() : -9223372036854775807L;
        t1 m4 = this.f6531t.m();
        return (m4.s() && m4.f7093f.f7113i) || (m4.f7093f.a.b() && !m4.f7091d) || this.f6518g.a(new p1.a(this.f6535x, this.A.a, t4.f7093f.a, t4.A(this.P), H(), this.f6527p.getPlaybackParameters().a, this.A.f6567l, this.F, b2));
    }

    private void k0(c cVar) {
        this.B.b(1);
        throw null;
    }

    private boolean k1(v0.b0 b0Var, r.b bVar) {
        if (bVar.b() || b0Var.q()) {
            return false;
        }
        b0Var.n(b0Var.h(bVar.a, this.f6524m).f13811c, this.f6523l);
        if (!this.f6523l.f()) {
            return false;
        }
        b0.c cVar = this.f6523l;
        return cVar.f13833i && cVar.f13830f != -9223372036854775807L;
    }

    private void l0() {
        for (t1 t4 = this.f6531t.t(); t4 != null; t4 = t4.k()) {
            for (q1.y yVar : t4.p().f13162c) {
                if (yVar != null) {
                    yVar.j();
                }
            }
        }
    }

    private void l1() {
        t1 t4 = this.f6531t.t();
        if (t4 == null) {
            return;
        }
        q1.e0 p4 = t4.p();
        for (int i4 = 0; i4 < this.f6513b.length; i4++) {
            if (p4.c(i4) && this.f6513b[i4].getState() == 1) {
                this.f6513b[i4].start();
            }
        }
    }

    private void m0(boolean z4) {
        for (t1 t4 = this.f6531t.t(); t4 != null; t4 = t4.k()) {
            for (q1.y yVar : t4.p().f13162c) {
                if (yVar != null) {
                    yVar.m(z4);
                }
            }
        }
    }

    private void n0() {
        for (t1 t4 = this.f6531t.t(); t4 != null; t4 = t4.k()) {
            for (q1.y yVar : t4.p().f13162c) {
                if (yVar != null) {
                    yVar.t();
                }
            }
        }
    }

    private void n1(boolean z4, boolean z5) {
        y0(z4 || !this.K, false, true, false);
        this.B.b(z5 ? 1 : 0);
        this.f6518g.i(this.f6535x);
        f1(1);
    }

    private void o(b bVar, int i4) {
        this.B.b(1);
        l2 l2Var = this.f6532u;
        if (i4 == -1) {
            i4 = l2Var.r();
        }
        M(l2Var.f(i4, bVar.a, bVar.f6538b), false);
    }

    private void o1() {
        this.f6527p.g();
        for (q2 q2Var : this.f6513b) {
            if (V(q2Var)) {
                y(q2Var);
            }
        }
    }

    private void p() {
        q1.e0 p4 = this.f6531t.t().p();
        for (int i4 = 0; i4 < this.f6513b.length; i4++) {
            if (p4.c(i4)) {
                this.f6513b[i4].b();
            }
        }
    }

    private void p1() {
        t1 m4 = this.f6531t.m();
        boolean z4 = this.H || (m4 != null && m4.a.isLoading());
        m2 m2Var = this.A;
        if (z4 != m2Var.f6562g) {
            this.A = m2Var.b(z4);
        }
    }

    private void q() {
        x0();
    }

    private void q0() {
        this.B.b(1);
        y0(false, false, false, true);
        this.f6518g.h(this.f6535x);
        f1(this.A.a.q() ? 4 : 2);
        this.f6532u.w(this.f6519h.b());
        this.f6520i.h(2);
    }

    private void q1(r.b bVar, n1.y yVar, q1.e0 e0Var) {
        this.f6518g.e(this.f6535x, this.A.a, bVar, this.f6513b, yVar, e0Var.f13162c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public t1 r(u1 u1Var, long j2) {
        return new t1(this.f6515d, j2, this.f6516e, this.f6518g.d(), this.f6532u, u1Var, this.f6517f);
    }

    private void r1(int i4, int i5, List list) {
        this.B.b(1);
        M(this.f6532u.E(i4, i5, list), false);
    }

    private void s(n2 n2Var) {
        if (n2Var.j()) {
            return;
        }
        try {
            n2Var.g().handleMessage(n2Var.i(), n2Var.e());
        } finally {
            n2Var.k(true);
        }
    }

    private void s0() {
        try {
            y0(true, false, true, false);
            t0();
            this.f6518g.c(this.f6535x);
            f1(1);
            HandlerThread handlerThread = this.f6521j;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.C = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f6521j;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.C = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void s1() {
        if (this.A.a.q() || !this.f6532u.t()) {
            return;
        }
        boolean d02 = d0();
        h0();
        i0();
        f0();
        g0(d02);
    }

    private void t(q2 q2Var) {
        if (V(q2Var)) {
            this.f6527p.a(q2Var);
            y(q2Var);
            q2Var.disable();
            this.N--;
        }
    }

    private void t0() {
        for (int i4 = 0; i4 < this.f6513b.length; i4++) {
            this.f6515d[i4].g();
            this.f6513b[i4].release();
        }
    }

    private void t1() {
        t1 t4 = this.f6531t.t();
        if (t4 == null) {
            return;
        }
        long readDiscontinuity = t4.f7091d ? t4.a.readDiscontinuity() : -9223372036854775807L;
        if (readDiscontinuity != -9223372036854775807L) {
            if (!t4.s()) {
                this.f6531t.I(t4);
                L(false);
                a0();
            }
            A0(readDiscontinuity);
            if (readDiscontinuity != this.A.f6574s) {
                m2 m2Var = this.A;
                this.A = Q(m2Var.f6557b, readDiscontinuity, m2Var.f6558c, readDiscontinuity, true, 5);
            }
        } else {
            long h4 = this.f6527p.h(t4 != this.f6531t.u());
            this.P = h4;
            long A = t4.A(h4);
            c0(this.A.f6574s, A);
            if (this.f6527p.k()) {
                boolean z4 = !this.B.f6547d;
                m2 m2Var2 = this.A;
                this.A = Q(m2Var2.f6557b, A, m2Var2.f6558c, A, z4, 6);
            } else {
                this.A.o(A);
            }
        }
        this.A.f6572q = this.f6531t.m().j();
        this.A.f6573r = H();
        m2 m2Var3 = this.A;
        if (m2Var3.f6567l && m2Var3.f6560e == 3 && k1(m2Var3.a, m2Var3.f6557b) && this.A.f6570o.a == 1.0f) {
            float a3 = this.f6533v.a(B(), H());
            if (this.f6527p.getPlaybackParameters().a != a3) {
                S0(this.A.f6570o.b(a3));
                O(this.A.f6570o, this.f6527p.getPlaybackParameters().a, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void u() {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.u():void");
    }

    private void u0(int i4, int i5, n1.u uVar) {
        this.B.b(1);
        M(this.f6532u.A(i4, i5, uVar), false);
    }

    private void u1(v0.b0 b0Var, r.b bVar, v0.b0 b0Var2, r.b bVar2, long j2, boolean z4) {
        if (!k1(b0Var, bVar)) {
            v0.v vVar = bVar.b() ? v0.v.f14109d : this.A.f6570o;
            if (this.f6527p.getPlaybackParameters().equals(vVar)) {
                return;
            }
            S0(vVar);
            O(this.A.f6570o, vVar.a, false, false);
            return;
        }
        b0Var.n(b0Var.h(bVar.a, this.f6524m).f13811c, this.f6523l);
        this.f6533v.e((r.g) y0.n0.h(this.f6523l.f13834j));
        if (j2 != -9223372036854775807L) {
            this.f6533v.d(D(b0Var, bVar.a, j2));
            return;
        }
        if (!y0.n0.c(!b0Var2.q() ? b0Var2.n(b0Var2.h(bVar2.a, this.f6524m).f13811c, this.f6523l).a : null, this.f6523l.a) || z4) {
            this.f6533v.d(-9223372036854775807L);
        }
    }

    private void v(int i4, boolean z4, long j2) {
        q2 q2Var = this.f6513b[i4];
        if (V(q2Var)) {
            return;
        }
        t1 u2 = this.f6531t.u();
        boolean z5 = u2 == this.f6531t.t();
        q1.e0 p4 = u2.p();
        t2 t2Var = p4.f13161b[i4];
        androidx.media3.common.a[] C = C(p4.f13162c[i4]);
        boolean z6 = i1() && this.A.f6560e == 3;
        boolean z7 = !z4 && z6;
        this.N++;
        this.f6514c.add(q2Var);
        q2Var.i(t2Var, C, u2.f7090c[i4], this.P, z7, z5, j2, u2.m(), u2.f7093f.a);
        q2Var.handleMessage(11, new a());
        this.f6527p.b(q2Var);
        if (z6 && z5) {
            q2Var.start();
        }
    }

    private boolean v0() {
        t1 u2 = this.f6531t.u();
        q1.e0 p4 = u2.p();
        int i4 = 0;
        boolean z4 = false;
        while (true) {
            q2[] q2VarArr = this.f6513b;
            if (i4 >= q2VarArr.length) {
                return !z4;
            }
            q2 q2Var = q2VarArr[i4];
            if (V(q2Var)) {
                boolean z5 = q2Var.y() != u2.f7090c[i4];
                if (!p4.c(i4) || z5) {
                    if (!q2Var.n()) {
                        q2Var.f(C(p4.f13162c[i4]), u2.f7090c[i4], u2.n(), u2.m(), u2.f7093f.a);
                        if (this.M) {
                            V0(false);
                        }
                    } else if (q2Var.isEnded()) {
                        t(q2Var);
                    } else {
                        z4 = true;
                    }
                }
            }
            i4++;
        }
    }

    private void v1(boolean z4, boolean z5) {
        this.F = z4;
        this.G = (!z4 || z5) ? -9223372036854775807L : this.f6529r.elapsedRealtime();
    }

    private void w() {
        x(new boolean[this.f6513b.length], this.f6531t.u().n());
    }

    private void w0() {
        float f4 = this.f6527p.getPlaybackParameters().a;
        t1 u2 = this.f6531t.u();
        q1.e0 e0Var = null;
        boolean z4 = true;
        for (t1 t4 = this.f6531t.t(); t4 != null && t4.f7091d; t4 = t4.k()) {
            q1.e0 x4 = t4.x(f4, this.A.a);
            if (t4 == this.f6531t.t()) {
                e0Var = x4;
            }
            if (!x4.a(t4.p())) {
                if (z4) {
                    t1 t5 = this.f6531t.t();
                    boolean I = this.f6531t.I(t5);
                    boolean[] zArr = new boolean[this.f6513b.length];
                    long b2 = t5.b((q1.e0) y0.a.e(e0Var), this.A.f6574s, I, zArr);
                    m2 m2Var = this.A;
                    boolean z5 = (m2Var.f6560e == 4 || b2 == m2Var.f6574s) ? false : true;
                    m2 m2Var2 = this.A;
                    this.A = Q(m2Var2.f6557b, b2, m2Var2.f6558c, m2Var2.f6559d, z5, 5);
                    if (z5) {
                        A0(b2);
                    }
                    boolean[] zArr2 = new boolean[this.f6513b.length];
                    int i4 = 0;
                    while (true) {
                        q2[] q2VarArr = this.f6513b;
                        if (i4 >= q2VarArr.length) {
                            break;
                        }
                        q2 q2Var = q2VarArr[i4];
                        boolean V = V(q2Var);
                        zArr2[i4] = V;
                        n1.t tVar = t5.f7090c[i4];
                        if (V) {
                            if (tVar != q2Var.y()) {
                                t(q2Var);
                            } else if (zArr[i4]) {
                                q2Var.A(this.P);
                            }
                        }
                        i4++;
                    }
                    x(zArr2, this.P);
                } else {
                    this.f6531t.I(t4);
                    if (t4.f7091d) {
                        t4.a(x4, Math.max(t4.f7093f.f7106b, t4.A(this.P)), false);
                    }
                }
                L(true);
                if (this.A.f6560e != 4) {
                    a0();
                    t1();
                    this.f6520i.h(2);
                    return;
                }
                return;
            }
            if (t4 == u2) {
                z4 = false;
            }
        }
    }

    private void w1(float f4) {
        for (t1 t4 = this.f6531t.t(); t4 != null; t4 = t4.k()) {
            for (q1.y yVar : t4.p().f13162c) {
                if (yVar != null) {
                    yVar.h(f4);
                }
            }
        }
    }

    private void x(boolean[] zArr, long j2) {
        t1 u2 = this.f6531t.u();
        q1.e0 p4 = u2.p();
        for (int i4 = 0; i4 < this.f6513b.length; i4++) {
            if (!p4.c(i4) && this.f6514c.remove(this.f6513b[i4])) {
                this.f6513b[i4].reset();
            }
        }
        for (int i5 = 0; i5 < this.f6513b.length; i5++) {
            if (p4.c(i5)) {
                v(i5, zArr[i5], j2);
            }
        }
        u2.f7094g = true;
    }

    private void x0() {
        w0();
        I0(true);
    }

    private synchronized void x1(Supplier supplier, long j2) {
        long elapsedRealtime = this.f6529r.elapsedRealtime() + j2;
        boolean z4 = false;
        while (!((Boolean) supplier.get()).booleanValue() && j2 > 0) {
            try {
                this.f6529r.b();
                wait(j2);
            } catch (InterruptedException unused) {
                z4 = true;
            }
            j2 = elapsedRealtime - this.f6529r.elapsedRealtime();
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    private void y(q2 q2Var) {
        if (q2Var.getState() == 2) {
            q2Var.stop();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r5.equals(r33.A.f6557b) == false) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void y0(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.m1.y0(boolean, boolean, boolean, boolean):void");
    }

    private void z0() {
        t1 t4 = this.f6531t.t();
        this.E = t4 != null && t4.f7093f.f7112h && this.D;
    }

    public Looper G() {
        return this.f6522k;
    }

    public void U0(List list, int i4, long j2, n1.u uVar) {
        this.f6520i.c(17, new b(list, uVar, i4, j2, null)).a();
    }

    public void X0(boolean z4, int i4, int i5) {
        this.f6520i.e(1, z4 ? 1 : 0, i4 | (i5 << 4)).a();
    }

    @Override // q1.d0.a
    public void a(q2 q2Var) {
        this.f6520i.h(26);
    }

    @Override // q1.d0.a
    public void b() {
        this.f6520i.h(10);
    }

    @Override // androidx.media3.exoplayer.l2.d
    public void c() {
        this.f6520i.j(2);
        this.f6520i.h(22);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void d(androidx.media3.exoplayer.source.q qVar) {
        this.f6520i.c(8, qVar).a();
    }

    @Override // androidx.media3.exoplayer.n2.a
    public synchronized void f(n2 n2Var) {
        if (!this.C && this.f6522k.getThread().isAlive()) {
            this.f6520i.c(14, n2Var).a();
            return;
        }
        y0.n.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        n2Var.k(false);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i4;
        t1 u2;
        int i5;
        int i6 = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
        try {
            switch (message.what) {
                case 1:
                    boolean z4 = message.arg1 != 0;
                    int i7 = message.arg2;
                    Y0(z4, i7 >> 4, true, i7 & 15);
                    break;
                case 2:
                    u();
                    break;
                case 3:
                    J0((h) message.obj);
                    break;
                case 4:
                    Z0((v0.v) message.obj);
                    break;
                case 5:
                    c1((v2) message.obj);
                    break;
                case 6:
                    n1(false, true);
                    break;
                case 7:
                    s0();
                    return true;
                case 8:
                    N((androidx.media3.exoplayer.source.q) message.obj);
                    break;
                case 9:
                    J((androidx.media3.exoplayer.source.q) message.obj);
                    break;
                case 10:
                    w0();
                    break;
                case 11:
                    b1(message.arg1);
                    break;
                case 12:
                    d1(message.arg1 != 0);
                    break;
                case 13:
                    R0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    M0((n2) message.obj);
                    break;
                case 15:
                    O0((n2) message.obj);
                    break;
                case 16:
                    P((v0.v) message.obj, false);
                    break;
                case 17:
                    T0((b) message.obj);
                    break;
                case 18:
                    o((b) message.obj, message.arg1);
                    break;
                case 19:
                    androidx.appcompat.app.b0.a(message.obj);
                    k0(null);
                    break;
                case 20:
                    u0(message.arg1, message.arg2, (n1.u) message.obj);
                    break;
                case 21:
                    e1((n1.u) message.obj);
                    break;
                case 22:
                    j0();
                    break;
                case 23:
                    W0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    q();
                    break;
                case 26:
                    x0();
                    break;
                case 27:
                    r1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    a1((v.c) message.obj);
                    break;
                case 29:
                    q0();
                    break;
            }
        } catch (ParserException e4) {
            int i8 = e4.dataType;
            if (i8 == 1) {
                i5 = e4.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i8 == 4) {
                    i5 = e4.contentIsMalformed ? 3002 : 3004;
                }
                K(e4, i6);
            }
            i6 = i5;
            K(e4, i6);
        } catch (DataSourceException e5) {
            K(e5, e5.reason);
        } catch (ExoPlaybackException e6) {
            ExoPlaybackException exoPlaybackException = e6;
            if (exoPlaybackException.type == 1 && (u2 = this.f6531t.u()) != null) {
                exoPlaybackException = exoPlaybackException.a(u2.f7093f.a);
            }
            if (exoPlaybackException.isRecoverable && (this.T == null || (i4 = exoPlaybackException.errorCode) == 5004 || i4 == 5003)) {
                y0.n.i("ExoPlayerImplInternal", "Recoverable renderer error", exoPlaybackException);
                ExoPlaybackException exoPlaybackException2 = this.T;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(exoPlaybackException);
                    exoPlaybackException = this.T;
                } else {
                    this.T = exoPlaybackException;
                }
                y0.j jVar = this.f6520i;
                jVar.g(jVar.c(25, exoPlaybackException));
            } else {
                ExoPlaybackException exoPlaybackException3 = this.T;
                if (exoPlaybackException3 != null) {
                    exoPlaybackException3.addSuppressed(exoPlaybackException);
                    exoPlaybackException = this.T;
                }
                ExoPlaybackException exoPlaybackException4 = exoPlaybackException;
                y0.n.d("ExoPlayerImplInternal", "Playback error", exoPlaybackException4);
                if (exoPlaybackException4.type == 1 && this.f6531t.t() != this.f6531t.u()) {
                    while (this.f6531t.t() != this.f6531t.u()) {
                        this.f6531t.b();
                    }
                    t1 t1Var = (t1) y0.a.e(this.f6531t.t());
                    b0();
                    u1 u1Var = t1Var.f7093f;
                    r.b bVar = u1Var.a;
                    long j2 = u1Var.f7106b;
                    this.A = Q(bVar, j2, u1Var.f7107c, j2, true, 0);
                }
                n1(true, false);
                this.A = this.A.f(exoPlaybackException4);
            }
        } catch (DrmSession.DrmSessionException e7) {
            K(e7, e7.errorCode);
        } catch (BehindLiveWindowException e8) {
            K(e8, 1002);
        } catch (IOException e9) {
            K(e9, 2000);
        } catch (RuntimeException e10) {
            if ((e10 instanceof IllegalStateException) || (e10 instanceof IllegalArgumentException)) {
                i6 = 1004;
            }
            ExoPlaybackException e11 = ExoPlaybackException.e(e10, i6);
            y0.n.d("ExoPlayerImplInternal", "Playback error", e11);
            n1(true, false);
            this.A = this.A.f(e11);
        }
        b0();
        return true;
    }

    @Override // androidx.media3.exoplayer.s.a
    public void j(v0.v vVar) {
        this.f6520i.c(16, vVar).a();
    }

    public void m1() {
        this.f6520i.a(6).a();
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: o0, reason: merged with bridge method [inline-methods] */
    public void e(androidx.media3.exoplayer.source.q qVar) {
        this.f6520i.c(9, qVar).a();
    }

    public void p0() {
        this.f6520i.a(29).a();
    }

    public synchronized boolean r0() {
        if (!this.C && this.f6522k.getThread().isAlive()) {
            this.f6520i.h(7);
            x1(new Supplier() { // from class: androidx.media3.exoplayer.j1
                public final Object get() {
                    Boolean Y2;
                    Y2 = m1.this.Y();
                    return Y2;
                }
            }, this.f6534w);
            return this.C;
        }
        return true;
    }

    public void z(long j2) {
        this.U = j2;
    }
}
