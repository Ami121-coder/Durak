package androidx.media3.exoplayer.source;

import androidx.media3.common.a;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.v2;
import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* loaded from: classes.dex */
final class u implements q, q.a {

    /* renamed from: b, reason: collision with root package name */
    private final q[] f7065b;

    /* renamed from: d, reason: collision with root package name */
    private final n1.e f7067d;

    /* renamed from: g, reason: collision with root package name */
    private q.a f7070g;

    /* renamed from: h, reason: collision with root package name */
    private n1.y f7071h;

    /* renamed from: j, reason: collision with root package name */
    private f0 f7073j;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f7068e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f7069f = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f7066c = new IdentityHashMap();

    /* renamed from: i, reason: collision with root package name */
    private q[] f7072i = new q[0];

    /* loaded from: classes.dex */
    private static final class a implements q1.y {
        private final q1.y a;

        /* renamed from: b, reason: collision with root package name */
        private final v0.c0 f7074b;

        public a(q1.y yVar, v0.c0 c0Var) {
            this.a = yVar;
            this.f7074b = c0Var;
        }

        @Override // q1.y
        public boolean a(int i4, long j2) {
            return this.a.a(i4, j2);
        }

        @Override // q1.b0
        public int b(androidx.media3.common.a aVar) {
            return this.a.k(this.f7074b.b(aVar));
        }

        @Override // q1.y
        public int c() {
            return this.a.c();
        }

        @Override // q1.y
        public void d(long j2, long j4, long j5, List list, o1.m[] mVarArr) {
            this.a.d(j2, j4, j5, list, mVarArr);
        }

        @Override // q1.y
        public void disable() {
            this.a.disable();
        }

        @Override // q1.b0
        public androidx.media3.common.a e(int i4) {
            return this.f7074b.a(this.a.f(i4));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.f7074b.equals(aVar.f7074b);
        }

        @Override // q1.b0
        public int f(int i4) {
            return this.a.f(i4);
        }

        @Override // q1.y
        public boolean g(int i4, long j2) {
            return this.a.g(i4, j2);
        }

        @Override // q1.y
        public void h(float f4) {
            this.a.h(f4);
        }

        public int hashCode() {
            return ((527 + this.f7074b.hashCode()) * 31) + this.a.hashCode();
        }

        @Override // q1.y
        public Object i() {
            return this.a.i();
        }

        @Override // q1.y
        public void j() {
            this.a.j();
        }

        @Override // q1.b0
        public int k(int i4) {
            return this.a.k(i4);
        }

        @Override // q1.b0
        public v0.c0 l() {
            return this.f7074b;
        }

        @Override // q1.b0
        public int length() {
            return this.a.length();
        }

        @Override // q1.y
        public void m(boolean z4) {
            this.a.m(z4);
        }

        @Override // q1.y
        public void n() {
            this.a.n();
        }

        @Override // q1.y
        public boolean o(long j2, o1.e eVar, List list) {
            return this.a.o(j2, eVar, list);
        }

        @Override // q1.y
        public int p(long j2, List list) {
            return this.a.p(j2, list);
        }

        @Override // q1.y
        public int q() {
            return this.a.q();
        }

        @Override // q1.y
        public androidx.media3.common.a r() {
            return this.f7074b.a(this.a.q());
        }

        @Override // q1.y
        public int s() {
            return this.a.s();
        }

        @Override // q1.y
        public void t() {
            this.a.t();
        }
    }

