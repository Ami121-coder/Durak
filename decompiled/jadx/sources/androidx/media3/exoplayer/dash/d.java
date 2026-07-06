package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.f;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.v2;
import b1.n;
import com.google.common.collect.ImmutableMap;
import e1.s3;
import g1.g;
import h1.i;
import h1.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o1.f;
import o1.k;
import p2.s;
import q1.y;
import r1.g;
import r1.l;
import v0.u;
import v1.h;
import y0.i0;
import y0.n0;

/* loaded from: classes.dex */
public class d implements androidx.media3.exoplayer.dash.a {
    private final l a;

    /* renamed from: b, reason: collision with root package name */
    private final g1.b f6323b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f6324c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6325d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.media3.datasource.a f6326e;

    /* renamed from: f, reason: collision with root package name */
    private final long f6327f;

    /* renamed from: g, reason: collision with root package name */
    private final int f6328g;

    /* renamed from: h, reason: collision with root package name */
    private final f.c f6329h;

    /* renamed from: i, reason: collision with root package name */
    protected final b[] f6330i;

    /* renamed from: j, reason: collision with root package name */
    private y f6331j;

    /* renamed from: k, reason: collision with root package name */
    private h1.c f6332k;

    /* renamed from: l, reason: collision with root package name */
    private int f6333l;

    /* renamed from: m, reason: collision with root package name */
    private IOException f6334m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6335n;

