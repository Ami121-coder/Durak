package androidx.media3.extractor.flv;

import androidx.media3.common.a;
import androidx.media3.extractor.flv.TagPayloadReader;
import v1.s0;
import y0.b0;

/* loaded from: classes.dex */
final class d extends TagPayloadReader {

    /* renamed from: b, reason: collision with root package name */
    private final b0 f7479b;

    /* renamed from: c, reason: collision with root package name */
    private final b0 f7480c;

    /* renamed from: d, reason: collision with root package name */
    private int f7481d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7482e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7483f;

    /* renamed from: g, reason: collision with root package name */
    private int f7484g;

    public d(s0 s0Var) {
        super(s0Var);
        this.f7479b = new b0(z0.a.a);
        this.f7480c = new b0(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(b0 b0Var) {
        int H = b0Var.H();
        int i4 = (H >> 4) & 15;
        int i5 = H & 15;
        if (i5 == 7) {
            this.f7484g = i4;
            return i4 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i5);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(b0 b0Var, long j2) {
        int H = b0Var.H();
        long r4 = j2 + (b0Var.r() * 1000);
        if (H == 0 && !this.f7482e) {
            b0 b0Var2 = new b0(new byte[b0Var.a()]);
            b0Var.l(b0Var2.e(), 0, b0Var.a());
            v1.d b2 = v1.d.b(b0Var2);
            this.f7481d = b2.f14164b;
            this.a.b(new a.b().o0("video/avc").O(b2.f14174l).v0(b2.f14165c).Y(b2.f14166d).k0(b2.f14173k).b0(b2.a).K());
            this.f7482e = true;
            return false;
        }
        if (H != 1 || !this.f7482e) {
            return false;
        }
        int i4 = this.f7484g == 1 ? 1 : 0;
        if (!this.f7483f && i4 == 0) {
            return false;
        }
        byte[] e4 = this.f7480c.e();
        e4[0] = 0;
        e4[1] = 0;
        e4[2] = 0;
        int i5 = 4 - this.f7481d;
        int i6 = 0;
        while (b0Var.a() > 0) {
            b0Var.l(this.f7480c.e(), i5, this.f7481d);
            this.f7480c.U(0);
            int L = this.f7480c.L();
            this.f7479b.U(0);
            this.a.e(this.f7479b, 4);
            this.a.e(b0Var, L);
            i6 = i6 + 4 + L;
        }
        this.a.a(r4, i4, i6, 0, null);
        this.f7483f = true;
        return true;
    }
}