    public u(n1.e eVar, long[] jArr, q... qVarArr) {
        this.f7067d = eVar;
        this.f7065b = qVarArr;
        this.f7073j = eVar.b();
        for (int i4 = 0; i4 < qVarArr.length; i4++) {
            long j2 = jArr[i4];
            if (j2 != 0) {
                this.f7065b[i4] = new j0(qVarArr[i4], j2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List h(q qVar) {
        return qVar.getTrackGroups().c();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        if (this.f7068e.isEmpty()) {
            return this.f7073j.b(q1Var);
        }
        int size = this.f7068e.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((q) this.f7068e.get(i4)).b(q1Var);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        q[] qVarArr = this.f7072i;
        return (qVarArr.length > 0 ? qVarArr[0] : this.f7065b[0]).c(j2, v2Var);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void d(q qVar) {
        this.f7068e.remove(qVar);
        if (!this.f7068e.isEmpty()) {
            return;
        }
        int i4 = 0;
        for (q qVar2 : this.f7065b) {
            i4 += qVar2.getTrackGroups().a;
        }
        v0.c0[] c0VarArr = new v0.c0[i4];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            q[] qVarArr = this.f7065b;
            if (i5 >= qVarArr.length) {
                this.f7071h = new n1.y(c0VarArr);
                ((q.a) y0.a.e(this.f7070g)).d(this);
                return;
            }
            n1.y trackGroups = qVarArr[i5].getTrackGroups();
            int i7 = trackGroups.a;
            int i8 = 0;
            while (i8 < i7) {
                v0.c0 b2 = trackGroups.b(i8);
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[b2.a];
                for (int i9 = 0; i9 < b2.a; i9++) {
                    androidx.media3.common.a a3 = b2.a(i9);
                    a.b a5 = a3.a();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i5);
                    sb.append(":");
                    String str = a3.a;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    aVarArr[i9] = a5.a0(sb.toString()).K();
                }
                v0.c0 c0Var = new v0.c0(i5 + ":" + b2.f13843b, aVarArr);
                this.f7069f.put(c0Var, b2);
                c0VarArr[i6] = c0Var;
                i8++;
                i6++;
            }
            i5++;
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        for (q qVar : this.f7072i) {
            qVar.discardBuffer(j2, z4);
        }
    }

    public q f(int i4) {
        q qVar = this.f7065b[i4];
        return qVar instanceof j0 ? ((j0) qVar).a() : qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        n1.t tVar;
        int[] iArr = new int[yVarArr.length];
        int[] iArr2 = new int[yVarArr.length];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            tVar = null;
            if (i5 >= yVarArr.length) {
                break;
            }
            n1.t tVar2 = tVarArr[i5];
            Integer num = tVar2 != null ? (Integer) this.f7066c.get(tVar2) : null;
            iArr[i5] = num == null ? -1 : num.intValue();
            q1.y yVar = yVarArr[i5];
            if (yVar != null) {
                String str = yVar.l().f13843b;
                iArr2[i5] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i5] = -1;
            }
            i5++;
        }
        this.f7066c.clear();
        int length = yVarArr.length;
        n1.t[] tVarArr2 = new n1.t[length];
        n1.t[] tVarArr3 = new n1.t[yVarArr.length];
        q1.y[] yVarArr2 = new q1.y[yVarArr.length];
        ArrayList arrayList = new ArrayList(this.f7065b.length);
        long j4 = j2;
        int i6 = 0;
        q1.y[] yVarArr3 = yVarArr2;
        while (i6 < this.f7065b.length) {
            for (int i7 = i4; i7 < yVarArr.length; i7++) {
                tVarArr3[i7] = iArr[i7] == i6 ? tVarArr[i7] : tVar;
                if (iArr2[i7] == i6) {
                    q1.y yVar2 = (q1.y) y0.a.e(yVarArr[i7]);
                    yVarArr3[i7] = new a(yVar2, (v0.c0) y0.a.e((v0.c0) this.f7069f.get(yVar2.l())));
                } else {
                    yVarArr3[i7] = tVar;
                }
            }
            int i8 = i6;
            ArrayList arrayList2 = arrayList;
            q1.y[] yVarArr4 = yVarArr3;
            long g4 = this.f7065b[i6].g(yVarArr3, zArr, tVarArr3, zArr2, j4);
            if (i8 == 0) {
                j4 = g4;
            } else if (g4 != j4) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z4 = false;
            for (int i9 = 0; i9 < yVarArr.length; i9++) {
                if (iArr2[i9] == i8) {
                    n1.t tVar3 = (n1.t) y0.a.e(tVarArr3[i9]);
                    tVarArr2[i9] = tVarArr3[i9];
                    this.f7066c.put(tVar3, Integer.valueOf(i8));
                    z4 = true;
                } else if (iArr[i9] == i8) {
                    y0.a.g(tVarArr3[i9] == null);
                }
            }
            if (z4) {
                arrayList2.add(this.f7065b[i8]);
            }
            i6 = i8 + 1;
            arrayList = arrayList2;
            yVarArr3 = yVarArr4;
            i4 = 0;
            tVar = null;
        }
        int i10 = i4;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(tVarArr2, i10, tVarArr, i10, length);
        this.f7072i = (q[]) arrayList3.toArray(new q[i10]);
        this.f7073j = this.f7067d.a(arrayList3, Lists.transform(arrayList3, new Function() { // from class: androidx.media3.exoplayer.source.t
            public final Object apply(Object obj) {
                List h4;
                h4 = u.h((q) obj);
                return h4;
            }
        }));
        return j4;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        return this.f7073j.getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return this.f7073j.getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        return (n1.y) y0.a.e(this.f7071h);
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void e(q qVar) {
        ((q.a) y0.a.e(this.f7070g)).e(this);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f7073j.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f7070g = aVar;
        Collections.addAll(this.f7068e, this.f7065b);
        for (q qVar : this.f7065b) {
            qVar.j(this, j2);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        for (q qVar : this.f7065b) {
            qVar.maybeThrowPrepareError();
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        long j2 = -9223372036854775807L;
        for (q qVar : this.f7072i) {
            long readDiscontinuity = qVar.readDiscontinuity();
            if (readDiscontinuity != -9223372036854775807L) {
                if (j2 == -9223372036854775807L) {
                    for (q qVar2 : this.f7072i) {
                        if (qVar2 == qVar) {
                            break;
                        }
                        if (qVar2.seekToUs(readDiscontinuity) != readDiscontinuity) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j2 = readDiscontinuity;
                } else if (readDiscontinuity != j2) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j2 != -9223372036854775807L && qVar.seekToUs(j2) != j2) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        this.f7073j.reevaluateBuffer(j2);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        long seekToUs = this.f7072i[0].seekToUs(j2);
        int i4 = 1;
        while (true) {
            q[] qVarArr = this.f7072i;
            if (i4 >= qVarArr.length) {
                return seekToUs;
            }
            if (qVarArr[i4].seekToUs(seekToUs) != seekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i4++;
        }
    }
}