    /* renamed from: o, reason: collision with root package name */
    private long f6336o = -9223372036854775807L;

    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0056a {
        private final a.InterfaceC0050a a;

        /* renamed from: b, reason: collision with root package name */
        private final int f6337b;

        /* renamed from: c, reason: collision with root package name */
        private final f.a f6338c;

        public a(a.InterfaceC0050a interfaceC0050a) {
            this(interfaceC0050a, 1);
        }

        public a(a.InterfaceC0050a interfaceC0050a, int i4) {
            this(o1.d.f12942k, interfaceC0050a, i4);
        }

        public a(f.a aVar, a.InterfaceC0050a interfaceC0050a, int i4) {
            this.f6338c = aVar;
            this.a = interfaceC0050a;
            this.f6337b = i4;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0056a
        public androidx.media3.common.a c(androidx.media3.common.a aVar) {
            return this.f6338c.c(aVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0056a
        public androidx.media3.exoplayer.dash.a d(l lVar, h1.c cVar, g1.b bVar, int i4, int[] iArr, y yVar, int i5, long j2, boolean z4, List list, f.c cVar2, n nVar, s3 s3Var, r1.f fVar) {
            androidx.media3.datasource.a createDataSource = this.a.createDataSource();
            if (nVar != null) {
                createDataSource.addTransferListener(nVar);
            }
            return new d(this.f6338c, lVar, cVar, bVar, i4, iArr, yVar, i5, createDataSource, j2, this.f6337b, z4, list, cVar2, s3Var, fVar);
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0056a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a b(boolean z4) {
            this.f6338c.b(z4);
            return this;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0056a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public a a(s.a aVar) {
            this.f6338c.a(aVar);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class b {
        final o1.f a;

        /* renamed from: b, reason: collision with root package name */
        public final j f6339b;

        /* renamed from: c, reason: collision with root package name */
        public final h1.b f6340c;

        /* renamed from: d, reason: collision with root package name */
        public final g1.e f6341d;

        /* renamed from: e, reason: collision with root package name */
        private final long f6342e;

        /* renamed from: f, reason: collision with root package name */
        private final long f6343f;

        b(long j2, j jVar, h1.b bVar, o1.f fVar, long j4, g1.e eVar) {
            this.f6342e = j2;
            this.f6339b = jVar;
            this.f6340c = bVar;
            this.f6343f = j4;
            this.a = fVar;
            this.f6341d = eVar;
        }

        b b(long j2, j jVar) {
            long f4;
            g1.e l4 = this.f6339b.l();
            g1.e l5 = jVar.l();
            if (l4 == null) {
                return new b(j2, jVar, this.f6340c, this.a, this.f6343f, l4);
            }
            if (!l4.h()) {
                return new b(j2, jVar, this.f6340c, this.a, this.f6343f, l5);
            }
            long g4 = l4.g(j2);
            if (g4 == 0) {
                return new b(j2, jVar, this.f6340c, this.a, this.f6343f, l5);
            }
            y0.a.i(l5);
            long i4 = l4.i();
            long a = l4.a(i4);
            long j4 = g4 + i4;
            long j5 = j4 - 1;
            long a3 = l4.a(j5) + l4.b(j5, j2);
            long i5 = l5.i();
            long a5 = l5.a(i5);
            long j6 = this.f6343f;
            if (a3 != a5) {
                if (a3 < a5) {
                    throw new BehindLiveWindowException();
                }
                if (a5 < a) {
                    f4 = j6 - (l5.f(a, j2) - i4);
                    return new b(j2, jVar, this.f6340c, this.a, f4, l5);
                }
                j4 = l4.f(a5, j2);
            }
            f4 = j6 + (j4 - i5);
            return new b(j2, jVar, this.f6340c, this.a, f4, l5);
        }

        b c(g1.e eVar) {
            return new b(this.f6342e, this.f6339b, this.f6340c, this.a, this.f6343f, eVar);
        }

        b d(h1.b bVar) {
            return new b(this.f6342e, this.f6339b, bVar, this.a, this.f6343f, this.f6341d);
        }

        public long e(long j2) {
            return ((g1.e) y0.a.i(this.f6341d)).c(this.f6342e, j2) + this.f6343f;
        }

        public long f() {
            return ((g1.e) y0.a.i(this.f6341d)).i() + this.f6343f;
        }

        public long g(long j2) {
            return (e(j2) + ((g1.e) y0.a.i(this.f6341d)).j(this.f6342e, j2)) - 1;
        }

        public long h() {
            return ((g1.e) y0.a.i(this.f6341d)).g(this.f6342e);
        }

        public long i(long j2) {
            return k(j2) + ((g1.e) y0.a.i(this.f6341d)).b(j2 - this.f6343f, this.f6342e);
        }

        public long j(long j2) {
            return ((g1.e) y0.a.i(this.f6341d)).f(j2, this.f6342e) + this.f6343f;
        }

        public long k(long j2) {
            return ((g1.e) y0.a.i(this.f6341d)).a(j2 - this.f6343f);
        }

        public i l(long j2) {
            return ((g1.e) y0.a.i(this.f6341d)).e(j2 - this.f6343f);
        }

        public boolean m(long j2, long j4) {
            return ((g1.e) y0.a.i(this.f6341d)).h() || j4 == -9223372036854775807L || i(j2) <= j4;
        }
    }

    /* loaded from: classes.dex */
    protected static final class c extends o1.b {

        /* renamed from: e, reason: collision with root package name */
        private final b f6344e;

        /* renamed from: f, reason: collision with root package name */
        private final long f6345f;

        public c(b bVar, long j2, long j4, long j5) {
            super(j2, j4);
            this.f6344e = bVar;
            this.f6345f = j5;
        }

        @Override // o1.m
        public long a() {
            c();
            return this.f6344e.k(d());
        }

        @Override // o1.m
        public long b() {
            c();
            return this.f6344e.i(d());
        }
    }

    public d(f.a aVar, l lVar, h1.c cVar, g1.b bVar, int i4, int[] iArr, y yVar, int i5, androidx.media3.datasource.a aVar2, long j2, int i6, boolean z4, List list, f.c cVar2, s3 s3Var, r1.f fVar) {
        this.a = lVar;
        this.f6332k = cVar;
        this.f6323b = bVar;
        this.f6324c = iArr;
        this.f6331j = yVar;
        this.f6325d = i5;
        this.f6326e = aVar2;
        this.f6333l = i4;
        this.f6327f = j2;
        this.f6328g = i6;
        this.f6329h = cVar2;
        long g4 = cVar.g(i4);
        ArrayList n4 = n();
        this.f6330i = new b[yVar.length()];
        int i7 = 0;
        while (i7 < this.f6330i.length) {
            j jVar = (j) n4.get(yVar.f(i7));
            h1.b j4 = bVar.j(jVar.f9356c);
            int i8 = i7;
            this.f6330i[i8] = new b(g4, jVar, j4 == null ? (h1.b) jVar.f9356c.get(0) : j4, aVar.d(i5, jVar.f9355b, z4, list, cVar2, s3Var), 0L, jVar.l());
            i7 = i8 + 1;
        }
    }

    private b.a j(y yVar, List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = yVar.length();
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (yVar.a(i5, elapsedRealtime)) {
                i4++;
            }
        }
        int f4 = g1.b.f(list);
        return new b.a(f4, f4 - this.f6323b.g(list), length, i4);
    }

    private long k(long j2, long j4) {
        if (!this.f6332k.f9316d || this.f6330i[0].h() == 0) {
            return -9223372036854775807L;
        }
        return Math.max(0L, Math.min(m(j2), this.f6330i[0].i(this.f6330i[0].g(j2))) - j4);
    }

    private Pair l(long j2, i iVar, b bVar) {
        long j4 = j2 + 1;
        if (j4 >= bVar.h()) {
            return null;
        }
        i l4 = bVar.l(j4);
        String a3 = i0.a(iVar.b(bVar.f6340c.a), l4.b(bVar.f6340c.a));
        String str = l4.a + "-";
        if (l4.f9352b != -1) {
            str = str + (l4.a + l4.f9352b);
        }
        return new Pair(a3, str);
    }

    private long m(long j2) {
        h1.c cVar = this.f6332k;
        long j4 = cVar.a;
        if (j4 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j2 - n0.G0(j4 + cVar.d(this.f6333l).f9344b);
    }

    private ArrayList n() {
        List list = this.f6332k.d(this.f6333l).f9345c;
        ArrayList arrayList = new ArrayList();
        for (int i4 : this.f6324c) {
            arrayList.addAll(((h1.a) list.get(i4)).f9307c);
        }
        return arrayList;
    }

    private long o(b bVar, o1.l lVar, long j2, long j4, long j5) {
        return lVar != null ? lVar.e() : n0.p(bVar.j(j2), j4, j5);
    }

    private b r(int i4) {
        b bVar = this.f6330i[i4];
        h1.b j2 = this.f6323b.j(bVar.f6339b.f9356c);
        if (j2 == null || j2.equals(bVar.f6340c)) {
            return bVar;
        }
        b d3 = bVar.d(j2);
        this.f6330i[i4] = d3;
        return d3;
    }

    @Override // o1.i
    public void a() {
        IOException iOException = this.f6334m;
        if (iOException != null) {
            throw iOException;
        }
        this.a.a();
    }

    @Override // o1.i
    public boolean b(long j2, o1.e eVar, List list) {
        if (this.f6334m != null) {
            return false;
        }
        return this.f6331j.o(j2, eVar, list);
    }

    @Override // o1.i
    public long c(long j2, v2 v2Var) {
        for (b bVar : this.f6330i) {
            if (bVar.f6341d != null) {
                long h4 = bVar.h();
                if (h4 != 0) {
                    long j4 = bVar.j(j2);
                    long k4 = bVar.k(j4);
                    return v2Var.a(j2, k4, (k4 >= j2 || (h4 != -1 && j4 >= (bVar.f() + h4) - 1)) ? k4 : bVar.k(j4 + 1));
                }
            }
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void d(y yVar) {
        this.f6331j = yVar;
    }

    @Override // o1.i
    public void e(o1.e eVar) {
        h b2;
        if (eVar instanceof k) {
            int b5 = this.f6331j.b(((k) eVar).f12962d);
            b bVar = this.f6330i[b5];
            if (bVar.f6341d == null && (b2 = ((o1.f) y0.a.i(bVar.a)).b()) != null) {
                this.f6330i[b5] = bVar.c(new g(b2, bVar.f6339b.f9357d));
            }
        }
        f.c cVar = this.f6329h;
        if (cVar != null) {
            cVar.i(eVar);
        }
    }

    @Override // o1.i
    public boolean f(o1.e eVar, boolean z4, b.c cVar, androidx.media3.exoplayer.upstream.b bVar) {
        b.C0060b d3;
        if (!z4) {
            return false;
        }
        f.c cVar2 = this.f6329h;
        if (cVar2 != null && cVar2.j(eVar)) {
            return true;
        }
        if (!this.f6332k.f9316d && (eVar instanceof o1.l)) {
            IOException iOException = cVar.f7137c;
            if ((iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode == 404) {
                b bVar2 = this.f6330i[this.f6331j.b(eVar.f12962d)];
                long h4 = bVar2.h();
                if (h4 != -1 && h4 != 0) {
                    if (((o1.l) eVar).e() > (bVar2.f() + h4) - 1) {
                        this.f6335n = true;
                        return true;
                    }
                }
            }
        }
        b bVar3 = this.f6330i[this.f6331j.b(eVar.f12962d)];
        h1.b j2 = this.f6323b.j(bVar3.f6339b.f9356c);
        if (j2 != null && !bVar3.f6340c.equals(j2)) {
            return true;
        }
        b.a j4 = j(this.f6331j, bVar3.f6339b.f9356c);
        if ((!j4.a(2) && !j4.a(1)) || (d3 = bVar.d(j4, cVar)) == null || !j4.a(d3.a)) {
            return false;
        }
        int i4 = d3.a;
        if (i4 == 2) {
            y yVar = this.f6331j;
            return yVar.g(yVar.b(eVar.f12962d), d3.f7135b);
        }
        if (i4 != 1) {
            return false;
        }
        this.f6323b.e(bVar3.f6340c, d3.f7135b);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0161  */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    @Override // o1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(androidx.media3.exoplayer.q1 r33, long r34, java.util.List r36, o1.g r37) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.d.g(androidx.media3.exoplayer.q1, long, java.util.List, o1.g):void");
    }

    @Override // androidx.media3.exoplayer.dash.a
    public void h(h1.c cVar, int i4) {
        try {
            this.f6332k = cVar;
            this.f6333l = i4;
            long g4 = cVar.g(i4);
            ArrayList n4 = n();
            for (int i5 = 0; i5 < this.f6330i.length; i5++) {
                j jVar = (j) n4.get(this.f6331j.f(i5));
                b[] bVarArr = this.f6330i;
                bVarArr[i5] = bVarArr[i5].b(g4, jVar);
            }
        } catch (BehindLiveWindowException e4) {
            this.f6334m = e4;
        }
    }

    @Override // o1.i
    public int i(long j2, List list) {
        return (this.f6334m != null || this.f6331j.length() < 2) ? list.size() : this.f6331j.p(j2, list);
    }

    protected o1.e p(b bVar, androidx.media3.datasource.a aVar, androidx.media3.common.a aVar2, int i4, Object obj, i iVar, i iVar2, g.a aVar3) {
        i iVar3 = iVar;
        j jVar = bVar.f6339b;
        if (iVar3 != null) {
            i a3 = iVar3.a(iVar2, bVar.f6340c.a);
            if (a3 != null) {
                iVar3 = a3;
            }
        } else {
            iVar3 = (i) y0.a.e(iVar2);
        }
        return new k(aVar, g1.f.a(jVar, bVar.f6340c.a, iVar3, 0, ImmutableMap.of()), aVar2, i4, obj, bVar.a);
    }

    protected o1.e q(b bVar, androidx.media3.datasource.a aVar, int i4, androidx.media3.common.a aVar2, int i5, Object obj, long j2, int i6, long j4, long j5, g.a aVar3) {
        j jVar = bVar.f6339b;
        long k4 = bVar.k(j2);
        i l4 = bVar.l(j2);
        if (bVar.a == null) {
            return new o1.n(aVar, g1.f.a(jVar, bVar.f6340c.a, l4, bVar.m(j2, j5) ? 0 : 8, ImmutableMap.of()), aVar2, i5, obj, k4, bVar.i(j2), j2, i4, aVar2);
        }
        int i7 = 1;
        int i8 = 1;
        while (i7 < i6) {
            i a3 = l4.a(bVar.l(i7 + j2), bVar.f6340c.a);
            if (a3 == null) {
                break;
            }
            i8++;
            i7++;
            l4 = a3;
        }
        long j6 = (i8 + j2) - 1;
        long i9 = bVar.i(j6);
        long j7 = bVar.f6342e;
        if (j7 == -9223372036854775807L || j7 > i9) {
            j7 = -9223372036854775807L;
        }
        b1.h a5 = g1.f.a(jVar, bVar.f6340c.a, l4, bVar.m(j6, j5) ? 0 : 8, ImmutableMap.of());
        long j8 = -jVar.f9357d;
        if (u.n(aVar2.f5726n)) {
            j8 += k4;
        }
        return new o1.j(aVar, a5, aVar2, i5, obj, k4, i9, j4, j7, j2, i8, j8, bVar.a);
    }

    @Override // o1.i
    public void release() {
        for (b bVar : this.f6330i) {
            o1.f fVar = bVar.a;
            if (fVar != null) {
                fVar.release();
            }
        }
    }
}
