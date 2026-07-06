package o1;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.e0;
import androidx.media3.exoplayer.source.f0;
import androidx.media3.exoplayer.source.s;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n1.t;
import y0.n0;

/* loaded from: classes.dex */
public class h implements t, f0, Loader.b, Loader.f {

    /* renamed from: b, reason: collision with root package name */
    public final int f12969b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f12970c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.a[] f12971d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean[] f12972e;

    /* renamed from: f, reason: collision with root package name */
    private final i f12973f;

    /* renamed from: g, reason: collision with root package name */
    private final f0.a f12974g;

    /* renamed from: h, reason: collision with root package name */
    private final s.a f12975h;

    /* renamed from: i, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f12976i;

    /* renamed from: j, reason: collision with root package name */
    private final Loader f12977j;

    /* renamed from: k, reason: collision with root package name */
    private final g f12978k;

    /* renamed from: l, reason: collision with root package name */
    private final ArrayList f12979l;

    /* renamed from: m, reason: collision with root package name */
    private final List f12980m;

    /* renamed from: n, reason: collision with root package name */
    private final e0 f12981n;

    /* renamed from: o, reason: collision with root package name */
    private final e0[] f12982o;

    /* renamed from: p, reason: collision with root package name */
    private final c f12983p;

    /* renamed from: q, reason: collision with root package name */
    private e f12984q;

    /* renamed from: r, reason: collision with root package name */
    private androidx.media3.common.a f12985r;

    /* renamed from: s, reason: collision with root package name */
    private b f12986s;

    /* renamed from: t, reason: collision with root package name */
    private long f12987t;

    /* renamed from: u, reason: collision with root package name */
    private long f12988u;

    /* renamed from: v, reason: collision with root package name */
    private int f12989v;

    /* renamed from: w, reason: collision with root package name */
    private o1.a f12990w;

    /* renamed from: x, reason: collision with root package name */
    boolean f12991x;

    /* loaded from: classes.dex */
    public final class a implements t {

        /* renamed from: b, reason: collision with root package name */
        public final h f12992b;

        /* renamed from: c, reason: collision with root package name */
        private final e0 f12993c;

        /* renamed from: d, reason: collision with root package name */
        private final int f12994d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f12995e;

        public a(h hVar, e0 e0Var, int i4) {
            this.f12992b = hVar;
            this.f12993c = e0Var;
            this.f12994d = i4;
        }

        private void b() {
            if (this.f12995e) {
                return;
            }
            h.this.f12975h.h(h.this.f12970c[this.f12994d], h.this.f12971d[this.f12994d], 0, null, h.this.f12988u);
            this.f12995e = true;
        }

        @Override // n1.t
        public void a() {
        }

        public void c() {
            y0.a.g(h.this.f12972e[this.f12994d]);
            h.this.f12972e[this.f12994d] = false;
        }

        @Override // n1.t
        public int d(long j2) {
            if (h.this.y()) {
                return 0;
            }
            int F = this.f12993c.F(j2, h.this.f12991x);
            if (h.this.f12990w != null) {
                F = Math.min(F, h.this.f12990w.g(this.f12994d + 1) - this.f12993c.D());
            }
            this.f12993c.e0(F);
            if (F > 0) {
                b();
            }
            return F;
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            if (h.this.y()) {
                return -3;
            }
            if (h.this.f12990w != null && h.this.f12990w.g(this.f12994d + 1) <= this.f12993c.D()) {
                return -3;
            }
            b();
            return this.f12993c.S(n1Var, decoderInputBuffer, i4, h.this.f12991x);
        }

        @Override // n1.t
        public boolean isReady() {
            return !h.this.y() && this.f12993c.L(h.this.f12991x);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(h hVar);
    }

