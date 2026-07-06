package androidx.media3.exoplayer.dash;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n1;
import n1.t;
import y0.n0;

/* loaded from: classes.dex */
final class e implements t {

    /* renamed from: b, reason: collision with root package name */
    private final androidx.media3.common.a f6346b;

    /* renamed from: d, reason: collision with root package name */
    private long[] f6348d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6349e;

    /* renamed from: f, reason: collision with root package name */
    private h1.f f6350f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6351g;

    /* renamed from: h, reason: collision with root package name */
    private int f6352h;

    /* renamed from: c, reason: collision with root package name */
    private final g2.b f6347c = new g2.b();

    /* renamed from: i, reason: collision with root package name */
    private long f6353i = -9223372036854775807L;

    public e(h1.f fVar, androidx.media3.common.a aVar, boolean z4) {
        this.f6346b = aVar;
        this.f6350f = fVar;
        this.f6348d = fVar.f9340b;
        f(fVar, z4);
    }

    @Override // n1.t
    public void a() {
    }

    public String b() {
        return this.f6350f.a();
    }

    public void c(long j2) {
        int d3 = n0.d(this.f6348d, j2, true, false);
        this.f6352h = d3;
        if (!this.f6349e || d3 != this.f6348d.length) {
            j2 = -9223372036854775807L;
        }
        this.f6353i = j2;
    }

    @Override // n1.t
    public int d(long j2) {
        int max = Math.max(this.f6352h, n0.d(this.f6348d, j2, true, false));
        int i4 = max - this.f6352h;
        this.f6352h = max;
        return i4;
    }

    @Override // n1.t
    public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
        int i5 = this.f6352h;
        boolean z4 = i5 == this.f6348d.length;
        if (z4 && !this.f6349e) {
            decoderInputBuffer.n(4);
            return -4;
        }
        if ((i4 & 2) != 0 || !this.f6351g) {
            n1Var.f6694b = this.f6346b;
            this.f6351g = true;
            return -5;
        }
        if (z4) {
            return -3;
        }
        if ((i4 & 1) == 0) {
            this.f6352h = i5 + 1;
        }
        if ((i4 & 4) == 0) {
            byte[] a = this.f6347c.a(this.f6350f.a[i5]);
            decoderInputBuffer.p(a.length);
            decoderInputBuffer.f6053e.put(a);
        }
        decoderInputBuffer.f6055g = this.f6348d[i5];
        decoderInputBuffer.n(1);
        return -4;
    }

    public void f(h1.f fVar, boolean z4) {
        int i4 = this.f6352h;
        long j2 = i4 == 0 ? -9223372036854775807L : this.f6348d[i4 - 1];
        this.f6349e = z4;
        this.f6350f = fVar;
        long[] jArr = fVar.f9340b;
        this.f6348d = jArr;
        long j4 = this.f6353i;
        if (j4 != -9223372036854775807L) {
            c(j4);
        } else if (j2 != -9223372036854775807L) {
            this.f6352h = n0.d(jArr, j2, false, false);
        }
    }

    @Override // n1.t
    public boolean isReady() {
        return true;
    }
}
