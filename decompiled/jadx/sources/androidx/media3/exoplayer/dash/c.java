package androidx.media3.exoplayer.dash;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.a;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.f;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.drm.i;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.f0;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.s;
import androidx.media3.exoplayer.v2;
import b1.n;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.primitives.Ints;
import e1.s3;
import h1.g;
import h1.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n1.t;
import n1.y;
import o1.h;
import r1.l;
import v0.c0;
import y0.n0;

/* loaded from: classes.dex */
final class c implements q, f0.a, h.b {

    /* renamed from: b, reason: collision with root package name */
    final int f6292b;

    /* renamed from: c, reason: collision with root package name */
    private final a.InterfaceC0056a f6293c;

    /* renamed from: d, reason: collision with root package name */
    private final n f6294d;

    /* renamed from: e, reason: collision with root package name */
    private final i f6295e;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6296f;

    /* renamed from: g, reason: collision with root package name */
    private final g1.b f6297g;

    /* renamed from: h, reason: collision with root package name */
    private final long f6298h;

    /* renamed from: i, reason: collision with root package name */
    private final l f6299i;

    /* renamed from: j, reason: collision with root package name */
    private final r1.b f6300j;

    /* renamed from: k, reason: collision with root package name */
    private final y f6301k;

    /* renamed from: l, reason: collision with root package name */
    private final a[] f6302l;

    /* renamed from: m, reason: collision with root package name */
    private final n1.e f6303m;

    /* renamed from: n, reason: collision with root package name */
    private final f f6304n;

    /* renamed from: p, reason: collision with root package name */
    private final s.a f6306p;

    /* renamed from: q, reason: collision with root package name */
    private final h.a f6307q;

    /* renamed from: r, reason: collision with root package name */
    private final s3 f6308r;

    /* renamed from: s, reason: collision with root package name */
    private q.a f6309s;

    /* renamed from: v, reason: collision with root package name */
    private f0 f6312v;

    /* renamed from: w, reason: collision with root package name */
    private h1.c f6313w;

    /* renamed from: x, reason: collision with root package name */
    private int f6314x;

    /* renamed from: y, reason: collision with root package name */
    private List f6315y;

    /* renamed from: z, reason: collision with root package name */
    private static final Pattern f6291z = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern A = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: t, reason: collision with root package name */
    private o1.h[] f6310t = x(0);

    /* renamed from: u, reason: collision with root package name */
    private e[] f6311u = new e[0];

    /* renamed from: o, reason: collision with root package name */
    private final IdentityHashMap f6305o = new IdentityHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final int[] a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6316b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6317c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6318d;

        /* renamed from: e, reason: collision with root package name */
        public final int f6319e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6320f;

        /* renamed from: g, reason: collision with root package name */
        public final int f6321g;

        /* renamed from: h, reason: collision with root package name */
        public final ImmutableList f6322h;

        private a(int i4, int i5, int[] iArr, int i6, int i7, int i8, int i9, ImmutableList immutableList) {
            this.f6316b = i4;
            this.a = iArr;
            this.f6317c = i5;
            this.f6319e = i6;
            this.f6320f = i7;
            this.f6321g = i8;
            this.f6318d = i9;
            this.f6322h = immutableList;
        }

        public static a a(int[] iArr, int i4, ImmutableList immutableList) {
            return new a(3, 1, iArr, i4, -1, -1, -1, immutableList);
        }

        public static a b(int[] iArr, int i4) {
            return new a(5, 1, iArr, i4, -1, -1, -1, ImmutableList.of());
        }

        public static a c(int i4) {
            return new a(5, 2, new int[0], -1, -1, -1, i4, ImmutableList.of());
        }

