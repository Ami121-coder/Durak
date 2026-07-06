package n2;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import n2.i;
import v1.v0;
import y0.b0;

/* loaded from: classes.dex */
final class j extends i {

    /* renamed from: n, reason: collision with root package name */
    private a f12899n;

    /* renamed from: o, reason: collision with root package name */
    private int f12900o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f12901p;

    /* renamed from: q, reason: collision with root package name */
    private v0.c f12902q;

    /* renamed from: r, reason: collision with root package name */
    private v0.a f12903r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {
        public final v0.c a;

        /* renamed from: b, reason: collision with root package name */
        public final v0.a f12904b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f12905c;

        /* renamed from: d, reason: collision with root package name */
        public final v0.b[] f12906d;

        /* renamed from: e, reason: collision with root package name */
        public final int f12907e;

        public a(v0.c cVar, v0.a aVar, byte[] bArr, v0.b[] bVarArr, int i4) {
            this.a = cVar;
            this.f12904b = aVar;
            this.f12905c = bArr;
            this.f12906d = bVarArr;
            this.f12907e = i4;
        }
    }

    j() {
    }

    static void n(b0 b0Var, long j2) {
        if (b0Var.b() < b0Var.g() + 4) {
            b0Var.R(Arrays.copyOf(b0Var.e(), b0Var.g() + 4));
        } else {
            b0Var.T(b0Var.g() + 4);
        }
        byte[] e4 = b0Var.e();
        e4[b0Var.g() - 4] = (byte) (j2 & 255);
        e4[b0Var.g() - 3] = (byte) ((j2 >>> 8) & 255);
        e4[b0Var.g() - 2] = (byte) ((j2 >>> 16) & 255);
        e4[b0Var.g() - 1] = (byte) ((j2 >>> 24) & 255);
    }

    private static int o(byte b2, a aVar) {
        return !aVar.f12906d[p(b2, aVar.f12907e, 1)].a ? aVar.a.f14283g : aVar.a.f14284h;
    }

    static int p(byte b2, int i4, int i5) {
        return (b2 >> i5) & (255 >>> (8 - i4));
    }

    public static boolean r(b0 b0Var) {
        try {
            return v0.o(1, b0Var, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n2.i
    public void e(long j2) {
        super.e(j2);
        this.f12901p = j2 != 0;
        v0.c cVar = this.f12902q;
        this.f12900o = cVar != null ? cVar.f14283g : 0;
    }

    @Override // n2.i
    protected long f(b0 b0Var) {
        if ((b0Var.e()[0] & 1) == 1) {
            return -1L;
        }
        int o2 = o(b0Var.e()[0], (a) y0.a.i(this.f12899n));
        long j2 = this.f12901p ? (this.f12900o + o2) / 4 : 0;
        n(b0Var, j2);
        this.f12901p = true;
        this.f12900o = o2;
        return j2;
    }

    @Override // n2.i
    protected boolean i(b0 b0Var, long j2, i.b bVar) {
        if (this.f12899n != null) {
            y0.a.e(bVar.a);
            return false;
        }
        a q4 = q(b0Var);
        this.f12899n = q4;
        if (q4 == null) {
            return true;
        }
        v0.c cVar = q4.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f14286j);
        arrayList.add(q4.f12905c);
        bVar.a = new a.b().o0("audio/vorbis").M(cVar.f14281e).j0(cVar.f14280d).N(cVar.f14278b).p0(cVar.f14279c).b0(arrayList).h0(v0.d(ImmutableList.copyOf(q4.f12904b.f14273b))).K();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n2.i
    public void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f12899n = null;
            this.f12902q = null;
            this.f12903r = null;
        }
        this.f12900o = 0;
        this.f12901p = false;
    }

    a q(b0 b0Var) {
        v0.c cVar = this.f12902q;
        if (cVar == null) {
            this.f12902q = v0.l(b0Var);
            return null;
        }
        v0.a aVar = this.f12903r;
        if (aVar == null) {
            this.f12903r = v0.j(b0Var);
            return null;
        }
        byte[] bArr = new byte[b0Var.g()];
        System.arraycopy(b0Var.e(), 0, bArr, 0, b0Var.g());
        return new a(cVar, aVar, bArr, v0.m(b0Var, cVar.f14278b), v0.b(r4.length - 1));
    }
}
