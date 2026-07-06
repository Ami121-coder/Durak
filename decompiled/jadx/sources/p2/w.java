package p2;

import androidx.media3.common.a;
import java.io.EOFException;
import p2.s;
import v1.r0;
import v1.s0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class w implements s0 {
    private final s0 a;

    /* renamed from: b, reason: collision with root package name */
    private final s.a f13107b;

    /* renamed from: h, reason: collision with root package name */
    private s f13113h;

    /* renamed from: i, reason: collision with root package name */
    private a f13114i;

    /* renamed from: c, reason: collision with root package name */
    private final d f13108c = new d();

    /* renamed from: e, reason: collision with root package name */
    private int f13110e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f13111f = 0;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f13112g = n0.f;

    /* renamed from: d, reason: collision with root package name */
    private final b0 f13109d = new b0();

    public w(s0 s0Var, s.a aVar) {
        this.a = s0Var;
        this.f13107b = aVar;
    }

    private void h(int i4) {
        int length = this.f13112g.length;
        int i5 = this.f13111f;
        if (length - i5 >= i4) {
            return;
        }
        int i6 = i5 - this.f13110e;
        int max = Math.max(i6 * 2, i4 + i6);
        byte[] bArr = this.f13112g;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.f13110e, bArr2, 0, i6);
        this.f13110e = 0;
        this.f13111f = i6;
        this.f13112g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void i(e eVar, long j2, int i4) {
        y0.a.i(this.f13114i);
        byte[] a = this.f13108c.a(eVar.a, eVar.f13090c);
        this.f13109d.R(a);
        this.a.e(this.f13109d, a.length);
        long j4 = eVar.f13089b;
        if (j4 == -9223372036854775807L) {
            y0.a.g(this.f13114i.f5731s == Long.MAX_VALUE);
        } else {
            long j5 = this.f13114i.f5731s;
            j2 = j5 == Long.MAX_VALUE ? j2 + j4 : j4 + j5;
        }
        this.a.a(j2, i4, a.length, 0, null);
    }

    @Override // v1.s0
    public void a(long j2, int i4, int i5, int i6, s0.a aVar) {
        if (this.f13113h == null) {
            this.a.a(j2, i4, i5, i6, aVar);
            return;
        }
        y0.a.b(aVar == null, "DRM on subtitles is not supported");
        int i7 = (this.f13111f - i6) - i5;
        this.f13113h.a(this.f13112g, i7, i5, s.b.b(), new v(this, j2, i4));
        int i8 = i7 + i5;
        this.f13110e = i8;
        if (i8 == this.f13111f) {
            this.f13110e = 0;
            this.f13111f = 0;
        }
    }

    @Override // v1.s0
    public void b(a aVar) {
        y0.a.e(aVar.f5726n);
        y0.a.a(v0.u.i(aVar.f5726n) == 3);
        if (!aVar.equals(this.f13114i)) {
            this.f13114i = aVar;
            this.f13113h = this.f13107b.a(aVar) ? this.f13107b.c(aVar) : null;
        }
        if (this.f13113h == null) {
            this.a.b(aVar);
        } else {
            this.a.b(aVar.a().o0("application/x-media3-cues").O(aVar.f5726n).s0(Long.MAX_VALUE).S(this.f13107b.b(aVar)).K());
        }
    }

    @Override // v1.s0
    public void c(b0 b0Var, int i4, int i5) {
        if (this.f13113h == null) {
            this.a.c(b0Var, i4, i5);
            return;
        }
        h(i4);
        b0Var.l(this.f13112g, this.f13111f, i4);
        this.f13111f += i4;
    }

    @Override // v1.s0
    public /* synthetic */ int d(v0.i iVar, int i4, boolean z4) {
        return r0.a(this, iVar, i4, z4);
    }

    @Override // v1.s0
    public /* synthetic */ void e(b0 b0Var, int i4) {
        r0.b(this, b0Var, i4);
    }

    @Override // v1.s0
    public int f(v0.i iVar, int i4, boolean z4, int i5) {
        if (this.f13113h == null) {
            return this.a.f(iVar, i4, z4, i5);
        }
        h(i4);
        int read = iVar.read(this.f13112g, this.f13111f, i4);
        if (read != -1) {
            this.f13111f += read;
            return read;
        }
        if (z4) {
            return -1;
        }
        throw new EOFException();
    }

    public void k() {
        s sVar = this.f13113h;
        if (sVar != null) {
            sVar.reset();
        }
    }
}
