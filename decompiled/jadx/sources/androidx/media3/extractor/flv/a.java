package androidx.media3.extractor.flv;

import androidx.media3.common.a;
import androidx.media3.extractor.flv.TagPayloadReader;
import java.util.Collections;
import v1.a;
import v1.s0;
import y0.b0;

/* loaded from: classes.dex */
final class a extends TagPayloadReader {

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f7456e = {5512, 11025, 22050, 44100};

    /* renamed from: b, reason: collision with root package name */
    private boolean f7457b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7458c;

    /* renamed from: d, reason: collision with root package name */
    private int f7459d;

    public a(s0 s0Var) {
        super(s0Var);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean b(b0 b0Var) {
        if (this.f7457b) {
            b0Var.V(1);
        } else {
            int H = b0Var.H();
            int i4 = (H >> 4) & 15;
            this.f7459d = i4;
            if (i4 == 2) {
                this.a.b(new a.b().o0("audio/mpeg").N(1).p0(f7456e[(H >> 2) & 3]).K());
                this.f7458c = true;
            } else if (i4 == 7 || i4 == 8) {
                this.a.b(new a.b().o0(i4 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").N(1).p0(8000).K());
                this.f7458c = true;
            } else if (i4 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f7459d);
            }
            this.f7457b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected boolean c(b0 b0Var, long j2) {
        if (this.f7459d == 2) {
            int a = b0Var.a();
            this.a.e(b0Var, a);
            this.a.a(j2, 1, a, 0, null);
            return true;
        }
        int H = b0Var.H();
        if (H != 0 || this.f7458c) {
            if (this.f7459d == 10 && H != 1) {
                return false;
            }
            int a3 = b0Var.a();
            this.a.e(b0Var, a3);
            this.a.a(j2, 1, a3, 0, null);
            return true;
        }
        int a5 = b0Var.a();
        byte[] bArr = new byte[a5];
        b0Var.l(bArr, 0, a5);
        a.b e4 = v1.a.e(bArr);
        this.a.b(new a.b().o0("audio/mp4a-latm").O(e4.f14135c).N(e4.f14134b).p0(e4.a).b0(Collections.singletonList(bArr)).K());
        this.f7458c = true;
        return false;
    }
}
