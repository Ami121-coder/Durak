package n2;

import java.util.Arrays;
import n2.i;
import v1.a0;
import v1.b0;
import v1.m0;
import v1.s;
import v1.y;
import v1.z;
import y0.n0;

/* loaded from: classes.dex */
final class b extends i {

    /* renamed from: n, reason: collision with root package name */
    private b0 f12864n;

    /* renamed from: o, reason: collision with root package name */
    private a f12865o;

    /* loaded from: classes.dex */
    private static final class a implements g {
        private b0 a;

        /* renamed from: b, reason: collision with root package name */
        private b0.a f12866b;

        /* renamed from: c, reason: collision with root package name */
        private long f12867c = -1;

        /* renamed from: d, reason: collision with root package name */
        private long f12868d = -1;

        public a(b0 b0Var, b0.a aVar) {
            this.a = b0Var;
            this.f12866b = aVar;
        }

        @Override // n2.g
        public long a(s sVar) {
            long j2 = this.f12868d;
            if (j2 < 0) {
                return -1L;
            }
            long j4 = -(j2 + 2);
            this.f12868d = -1L;
            return j4;
        }

        @Override // n2.g
        public m0 b() {
            y0.a.g(this.f12867c != -1);
            return new a0(this.a, this.f12867c);
        }

        @Override // n2.g
        public void c(long j2) {
            long[] jArr = this.f12866b.a;
            this.f12868d = jArr[n0.g(jArr, j2, true, true)];
        }

        public void d(long j2) {
            this.f12867c = j2;
        }
    }

    b() {
    }

    private int n(y0.b0 b0Var) {
        int i4 = (b0Var.e()[2] & 255) >> 4;
        if (i4 == 6 || i4 == 7) {
            b0Var.V(4);
            b0Var.O();
        }
        int j2 = y.j(b0Var, i4);
        b0Var.U(0);
        return j2;
    }

    private static boolean o(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean p(y0.b0 b0Var) {
        return b0Var.a() >= 5 && b0Var.H() == 127 && b0Var.J() == 1179402563;
    }

    @Override // n2.i
    protected long f(y0.b0 b0Var) {
        if (o(b0Var.e())) {
            return n(b0Var);
        }
        return -1L;
    }

    @Override // n2.i
    protected boolean i(y0.b0 b0Var, long j2, i.b bVar) {
        byte[] e4 = b0Var.e();
        b0 b0Var2 = this.f12864n;
        if (b0Var2 == null) {
            b0 b0Var3 = new b0(e4, 17);
            this.f12864n = b0Var3;
            bVar.a = b0Var3.g(Arrays.copyOfRange(e4, 9, b0Var.g()), null);
            return true;
        }
        if ((e4[0] & Byte.MAX_VALUE) == 3) {
            b0.a g4 = z.g(b0Var);
            b0 b2 = b0Var2.b(g4);
            this.f12864n = b2;
            this.f12865o = new a(b2, g4);
            return true;
        }
        if (!o(e4)) {
            return true;
        }
        a aVar = this.f12865o;
        if (aVar != null) {
            aVar.d(j2);
            bVar.f12898b = this.f12865o;
        }
        y0.a.e(bVar.a);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n2.i
    public void l(boolean z4) {
        super.l(z4);
        if (z4) {
            this.f12864n = null;
            this.f12865o = null;
        }
    }
}
