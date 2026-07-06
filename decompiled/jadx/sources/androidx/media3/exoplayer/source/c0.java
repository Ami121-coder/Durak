package androidx.media3.exoplayer.source;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.e0;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import r1.b;
import v1.s0;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c0 {
    private final r1.b a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6917b;

    /* renamed from: c, reason: collision with root package name */
    private final y0.b0 f6918c;

    /* renamed from: d, reason: collision with root package name */
    private a f6919d;

    /* renamed from: e, reason: collision with root package name */
    private a f6920e;

    /* renamed from: f, reason: collision with root package name */
    private a f6921f;

    /* renamed from: g, reason: collision with root package name */
    private long f6922g;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a implements b.a {
        public long a;

        /* renamed from: b, reason: collision with root package name */
        public long f6923b;

        /* renamed from: c, reason: collision with root package name */
        public r1.a f6924c;

        /* renamed from: d, reason: collision with root package name */
        public a f6925d;

        public a(long j2, int i4) {
            d(j2, i4);
        }

        @Override // r1.b.a
        public r1.a a() {
            return (r1.a) y0.a.e(this.f6924c);
        }

        public a b() {
            this.f6924c = null;
            a aVar = this.f6925d;
            this.f6925d = null;
            return aVar;
        }

        public void c(r1.a aVar, a aVar2) {
            this.f6924c = aVar;
            this.f6925d = aVar2;
        }

        public void d(long j2, int i4) {
            y0.a.g(this.f6924c == null);
            this.a = j2;
            this.f6923b = j2 + i4;
        }

        public int e(long j2) {
            return ((int) (j2 - this.a)) + this.f6924c.f13327b;
        }

        @Override // r1.b.a
        public b.a next() {
            a aVar = this.f6925d;
            if (aVar == null || aVar.f6924c == null) {
                return null;
            }
            return aVar;
        }
    }

    public c0(r1.b bVar) {
        this.a = bVar;
        int e4 = bVar.e();
        this.f6917b = e4;
        this.f6918c = new y0.b0(32);
        a aVar = new a(0L, e4);
        this.f6919d = aVar;
        this.f6920e = aVar;
        this.f6921f = aVar;
    }

    private void a(a aVar) {
        if (aVar.f6924c == null) {
            return;
        }
        this.a.b(aVar);
        aVar.b();
    }

    private static a d(a aVar, long j2) {
        while (j2 >= aVar.f6923b) {
            aVar = aVar.f6925d;
        }
        return aVar;
    }

    private void g(int i4) {
        long j2 = this.f6922g + i4;
        this.f6922g = j2;
        a aVar = this.f6921f;
        if (j2 == aVar.f6923b) {
            this.f6921f = aVar.f6925d;
        }
    }

    private int h(int i4) {
        a aVar = this.f6921f;
        if (aVar.f6924c == null) {
            aVar.c(this.a.a(), new a(this.f6921f.f6923b, this.f6917b));
        }
        return Math.min(i4, (int) (this.f6921f.f6923b - this.f6922g));
    }

    private static a i(a aVar, long j2, ByteBuffer byteBuffer, int i4) {
        a d3 = d(aVar, j2);
        while (i4 > 0) {
            int min = Math.min(i4, (int) (d3.f6923b - j2));
            byteBuffer.put(d3.f6924c.a, d3.e(j2), min);
            i4 -= min;
            j2 += min;
            if (j2 == d3.f6923b) {
                d3 = d3.f6925d;
            }
        }
        return d3;
    }

    private static a j(a aVar, long j2, byte[] bArr, int i4) {
        a d3 = d(aVar, j2);
        int i5 = i4;
        while (i5 > 0) {
            int min = Math.min(i5, (int) (d3.f6923b - j2));
            System.arraycopy(d3.f6924c.a, d3.e(j2), bArr, i4 - i5, min);
            i5 -= min;
            j2 += min;
            if (j2 == d3.f6923b) {
                d3 = d3.f6925d;
            }
        }
        return d3;
    }

    private static a k(a aVar, DecoderInputBuffer decoderInputBuffer, e0.b bVar, y0.b0 b0Var) {
        long j2 = bVar.f6955b;
        int i4 = 1;
        b0Var.Q(1);
        a j4 = j(aVar, j2, b0Var.e(), 1);
        long j5 = j2 + 1;
        byte b2 = b0Var.e()[0];
        boolean z4 = (b2 & 128) != 0;
        int i5 = b2 & Byte.MAX_VALUE;
        d1.c cVar = decoderInputBuffer.f6052d;
        byte[] bArr = cVar.a;
        if (bArr == null) {
            cVar.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a j6 = j(j4, j5, cVar.a, i5);
        long j7 = j5 + i5;
        if (z4) {
            b0Var.Q(2);
            j6 = j(j6, j7, b0Var.e(), 2);
            j7 += 2;
            i4 = b0Var.N();
        }
        int i6 = i4;
        int[] iArr = cVar.f8872d;
        if (iArr == null || iArr.length < i6) {
            iArr = new int[i6];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = cVar.f8873e;
        if (iArr3 == null || iArr3.length < i6) {
            iArr3 = new int[i6];
        }
        int[] iArr4 = iArr3;
        if (z4) {
            int i7 = i6 * 6;
            b0Var.Q(i7);
            j6 = j(j6, j7, b0Var.e(), i7);
            j7 += i7;
            b0Var.U(0);
            for (int i8 = 0; i8 < i6; i8++) {
                iArr2[i8] = b0Var.N();
                iArr4[i8] = b0Var.L();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.a - ((int) (j7 - bVar.f6955b));
        }
        s0.a aVar2 = (s0.a) n0.h(bVar.f6956c);
        cVar.c(i6, iArr2, iArr4, aVar2.f14261b, cVar.a, aVar2.a, aVar2.f14262c, aVar2.f14263d);
        long j8 = bVar.f6955b;
        int i9 = (int) (j7 - j8);
        bVar.f6955b = j8 + i9;
        bVar.a -= i9;
        return j6;
    }

    private static a l(a aVar, DecoderInputBuffer decoderInputBuffer, e0.b bVar, y0.b0 b0Var) {
        if (decoderInputBuffer.r()) {
            aVar = k(aVar, decoderInputBuffer, bVar, b0Var);
        }
        if (!decoderInputBuffer.i()) {
            decoderInputBuffer.p(bVar.a);
            return i(aVar, bVar.f6955b, decoderInputBuffer.f6053e, bVar.a);
        }
        b0Var.Q(4);
        a j2 = j(aVar, bVar.f6955b, b0Var.e(), 4);
        int L = b0Var.L();
        bVar.f6955b += 4;
        bVar.a -= 4;
        decoderInputBuffer.p(L);
        a i4 = i(j2, bVar.f6955b, decoderInputBuffer.f6053e, L);
        bVar.f6955b += L;
        int i5 = bVar.a - L;
        bVar.a = i5;
        decoderInputBuffer.t(i5);
        return i(i4, bVar.f6955b, decoderInputBuffer.f6056h, bVar.a);
    }

    public void b(long j2) {
        a aVar;
        if (j2 == -1) {
            return;
        }
        while (true) {
            aVar = this.f6919d;
            if (j2 < aVar.f6923b) {
                break;
            }
            this.a.c(aVar.f6924c);
            this.f6919d = this.f6919d.b();
        }
        if (this.f6920e.a < aVar.a) {
            this.f6920e = aVar;
        }
    }

    public void c(long j2) {
        y0.a.a(j2 <= this.f6922g);
        this.f6922g = j2;
        if (j2 != 0) {
            a aVar = this.f6919d;
            if (j2 != aVar.a) {
                while (this.f6922g > aVar.f6923b) {
                    aVar = aVar.f6925d;
                }
                a aVar2 = (a) y0.a.e(aVar.f6925d);
                a(aVar2);
                a aVar3 = new a(aVar.f6923b, this.f6917b);
                aVar.f6925d = aVar3;
                if (this.f6922g == aVar.f6923b) {
                    aVar = aVar3;
                }
                this.f6921f = aVar;
                if (this.f6920e == aVar2) {
                    this.f6920e = aVar3;
                    return;
                }
                return;
            }
        }
        a(this.f6919d);
        a aVar4 = new a(this.f6922g, this.f6917b);
        this.f6919d = aVar4;
        this.f6920e = aVar4;
        this.f6921f = aVar4;
    }

    public long e() {
        return this.f6922g;
    }

    public void f(DecoderInputBuffer decoderInputBuffer, e0.b bVar) {
        l(this.f6920e, decoderInputBuffer, bVar, this.f6918c);
    }

    public void m(DecoderInputBuffer decoderInputBuffer, e0.b bVar) {
        this.f6920e = l(this.f6920e, decoderInputBuffer, bVar, this.f6918c);
    }

    public void n() {
        a(this.f6919d);
        this.f6919d.d(0L, this.f6917b);
        a aVar = this.f6919d;
        this.f6920e = aVar;
        this.f6921f = aVar;
        this.f6922g = 0L;
        this.a.d();
    }

    public void o() {
        this.f6920e = this.f6919d;
    }

    public int p(v0.i iVar, int i4, boolean z4) {
        int h4 = h(i4);
        a aVar = this.f6921f;
        int read = iVar.read(aVar.f6924c.a, aVar.e(this.f6922g), h4);
        if (read != -1) {
            g(read);
            return read;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    public void q(y0.b0 b0Var, int i4) {
        while (i4 > 0) {
            int h4 = h(i4);
            a aVar = this.f6921f;
            b0Var.l(aVar.f6924c.a, aVar.e(this.f6922g), h4);
            i4 -= h4;
            g(h4);
        }
    }
}