    public h(int i4, int[] iArr, androidx.media3.common.a[] aVarArr, i iVar, f0.a aVar, r1.b bVar, long j2, androidx.media3.exoplayer.drm.i iVar2, h.a aVar2, androidx.media3.exoplayer.upstream.b bVar2, s.a aVar3) {
        this.f12969b = i4;
        int i5 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f12970c = iArr;
        this.f12971d = aVarArr == null ? new androidx.media3.common.a[0] : aVarArr;
        this.f12973f = iVar;
        this.f12974g = aVar;
        this.f12975h = aVar3;
        this.f12976i = bVar2;
        this.f12977j = new Loader("ChunkSampleStream");
        this.f12978k = new g();
        ArrayList arrayList = new ArrayList();
        this.f12979l = arrayList;
        this.f12980m = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f12982o = new e0[length];
        this.f12972e = new boolean[length];
        int i6 = length + 1;
        int[] iArr2 = new int[i6];
        e0[] e0VarArr = new e0[i6];
        e0 k4 = e0.k(bVar, iVar2, aVar2);
        this.f12981n = k4;
        iArr2[0] = i4;
        e0VarArr[0] = k4;
        while (i5 < length) {
            e0 l4 = e0.l(bVar);
            this.f12982o[i5] = l4;
            int i7 = i5 + 1;
            e0VarArr[i7] = l4;
            iArr2[i7] = this.f12970c[i5];
            i5 = i7;
        }
        this.f12983p = new c(iArr2, e0VarArr);
        this.f12987t = j2;
        this.f12988u = j2;
    }

    private void A(int i4) {
        o1.a aVar = (o1.a) this.f12979l.get(i4);
        androidx.media3.common.a aVar2 = aVar.f12962d;
        if (!aVar2.equals(this.f12985r)) {
            this.f12975h.h(this.f12969b, aVar2, aVar.f12963e, aVar.f12964f, aVar.f12965g);
        }
        this.f12985r = aVar2;
    }

    private int E(int i4, int i5) {
        do {
            i5++;
            if (i5 >= this.f12979l.size()) {
                return this.f12979l.size() - 1;
            }
        } while (((o1.a) this.f12979l.get(i5)).g(0) <= i4);
        return i5 - 1;
    }

    private void G() {
        this.f12981n.V();
        for (e0 e0Var : this.f12982o) {
            e0Var.V();
        }
    }

    private void r(int i4) {
        int min = Math.min(E(i4, 0), this.f12989v);
        if (min > 0) {
            n0.Q0(this.f12979l, 0, min);
            this.f12989v -= min;
        }
    }

    private void s(int i4) {
        y0.a.g(!this.f12977j.j());
        int size = this.f12979l.size();
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (!w(i4)) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        long j2 = v().f12966h;
        o1.a t4 = t(i4);
        if (this.f12979l.isEmpty()) {
            this.f12987t = this.f12988u;
        }
        this.f12991x = false;
        this.f12975h.C(this.f12969b, t4.f12965g, j2);
    }

    private o1.a t(int i4) {
        o1.a aVar = (o1.a) this.f12979l.get(i4);
        ArrayList arrayList = this.f12979l;
        n0.Q0(arrayList, i4, arrayList.size());
        this.f12989v = Math.max(this.f12989v, this.f12979l.size());
        int i5 = 0;
        this.f12981n.u(aVar.g(0));
        while (true) {
            e0[] e0VarArr = this.f12982o;
            if (i5 >= e0VarArr.length) {
                return aVar;
            }
            e0 e0Var = e0VarArr[i5];
            i5++;
            e0Var.u(aVar.g(i5));
        }
    }

    private o1.a v() {
        return (o1.a) this.f12979l.get(r0.size() - 1);
    }

    private boolean w(int i4) {
        int D;
        o1.a aVar = (o1.a) this.f12979l.get(i4);
        if (this.f12981n.D() > aVar.g(0)) {
            return true;
        }
        int i5 = 0;
        do {
            e0[] e0VarArr = this.f12982o;
            if (i5 >= e0VarArr.length) {
                return false;
            }
            D = e0VarArr[i5].D();
            i5++;
        } while (D <= aVar.g(i5));
        return true;
    }

    private boolean x(e eVar) {
        return eVar instanceof o1.a;
    }

