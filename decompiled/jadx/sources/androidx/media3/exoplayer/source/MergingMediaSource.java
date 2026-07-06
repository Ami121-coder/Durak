package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.r;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import v0.b0;
import v0.r;

/* loaded from: classes.dex */
public final class MergingMediaSource extends c {

    /* renamed from: v, reason: collision with root package name */
    private static final v0.r f6818v = new r.c().c("MergingMediaSource").a();

    /* renamed from: k, reason: collision with root package name */
    private final boolean f6819k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f6820l;

    /* renamed from: m, reason: collision with root package name */
    private final r[] f6821m;

    /* renamed from: n, reason: collision with root package name */
    private final v0.b0[] f6822n;

    /* renamed from: o, reason: collision with root package name */
    private final ArrayList f6823o;

    /* renamed from: p, reason: collision with root package name */
    private final n1.e f6824p;

    /* renamed from: q, reason: collision with root package name */
    private final Map f6825q;

    /* renamed from: r, reason: collision with root package name */
    private final Multimap f6826r;

    /* renamed from: s, reason: collision with root package name */
    private int f6827s;

    /* renamed from: t, reason: collision with root package name */
    private long[][] f6828t;

    /* renamed from: u, reason: collision with root package name */
    private IllegalMergeException f6829u;

    /* loaded from: classes.dex */
    public static final class IllegalMergeException extends IOException {
        public final int reason;

