package androidx.media3.exoplayer.mediacodec;

import androidx.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class f extends DecoderInputBuffer {

    /* renamed from: k, reason: collision with root package name */
    private long f6652k;

    /* renamed from: l, reason: collision with root package name */
    private int f6653l;

    /* renamed from: m, reason: collision with root package name */
    private int f6654m;

    public f() {
        super(2);
        this.f6654m = 32;
    }

    private boolean v(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!z()) {
            return true;
        }
        if (this.f6653l >= this.f6654m) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f6053e;
        return byteBuffer2 == null || (byteBuffer = this.f6053e) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public void A(int i4) {
        y0.a.a(i4 > 0);
        this.f6654m = i4;
    }

    @Override // androidx.media3.decoder.DecoderInputBuffer, d1.a
    public void g() {
        super.g();
        this.f6653l = 0;
    }

    public boolean u(DecoderInputBuffer decoderInputBuffer) {
        y0.a.a(!decoderInputBuffer.r());
        y0.a.a(!decoderInputBuffer.i());
        y0.a.a(!decoderInputBuffer.j());
        if (!v(decoderInputBuffer)) {
            return false;
        }
        int i4 = this.f6653l;
        this.f6653l = i4 + 1;
        if (i4 == 0) {
            this.f6055g = decoderInputBuffer.f6055g;
            if (decoderInputBuffer.l()) {
                n(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f6053e;
        if (byteBuffer != null) {
            p(byteBuffer.remaining());
            this.f6053e.put(byteBuffer);
        }
        this.f6652k = decoderInputBuffer.f6055g;
        return true;
    }

    public long w() {
        return this.f6055g;
    }

    public long x() {
        return this.f6652k;
    }

    public int y() {
        return this.f6653l;
    }

    public boolean z() {
        return this.f6653l > 0;
    }
}
