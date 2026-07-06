package f1;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.b;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;
import y0.a;

/* loaded from: classes.dex */
public final class o0 extends b {

    /* renamed from: i, reason: collision with root package name */
    private final float f9024i;

    /* renamed from: j, reason: collision with root package name */
    private final short f9025j;

    /* renamed from: k, reason: collision with root package name */
    private final int f9026k;

    /* renamed from: l, reason: collision with root package name */
    private final long f9027l;

    /* renamed from: m, reason: collision with root package name */
    private final long f9028m;

    /* renamed from: n, reason: collision with root package name */
    private int f9029n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f9030o;

    /* renamed from: p, reason: collision with root package name */
    private int f9031p;

    /* renamed from: q, reason: collision with root package name */
    private long f9032q;

    /* renamed from: r, reason: collision with root package name */
    private int f9033r;

    /* renamed from: s, reason: collision with root package name */
    private byte[] f9034s;

    /* renamed from: t, reason: collision with root package name */
    private int f9035t;

    /* renamed from: u, reason: collision with root package name */
    private int f9036u;

    /* renamed from: v, reason: collision with root package name */
    private byte[] f9037v;

    public o0() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }

    public o0(long j2, float f4, long j4, int i4, short s4) {
        boolean z4 = false;
        this.f9033r = 0;
        this.f9035t = 0;
        this.f9036u = 0;
        if (f4 >= 0.0f && f4 <= 1.0f) {
            z4 = true;
        }
        a.a(z4);
        this.f9027l = j2;
        this.f9024i = f4;
        this.f9028m = j4;
        this.f9026k = i4;
        this.f9025j = s4;
        byte[] bArr = y0.n0.f;
        this.f9034s = bArr;
        this.f9037v = bArr;
    }

    private static void A(byte[] bArr, int i4, int i5) {
        if (i5 >= 32767) {
            bArr[i4] = -1;
            bArr[i4 + 1] = Byte.MAX_VALUE;
        } else if (i5 <= -32768) {
            bArr[i4] = 0;
            bArr[i4 + 1] = Byte.MIN_VALUE;
        } else {
            bArr[i4] = (byte) (i5 & 255);
            bArr[i4 + 1] = (byte) (i5 >> 8);
        }
    }

    private void C(ByteBuffer byteBuffer) {
        int i4;
        int i5;
        a.g(this.f9035t < this.f9034s.length);
        int limit = byteBuffer.limit();
        int r4 = r(byteBuffer);
        int position = r4 - byteBuffer.position();
        int i6 = this.f9035t;
        int i7 = this.f9036u;
        int i8 = i6 + i7;
        byte[] bArr = this.f9034s;
        if (i8 < bArr.length) {
            i4 = bArr.length - (i7 + i6);
            i5 = i6 + i7;
        } else {
            int length = i7 - (bArr.length - i6);
            i4 = i6 - length;
            i5 = length;
        }
        boolean z4 = r4 < limit;
        int min = Math.min(position, i4);
        byteBuffer.limit(byteBuffer.position() + min);
        byteBuffer.get(this.f9034s, i5, min);
        int i9 = this.f9036u + min;
        this.f9036u = i9;
        a.g(i9 <= this.f9034s.length);
        boolean z5 = z4 && position < i4;
        x(z5);
        if (z5) {
            this.f9031p = 0;
            this.f9033r = 0;
        }
        byteBuffer.limit(limit);
    }

    private static int D(byte b2, byte b5) {
        return (b2 << 8) | (b5 & 255);
    }

    private int k(float f4) {
        return l((int) f4);
    }

    private int l(int i4) {
        int i5 = this.f9029n;
        return (i4 / i5) * i5;
    }

    private int m(int i4, int i5) {
        int i6 = this.f9026k;
        return i6 + ((((100 - i6) * (i4 * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT)) / i5) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
    }

    private int n(int i4, int i5) {
        return (((this.f9026k - 100) * ((i4 * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT) / i5)) / AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT) + 100;
    }

    private int o(int i4) {
        int p4 = ((p(this.f9028m) - this.f9033r) * this.f9029n) - (this.f9034s.length / 2);
        a.g(p4 >= 0);
        return k(Math.min((i4 * this.f9024i) + 0.5f, p4));
    }

    private int p(long j2) {
        return (int) ((j2 * this.f5773b.a) / 1000000);
    }

    private int q(ByteBuffer byteBuffer) {
        for (int limit = byteBuffer.limit() - 1; limit >= byteBuffer.position(); limit -= 2) {
            if (t(byteBuffer.get(limit), byteBuffer.get(limit - 1))) {
                int i4 = this.f9029n;
                return ((limit / i4) * i4) + i4;
            }
        }
        return byteBuffer.position();
    }

    private int r(ByteBuffer byteBuffer) {
        for (int position = byteBuffer.position() + 1; position < byteBuffer.limit(); position += 2) {
            if (t(byteBuffer.get(position), byteBuffer.get(position - 1))) {
                int i4 = this.f9029n;
                return i4 * (position / i4);
            }
        }
        return byteBuffer.limit();
    }

    private boolean t(byte b2, byte b5) {
        return Math.abs(D(b2, b5)) > this.f9025j;
    }

    private void u(byte[] bArr, int i4, int i5) {
        if (i5 == 3) {
            return;
        }
        for (int i6 = 0; i6 < i4; i6 += 2) {
            A(bArr, i6, (D(bArr[i6 + 1], bArr[i6]) * (i5 == 0 ? n(i6, i4 - 1) : i5 == 2 ? m(i6, i4 - 1) : this.f9026k)) / 100);
        }
    }

    private void v(ByteBuffer byteBuffer) {
        j(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void w(byte[] bArr, int i4, int i5) {
        a.b(i4 % this.f9029n == 0, "byteOutput size is not aligned to frame size " + i4);
        u(bArr, i4, i5);
        j(i4).put(bArr, 0, i4).flip();
    }

    private void x(boolean z4) {
        int length;
        int o2;
        int i4 = this.f9036u;
        byte[] bArr = this.f9034s;
        if (i4 == bArr.length || z4) {
            if (this.f9033r == 0) {
                if (z4) {
                    y(i4, 3);
                    length = i4;
                } else {
                    a.g(i4 >= bArr.length / 2);
                    length = this.f9034s.length / 2;
                    y(length, 0);
                }
                o2 = length;
            } else if (z4) {
                int length2 = i4 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int o4 = o(length2) + (this.f9034s.length / 2);
                y(o4, 2);
                o2 = o4;
                length = length3;
            } else {
                length = i4 - (bArr.length / 2);
                o2 = o(length);
                y(o2, 1);
            }
            a.h(length % this.f9029n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            a.g(i4 >= o2);
            this.f9036u -= length;
            int i5 = this.f9035t + length;
            this.f9035t = i5;
            this.f9035t = i5 % this.f9034s.length;
            this.f9033r = this.f9033r + (o2 / this.f9029n);
            this.f9032q += (length - o2) / r2;
        }
    }

    private void y(int i4, int i5) {
        if (i4 == 0) {
            return;
        }
        a.a(this.f9036u >= i4);
        if (i5 == 2) {
            int i6 = this.f9035t;
            int i7 = this.f9036u;
            int i8 = i6 + i7;
            byte[] bArr = this.f9034s;
            if (i8 <= bArr.length) {
                System.arraycopy(bArr, (i6 + i7) - i4, this.f9037v, 0, i4);
            } else {
                int length = i7 - (bArr.length - i6);
                if (length >= i4) {
                    System.arraycopy(bArr, length - i4, this.f9037v, 0, i4);
                } else {
                    int i9 = i4 - length;
                    System.arraycopy(bArr, bArr.length - i9, this.f9037v, 0, i9);
                    System.arraycopy(this.f9034s, 0, this.f9037v, i9, length);
                }
            }
        } else {
            int i10 = this.f9035t;
            int i11 = i10 + i4;
            byte[] bArr2 = this.f9034s;
            if (i11 <= bArr2.length) {
                System.arraycopy(bArr2, i10, this.f9037v, 0, i4);
            } else {
                int length2 = bArr2.length - i10;
                System.arraycopy(bArr2, i10, this.f9037v, 0, length2);
                System.arraycopy(this.f9034s, 0, this.f9037v, length2, i4 - length2);
            }
        }
        a.b(i4 % this.f9029n == 0, "sizeToOutput is not aligned to frame size: " + i4);
        a.g(this.f9035t < this.f9034s.length);
        w(this.f9037v, i4, i5);
    }

    private void z(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + this.f9034s.length));
        int q4 = q(byteBuffer);
        if (q4 == byteBuffer.position()) {
            this.f9031p = 1;
        } else {
            byteBuffer.limit(Math.min(q4, byteBuffer.capacity()));
            v(byteBuffer);
        }
        byteBuffer.limit(limit);
    }

    public void B(boolean z4) {
        this.f9030o = z4;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void b(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !e()) {
            int i4 = this.f9031p;
            if (i4 == 0) {
                z(byteBuffer);
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException();
                }
                C(byteBuffer);
            }
        }
    }

    @Override // androidx.media3.common.audio.b
    protected AudioProcessor.a f(AudioProcessor.a aVar) {
        if (aVar.f5766c == 2) {
            return aVar.a == -1 ? AudioProcessor.a.f5764e : aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // androidx.media3.common.audio.b
    public void g() {
        if (isActive()) {
            this.f9029n = this.f5773b.f5765b * 2;
            int l4 = l(p(this.f9027l) / 2) * 2;
            if (this.f9034s.length != l4) {
                this.f9034s = new byte[l4];
                this.f9037v = new byte[l4];
            }
        }
        this.f9031p = 0;
        this.f9032q = 0L;
        this.f9033r = 0;
        this.f9035t = 0;
        this.f9036u = 0;
    }

    @Override // androidx.media3.common.audio.b
    public void h() {
        if (this.f9036u > 0) {
            x(true);
            this.f9033r = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    public void i() {
        this.f9030o = false;
        byte[] bArr = y0.n0.f;
        this.f9034s = bArr;
        this.f9037v = bArr;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive() && this.f9030o;
    }

    public long s() {
        return this.f9032q;
    }
}