        public IllegalMergeException(int i4) {
            this.reason = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends m {

        /* renamed from: f, reason: collision with root package name */
        private final long[] f6830f;

        /* renamed from: g, reason: collision with root package name */
        private final long[] f6831g;

        public a(v0.b0 b0Var, Map map) {
            super(b0Var);
            int p4 = b0Var.p();
            this.f6831g = new long[b0Var.p()];
            b0.c cVar = new b0.c();
            for (int i4 = 0; i4 < p4; i4++) {
                this.f6831g[i4] = b0Var.n(i4, cVar).f13837m;
            }
            int i5 = b0Var.i();
            this.f6830f = new long[i5];
            b0.b bVar = new b0.b();
            for (int i6 = 0; i6 < i5; i6++) {
                b0Var.g(i6, bVar, true);
                long longValue = ((Long) y0.a.e((Long) map.get(bVar.f13810b))).longValue();
                long[] jArr = this.f6830f;
                longValue = longValue == Long.MIN_VALUE ? bVar.f13812d : longValue;
                jArr[i6] = longValue;
                long j2 = bVar.f13812d;
                if (j2 != -9223372036854775807L) {
                    long[] jArr2 = this.f6831g;
                    int i7 = bVar.f13811c;
                    jArr2[i7] = jArr2[i7] - (j2 - longValue);
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            super.g(i4, bVar, z4);
            bVar.f13812d = this.f6830f[i4];
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            long j4;
            super.o(i4, cVar, j2);
            long j5 = this.f6831g[i4];
            cVar.f13837m = j5;
            if (j5 != -9223372036854775807L) {
                long j6 = cVar.f13836l;
                if (j6 != -9223372036854775807L) {
                    j4 = Math.min(j6, j5);
                    cVar.f13836l = j4;
                    return cVar;
                }
            }
            j4 = cVar.f13836l;
            cVar.f13836l = j4;
            return cVar;
        }
    }

    public MergingMediaSource(boolean z4, boolean z5, n1.e eVar, r... rVarArr) {
        this.f6819k = z4;
        this.f6820l = z5;
        this.f6821m = rVarArr;
        this.f6824p = eVar;
        this.f6823o = new ArrayList(Arrays.asList(rVarArr));
        this.f6827s = -1;
        this.f6822n = new v0.b0[rVarArr.length];
        this.f6828t = new long[0];
        this.f6825q = new HashMap();
        this.f6826r = MultimapBuilder.hashKeys().arrayListValues().build();
    }

    public MergingMediaSource(boolean z4, boolean z5, r... rVarArr) {
        this(z4, z5, new n1.f(), rVarArr);
    }

    public MergingMediaSource(boolean z4, r... rVarArr) {
        this(z4, false, rVarArr);
    }

    public MergingMediaSource(r... rVarArr) {
        this(false, rVarArr);
    }

    private void I() {
        b0.b bVar = new b0.b();
        for (int i4 = 0; i4 < this.f6827s; i4++) {
            long j2 = -this.f6822n[0].f(i4, bVar).n();
            int i5 = 1;
            while (true) {
                v0.b0[] b0VarArr = this.f6822n;
                if (i5 < b0VarArr.length) {
                    this.f6828t[i4][i5] = j2 - (-b0VarArr[i5].f(i4, bVar).n());
                    i5++;
                }
            }
        }
    }

    private void L() {
        v0.b0[] b0VarArr;
        b0.b bVar = new b0.b();
        for (int i4 = 0; i4 < this.f6827s; i4++) {
            int i5 = 0;
            long j2 = Long.MIN_VALUE;
            while (true) {
                b0VarArr = this.f6822n;
                if (i5 >= b0VarArr.length) {
                    break;
                }
                long j4 = b0VarArr[i5].f(i4, bVar).j();
                if (j4 != -9223372036854775807L) {
                    long j5 = j4 + this.f6828t[i4][i5];
                    if (j2 == Long.MIN_VALUE || j5 < j2) {
                        j2 = j5;
                    }
                }
                i5++;
            }
            Object m4 = b0VarArr[0].m(i4);
            this.f6825q.put(m4, Long.valueOf(j2));
            Iterator it = this.f6826r.get(m4).iterator();
            while (it.hasNext()) {
                ((b) it.next()).l(0L, j2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public void A() {
        super.A();
        Arrays.fill(this.f6822n, (Object) null);
        this.f6827s = -1;
        this.f6829u = null;
        this.f6823o.clear();
        Collections.addAll(this.f6823o, this.f6821m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public r.b C(Integer num, r.b bVar) {
        if (num.intValue() == 0) {
            return bVar;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void F(Integer num, r rVar, v0.b0 b0Var) {
        if (this.f6829u != null) {
            return;
        }
        if (this.f6827s == -1) {
            this.f6827s = b0Var.i();
        } else if (b0Var.i() != this.f6827s) {
            this.f6829u = new IllegalMergeException(0);
            return;
        }
        if (this.f6828t.length == 0) {
            this.f6828t = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f6827s, this.f6822n.length);
        }
        this.f6823o.remove(rVar);
        this.f6822n[num.intValue()] = b0Var;
        if (this.f6823o.isEmpty()) {
            if (this.f6819k) {
                I();
            }
            v0.b0 b0Var2 = this.f6822n[0];
            if (this.f6820l) {
                L();
                b0Var2 = new a(b0Var2, this.f6825q);
            }
            z(b0Var2);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        int length = this.f6821m.length;
        q[] qVarArr = new q[length];
        int b2 = this.f6822n[0].b(bVar.a);
        for (int i4 = 0; i4 < length; i4++) {
            qVarArr[i4] = this.f6821m[i4].d(bVar.a(this.f6822n[i4].m(b2)), bVar2, j2 - this.f6828t[b2][i4]);
        }
        u uVar = new u(this.f6824p, this.f6828t[b2], qVarArr);
        if (!this.f6820l) {
            return uVar;
        }
        b bVar3 = new b(uVar, true, 0L, ((Long) y0.a.e((Long) this.f6825q.get(bVar.a))).longValue());
        this.f6826r.put(bVar.a, bVar3);
        return bVar3;
    }

    @Override // androidx.media3.exoplayer.source.r
    public v0.r e() {
        r[] rVarArr = this.f6821m;
        return rVarArr.length > 0 ? rVarArr[0].e() : f6818v;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        if (this.f6820l) {
            b bVar = (b) qVar;
            Iterator it = this.f6826r.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((b) entry.getValue()).equals(bVar)) {
                    this.f6826r.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            qVar = bVar.f6883b;
        }
        u uVar = (u) qVar;
        int i4 = 0;
        while (true) {
            r[] rVarArr = this.f6821m;
            if (i4 >= rVarArr.length) {
                return;
            }
            rVarArr[i4].h(uVar.f(i4));
            i4++;
        }
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.r
    public void m() {
        IllegalMergeException illegalMergeException = this.f6829u;
        if (illegalMergeException != null) {
            throw illegalMergeException;
        }
        super.m();
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public void p(v0.r rVar) {
        this.f6821m[0].p(rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public void y(b1.n nVar) {
        super.y(nVar);
        for (int i4 = 0; i4 < this.f6821m.length; i4++) {
            H(Integer.valueOf(i4), this.f6821m[i4]);
        }
    }
}