    private void z() {
        int E = E(this.f12981n.D(), this.f12989v - 1);
        while (true) {
            int i4 = this.f12989v;
            if (i4 > E) {
                return;
            }
            this.f12989v = i4 + 1;
            A(i4);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public void l(e eVar, long j2, long j4, boolean z4) {
        this.f12984q = null;
        this.f12990w = null;
        n1.i iVar = new n1.i(eVar.a, eVar.f12960b, eVar.d(), eVar.c(), j2, j4, eVar.a());
        this.f12976i.c(eVar.a);
        this.f12975h.q(iVar, eVar.f12961c, this.f12969b, eVar.f12962d, eVar.f12963e, eVar.f12964f, eVar.f12965g, eVar.f12966h);
        if (z4) {
            return;
        }
        if (y()) {
            G();
        } else if (x(eVar)) {
            t(this.f12979l.size() - 1);
            if (this.f12979l.isEmpty()) {
                this.f12987t = this.f12988u;
            }
        }
        this.f12974g.e(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public void k(e eVar, long j2, long j4) {
        this.f12984q = null;
        this.f12973f.e(eVar);
        n1.i iVar = new n1.i(eVar.a, eVar.f12960b, eVar.d(), eVar.c(), j2, j4, eVar.a());
        this.f12976i.c(eVar.a);
        this.f12975h.t(iVar, eVar.f12961c, this.f12969b, eVar.f12962d, eVar.f12963e, eVar.f12964f, eVar.f12965g, eVar.f12966h);
        this.f12974g.e(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.media3.exoplayer.upstream.Loader.c f(o1.e r32, long r33, long r35, java.io.IOException r37, int r38) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.h.f(o1.e, long, long, java.io.IOException, int):androidx.media3.exoplayer.upstream.Loader$c");
    }

    public void F(b bVar) {
        this.f12986s = bVar;
        this.f12981n.R();
        for (e0 e0Var : this.f12982o) {
            e0Var.R();
        }
        this.f12977j.m(this);
    }

    public void H(long j2) {
        o1.a aVar;
        this.f12988u = j2;
        if (y()) {
            this.f12987t = j2;
            return;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f12979l.size(); i5++) {
            aVar = (o1.a) this.f12979l.get(i5);
            long j4 = aVar.f12965g;
            if (j4 == j2 && aVar.f12934k == -9223372036854775807L) {
                break;
            } else {
                if (j4 > j2) {
                    break;
                }
            }
        }
        aVar = null;
        if (aVar != null ? this.f12981n.Y(aVar.g(0)) : this.f12981n.Z(j2, j2 < getNextLoadPositionUs())) {
            this.f12989v = E(this.f12981n.D(), 0);
            e0[] e0VarArr = this.f12982o;
            int length = e0VarArr.length;
            while (i4 < length) {
                e0VarArr[i4].Z(j2, true);
                i4++;
            }
            return;
        }
        this.f12987t = j2;
        this.f12991x = false;
        this.f12979l.clear();
        this.f12989v = 0;
        if (!this.f12977j.j()) {
            this.f12977j.g();
            G();
            return;
        }
        this.f12981n.r();
        e0[] e0VarArr2 = this.f12982o;
        int length2 = e0VarArr2.length;
        while (i4 < length2) {
            e0VarArr2[i4].r();
            i4++;
        }
        this.f12977j.f();
    }

    public a I(long j2, int i4) {
        for (int i5 = 0; i5 < this.f12982o.length; i5++) {
            if (this.f12970c[i5] == i4) {
                y0.a.g(!this.f12972e[i5]);
                this.f12972e[i5] = true;
                this.f12982o[i5].Z(j2, true);
                return new a(this, this.f12982o[i5], i5);
            }
        }
        throw new IllegalStateException();
    }

    @Override // n1.t
    public void a() {
        this.f12977j.a();
        this.f12981n.O();
        if (this.f12977j.j()) {
            return;
        }
        this.f12973f.a();
    }

    @Override // androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        List list;
        long j2;
        if (this.f12991x || this.f12977j.j() || this.f12977j.i()) {
            return false;
        }
        boolean y4 = y();
        if (y4) {
            list = Collections.emptyList();
            j2 = this.f12987t;
        } else {
            list = this.f12980m;
            j2 = v().f12966h;
        }
        this.f12973f.g(q1Var, j2, list, this.f12978k);
        g gVar = this.f12978k;
        boolean z4 = gVar.f12968b;
        e eVar = gVar.a;
        gVar.a();
        if (z4) {
            this.f12987t = -9223372036854775807L;
            this.f12991x = true;
            return true;
        }
        if (eVar == null) {
            return false;
        }
        this.f12984q = eVar;
        if (x(eVar)) {
            o1.a aVar = (o1.a) eVar;
            if (y4) {
                long j4 = aVar.f12965g;
                long j5 = this.f12987t;
                if (j4 != j5) {
                    this.f12981n.b0(j5);
                    for (e0 e0Var : this.f12982o) {
                        e0Var.b0(this.f12987t);
                    }
                }
                this.f12987t = -9223372036854775807L;
            }
            aVar.i(this.f12983p);
            this.f12979l.add(aVar);
        } else if (eVar instanceof k) {
            ((k) eVar).e(this.f12983p);
        }
        this.f12975h.z(new n1.i(eVar.a, eVar.f12960b, this.f12977j.n(eVar, this, this.f12976i.b(eVar.f12961c))), eVar.f12961c, this.f12969b, eVar.f12962d, eVar.f12963e, eVar.f12964f, eVar.f12965g, eVar.f12966h);
        return true;
    }

    public long c(long j2, v2 v2Var) {
        return this.f12973f.c(j2, v2Var);
    }

    @Override // n1.t
    public int d(long j2) {
        if (y()) {
            return 0;
        }
        int F = this.f12981n.F(j2, this.f12991x);
        o1.a aVar = this.f12990w;
        if (aVar != null) {
            F = Math.min(F, aVar.g(0) - this.f12981n.D());
        }
        this.f12981n.e0(F);
        z();
        return F;
    }

    public void discardBuffer(long j2, boolean z4) {
        if (y()) {
            return;
        }
        int y4 = this.f12981n.y();
        this.f12981n.q(j2, z4, true);
        int y5 = this.f12981n.y();
        if (y5 > y4) {
            long z5 = this.f12981n.z();
            int i4 = 0;
            while (true) {
                e0[] e0VarArr = this.f12982o;
                if (i4 >= e0VarArr.length) {
                    break;
                }
                e0VarArr[i4].q(z5, z4, this.f12972e[i4]);
                i4++;
            }
        }
        r(y5);
    }

    @Override // n1.t
    public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
        if (y()) {
            return -3;
        }
        o1.a aVar = this.f12990w;
        if (aVar != null && aVar.g(0) <= this.f12981n.D()) {
            return -3;
        }
        z();
        return this.f12981n.S(n1Var, decoderInputBuffer, i4, this.f12991x);
    }

    @Override // androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        if (this.f12991x) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.f12987t;
        }
        long j2 = this.f12988u;
        o1.a v4 = v();
        if (!v4.f()) {
            if (this.f12979l.size() > 1) {
                v4 = (o1.a) this.f12979l.get(r2.size() - 2);
            } else {
                v4 = null;
            }
        }
        if (v4 != null) {
            j2 = Math.max(j2, v4.f12966h);
        }
        return Math.max(j2, this.f12981n.A());
    }

    @Override // androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        if (y()) {
            return this.f12987t;
        }
        if (this.f12991x) {
            return Long.MIN_VALUE;
        }
        return v().f12966h;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.f
    public void h() {
        this.f12981n.T();
        for (e0 e0Var : this.f12982o) {
            e0Var.T();
        }
        this.f12973f.release();
        b bVar = this.f12986s;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f12977j.j();
    }

    @Override // n1.t
    public boolean isReady() {
        return !y() && this.f12981n.L(this.f12991x);
    }

    @Override // androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        if (this.f12977j.i() || y()) {
            return;
        }
        if (!this.f12977j.j()) {
            int i4 = this.f12973f.i(j2, this.f12980m);
            if (i4 < this.f12979l.size()) {
                s(i4);
                return;
            }
            return;
        }
        e eVar = (e) y0.a.e(this.f12984q);
        if (!(x(eVar) && w(this.f12979l.size() - 1)) && this.f12973f.b(j2, eVar, this.f12980m)) {
            this.f12977j.f();
            if (x(eVar)) {
                this.f12990w = (o1.a) eVar;
            }
        }
    }

    public i u() {
        return this.f12973f;
    }

    boolean y() {
        return this.f12987t != -9223372036854775807L;
    }
}