        public static a d(int i4, int[] iArr, int i5, int i6, int i7) {
            return new a(i4, 0, iArr, i5, i6, i7, -1, ImmutableList.of());
        }
    }

    public c(int i4, h1.c cVar, g1.b bVar, int i5, a.InterfaceC0056a interfaceC0056a, n nVar, r1.f fVar, i iVar, h.a aVar, androidx.media3.exoplayer.upstream.b bVar2, s.a aVar2, long j2, l lVar, r1.b bVar3, n1.e eVar, f.b bVar4, s3 s3Var) {
        this.f6292b = i4;
        this.f6313w = cVar;
        this.f6297g = bVar;
        this.f6314x = i5;
        this.f6293c = interfaceC0056a;
        this.f6294d = nVar;
        this.f6295e = iVar;
        this.f6307q = aVar;
        this.f6296f = bVar2;
        this.f6306p = aVar2;
        this.f6298h = j2;
        this.f6299i = lVar;
        this.f6300j = bVar3;
        this.f6303m = eVar;
        this.f6308r = s3Var;
        this.f6304n = new f(cVar, bVar4, bVar3);
        this.f6312v = eVar.b();
        g d3 = cVar.d(i5);
        List list = d3.f9346d;
        this.f6315y = list;
        Pair l4 = l(iVar, interfaceC0056a, d3.f9345c, list);
        this.f6301k = (y) l4.first;
        this.f6302l = (a[]) l4.second;
    }

    private void B(q1.y[] yVarArr, boolean[] zArr, t[] tVarArr) {
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            if (yVarArr[i4] == null || !zArr[i4]) {
                t tVar = tVarArr[i4];
                if (tVar instanceof o1.h) {
                    ((o1.h) tVar).F(this);
                } else if (tVar instanceof h.a) {
                    ((h.a) tVar).c();
                }
                tVarArr[i4] = null;
            }
        }
    }

    private void C(q1.y[] yVarArr, t[] tVarArr, int[] iArr) {
        boolean z4;
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            t tVar = tVarArr[i4];
            if ((tVar instanceof n1.h) || (tVar instanceof h.a)) {
                int r4 = r(i4, iArr);
                if (r4 == -1) {
                    z4 = tVarArr[i4] instanceof n1.h;
                } else {
                    t tVar2 = tVarArr[i4];
                    z4 = (tVar2 instanceof h.a) && ((h.a) tVar2).f12992b == tVarArr[r4];
                }
                if (!z4) {
                    t tVar3 = tVarArr[i4];
                    if (tVar3 instanceof h.a) {
                        ((h.a) tVar3).c();
                    }
                    tVarArr[i4] = null;
                }
            }
        }
    }

    private void D(q1.y[] yVarArr, t[] tVarArr, boolean[] zArr, long j2, int[] iArr) {
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            q1.y yVar = yVarArr[i4];
            if (yVar != null) {
                t tVar = tVarArr[i4];
                if (tVar == null) {
                    zArr[i4] = true;
                    a aVar = this.f6302l[iArr[i4]];
                    int i5 = aVar.f6317c;
                    if (i5 == 0) {
                        tVarArr[i4] = k(aVar, yVar, j2);
                    } else if (i5 == 2) {
                        tVarArr[i4] = new e((h1.f) this.f6315y.get(aVar.f6318d), yVar.l().a(0), this.f6313w.f9316d);
                    }
                } else if (tVar instanceof o1.h) {
                    ((androidx.media3.exoplayer.dash.a) ((o1.h) tVar).u()).d(yVar);
                }
            }
        }
        for (int i6 = 0; i6 < yVarArr.length; i6++) {
            if (tVarArr[i6] == null && yVarArr[i6] != null) {
                a aVar2 = this.f6302l[iArr[i6]];
                if (aVar2.f6317c == 1) {
                    int r4 = r(i6, iArr);
                    if (r4 == -1) {
                        tVarArr[i6] = new n1.h();
                    } else {
                        tVarArr[i6] = ((o1.h) tVarArr[r4]).I(j2, aVar2.f6316b);
                    }
                }
            }
        }
    }

    private static void h(List list, c0[] c0VarArr, a[] aVarArr, int i4) {
        int i5 = 0;
        while (i5 < list.size()) {
            h1.f fVar = (h1.f) list.get(i5);
            c0VarArr[i4] = new c0(fVar.a() + ":" + i5, new a.b().a0(fVar.a()).o0("application/x-emsg").K());
            aVarArr[i4] = a.c(i5);
            i5++;
            i4++;
        }
    }

    private static int i(i iVar, a.InterfaceC0056a interfaceC0056a, List list, int[][] iArr, int i4, boolean[] zArr, androidx.media3.common.a[][] aVarArr, c0[] c0VarArr, a[] aVarArr2) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i4) {
            int[] iArr2 = iArr[i10];
            ArrayList arrayList = new ArrayList();
            int length = iArr2.length;
            for (int i12 = i9; i12 < length; i12++) {
                arrayList.addAll(((h1.a) list.get(iArr2[i12])).f9307c);
            }
            int size = arrayList.size();
            androidx.media3.common.a[] aVarArr3 = new androidx.media3.common.a[size];
            for (int i13 = i9; i13 < size; i13++) {
                androidx.media3.common.a aVar = ((j) arrayList.get(i13)).f9355b;
                aVarArr3[i13] = aVar.a().R(iVar.c(aVar)).K();
            }
            h1.a aVar2 = (h1.a) list.get(iArr2[i9]);
            long j2 = aVar2.a;
            String l4 = j2 != -1 ? Long.toString(j2) : "unset:" + i10;
            int i14 = i11 + 1;
            if (zArr[i10]) {
                i5 = i11 + 2;
            } else {
                i5 = i14;
                i14 = -1;
            }
            if (aVarArr[i10].length != 0) {
                i6 = i5 + 1;
            } else {
                i6 = i5;
                i5 = -1;
            }
            w(interfaceC0056a, aVarArr3);
            c0VarArr[i11] = new c0(l4, aVarArr3);
            aVarArr2[i11] = a.d(aVar2.f9306b, iArr2, i11, i14, i5);
            if (i14 != -1) {
                String str = l4 + ":emsg";
                i7 = 0;
                c0VarArr[i14] = new c0(str, new a.b().a0(str).o0("application/x-emsg").K());
                aVarArr2[i14] = a.b(iArr2, i11);
                i8 = -1;
            } else {
                i7 = 0;
                i8 = -1;
            }
            if (i5 != i8) {
                aVarArr2[i5] = a.a(iArr2, i11, ImmutableList.copyOf(aVarArr[i10]));
                w(interfaceC0056a, aVarArr[i10]);
                c0VarArr[i5] = new c0(l4 + ":cc", aVarArr[i10]);
            }
            i10++;
            i11 = i6;
            i9 = i7;
        }
        return i11;
    }

    private o1.h k(a aVar, q1.y yVar, long j2) {
        int i4;
        c0 c0Var;
        int i5;
        int i6 = aVar.f6320f;
        boolean z4 = i6 != -1;
        f.c cVar = null;
        if (z4) {
            c0Var = this.f6301k.b(i6);
            i4 = 1;
        } else {
            i4 = 0;
            c0Var = null;
        }
        int i7 = aVar.f6321g;
        ImmutableList of = i7 != -1 ? this.f6302l[i7].f6322h : ImmutableList.of();
        int size = i4 + of.size();
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[size];
        int[] iArr = new int[size];
        if (z4) {
            aVarArr[0] = c0Var.a(0);
            iArr[0] = 5;
            i5 = 1;
        } else {
            i5 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < of.size(); i8++) {
            androidx.media3.common.a aVar2 = (androidx.media3.common.a) of.get(i8);
            aVarArr[i5] = aVar2;
            iArr[i5] = 3;
            arrayList.add(aVar2);
            i5++;
        }
        if (this.f6313w.f9316d && z4) {
            cVar = this.f6304n.k();
        }
        f.c cVar2 = cVar;
        o1.h hVar = new o1.h(aVar.f6316b, iArr, aVarArr, this.f6293c.d(this.f6299i, this.f6313w, this.f6297g, this.f6314x, aVar.a, yVar, aVar.f6316b, this.f6298h, z4, arrayList, cVar2, this.f6294d, this.f6308r, null), this, this.f6300j, j2, this.f6295e, this.f6307q, this.f6296f, this.f6306p);
        synchronized (this) {
            this.f6305o.put(hVar, cVar2);
        }
        return hVar;
    }

    private static Pair l(i iVar, a.InterfaceC0056a interfaceC0056a, List list, List list2) {
        int[][] q4 = q(list);
        int length = q4.length;
        boolean[] zArr = new boolean[length];
        androidx.media3.common.a[][] aVarArr = new androidx.media3.common.a[length];
        int u2 = u(length, list, q4, zArr, aVarArr) + length + list2.size();
        c0[] c0VarArr = new c0[u2];
        a[] aVarArr2 = new a[u2];
        h(list2, c0VarArr, aVarArr2, i(iVar, interfaceC0056a, list, q4, length, zArr, aVarArr, c0VarArr, aVarArr2));
        return Pair.create(new y(c0VarArr), aVarArr2);
    }

    private static h1.e m(List list) {
        return n(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static h1.e n(List list, String str) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            h1.e eVar = (h1.e) list.get(i4);
            if (str.equals(eVar.a)) {
                return eVar;
            }
        }
        return null;
    }

    private static h1.e o(List list) {
        return n(list, "http://dashif.org/guidelines/trickmode");
    }

    private static androidx.media3.common.a[] p(List list, int[] iArr) {
        for (int i4 : iArr) {
            h1.a aVar = (h1.a) list.get(i4);
            List list2 = ((h1.a) list.get(i4)).f9308d;
            for (int i5 = 0; i5 < list2.size(); i5++) {
                h1.e eVar = (h1.e) list2.get(i5);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.a)) {
                    return z(eVar, f6291z, new a.b().o0("application/cea-608").a0(aVar.a + ":cea608").K());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.a)) {
                    return z(eVar, A, new a.b().o0("application/cea-708").a0(aVar.a + ":cea708").K());
                }
            }
        }
        return new androidx.media3.common.a[0];
    }

    private static int[][] q(List list) {
        h1.e m4;
        Integer num;
        int size = list.size();
        HashMap newHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i4 = 0; i4 < size; i4++) {
            newHashMapWithExpectedSize.put(Long.valueOf(((h1.a) list.get(i4)).a), Integer.valueOf(i4));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i4));
            arrayList.add(arrayList2);
            sparseArray.put(i4, arrayList2);
        }
        for (int i5 = 0; i5 < size; i5++) {
            h1.a aVar = (h1.a) list.get(i5);
            h1.e o2 = o(aVar.f9309e);
            if (o2 == null) {
                o2 = o(aVar.f9310f);
            }
            int intValue = (o2 == null || (num = (Integer) newHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(o2.f9338b)))) == null) ? i5 : num.intValue();
            if (intValue == i5 && (m4 = m(aVar.f9310f)) != null) {
                for (String str : n0.Z0(m4.f9338b, ",")) {
                    Integer num2 = (Integer) newHashMapWithExpectedSize.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i5) {
                List list2 = (List) sparseArray.get(i5);
                List list3 = (List) sparseArray.get(intValue);
                list3.addAll(list2);
                sparseArray.put(i5, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            int[] array = Ints.toArray((Collection) arrayList.get(i6));
            iArr[i6] = array;
            Arrays.sort(array);
        }
        return iArr;
    }

    private int r(int i4, int[] iArr) {
        int i5 = iArr[i4];
        if (i5 == -1) {
            return -1;
        }
        int i6 = this.f6302l[i5].f6319e;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            int i8 = iArr[i7];
            if (i8 == i6 && this.f6302l[i8].f6317c == 0) {
                return i7;
            }
        }
        return -1;
    }

    private int[] s(q1.y[] yVarArr) {
        int[] iArr = new int[yVarArr.length];
        for (int i4 = 0; i4 < yVarArr.length; i4++) {
            q1.y yVar = yVarArr[i4];
            if (yVar != null) {
                iArr[i4] = this.f6301k.d(yVar.l());
            } else {
                iArr[i4] = -1;
            }
        }
        return iArr;
    }

    private static boolean t(List list, int[] iArr) {
        for (int i4 : iArr) {
            List list2 = ((h1.a) list.get(i4)).f9307c;
            for (int i5 = 0; i5 < list2.size(); i5++) {
                if (!((j) list2.get(i5)).f9358e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int u(int i4, List list, int[][] iArr, boolean[] zArr, androidx.media3.common.a[][] aVarArr) {
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            if (t(list, iArr[i6])) {
                zArr[i6] = true;
                i5++;
            }
            androidx.media3.common.a[] p4 = p(list, iArr[i6]);
            aVarArr[i6] = p4;
            if (p4.length != 0) {
                i5++;
            }
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List v(o1.h hVar) {
        return ImmutableList.of(Integer.valueOf(hVar.f12969b));
    }

    private static void w(a.InterfaceC0056a interfaceC0056a, androidx.media3.common.a[] aVarArr) {
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            aVarArr[i4] = interfaceC0056a.c(aVarArr[i4]);
        }
    }

    private static o1.h[] x(int i4) {
        return new o1.h[i4];
    }

    private static androidx.media3.common.a[] z(h1.e eVar, Pattern pattern, androidx.media3.common.a aVar) {
        String str = eVar.f9338b;
        if (str == null) {
            return new androidx.media3.common.a[]{aVar};
        }
        String[] Z0 = n0.Z0(str, ";");
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[Z0.length];
        for (int i4 = 0; i4 < Z0.length; i4++) {
            Matcher matcher = pattern.matcher(Z0[i4]);
            if (!matcher.matches()) {
                return new androidx.media3.common.a[]{aVar};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            aVarArr[i4] = aVar.a().a0(aVar.a + ":" + parseInt).L(parseInt).e0(matcher.group(2)).K();
        }
        return aVarArr;
    }

    public void A() {
        this.f6304n.o();
        for (o1.h hVar : this.f6310t) {
            hVar.F(this);
        }
        this.f6309s = null;
    }

    public void E(h1.c cVar, int i4) {
        this.f6313w = cVar;
        this.f6314x = i4;
        this.f6304n.q(cVar);
        o1.h[] hVarArr = this.f6310t;
        if (hVarArr != null) {
            for (o1.h hVar : hVarArr) {
                ((androidx.media3.exoplayer.dash.a) hVar.u()).h(cVar, i4);
            }
            this.f6309s.e(this);
        }
        this.f6315y = cVar.d(i4).f9346d;
        for (e eVar : this.f6311u) {
            Iterator it = this.f6315y.iterator();
            while (true) {
                if (it.hasNext()) {
                    h1.f fVar = (h1.f) it.next();
                    if (fVar.a().equals(eVar.b())) {
                        eVar.f(fVar, cVar.f9316d && i4 == cVar.e() - 1);
                    }
                }
            }
        }
    }

    @Override // o1.h.b
    public synchronized void a(o1.h hVar) {
        f.c cVar = (f.c) this.f6305o.remove(hVar);
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        return this.f6312v.b(q1Var);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        for (o1.h hVar : this.f6310t) {
            if (hVar.f12969b == 2) {
                return hVar.c(j2, v2Var);
            }
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        for (o1.h hVar : this.f6310t) {
            hVar.discardBuffer(j2, z4);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, t[] tVarArr, boolean[] zArr2, long j2) {
        int[] s4 = s(yVarArr);
        B(yVarArr, zArr, tVarArr);
        C(yVarArr, tVarArr, s4);
        D(yVarArr, tVarArr, zArr2, j2, s4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (t tVar : tVarArr) {
            if (tVar instanceof o1.h) {
                arrayList.add((o1.h) tVar);
            } else if (tVar instanceof e) {
                arrayList2.add((e) tVar);
            }
        }
        o1.h[] x4 = x(arrayList.size());
        this.f6310t = x4;
        arrayList.toArray(x4);
        e[] eVarArr = new e[arrayList2.size()];
        this.f6311u = eVarArr;
        arrayList2.toArray(eVarArr);
        this.f6312v = this.f6303m.a(arrayList, Lists.transform(arrayList, new Function() { // from class: androidx.media3.exoplayer.dash.b
            public final Object apply(Object obj) {
                List v4;
                v4 = c.v((o1.h) obj);
                return v4;
            }
        }));
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        return this.f6312v.getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return this.f6312v.getNextLoadPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q
    public y getTrackGroups() {
        return this.f6301k;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f6312v.isLoading();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f6309s = aVar;
        aVar.d(this);
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        this.f6299i.a();
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
        this.f6312v.reevaluateBuffer(j2);
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        for (o1.h hVar : this.f6310t) {
            hVar.H(j2);
        }
        for (e eVar : this.f6311u) {
            eVar.c(j2);
        }
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.f0.a
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(o1.h hVar) {
        this.f6309s.e(this);
    }
}
