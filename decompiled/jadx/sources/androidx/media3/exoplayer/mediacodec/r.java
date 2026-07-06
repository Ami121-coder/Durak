package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.os.Bundle;

/* loaded from: classes.dex */
class r implements i {
    private final MediaCodec a;

    public r(MediaCodec mediaCodec) {
        this.a = mediaCodec;
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void a(int i4, int i5, d1.c cVar, long j2, int i6) {
        this.a.queueSecureInputBuffer(i4, i5, cVar.a(), j2, i6);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void b(int i4, int i5, int i6, long j2, int i7) {
        this.a.queueInputBuffer(i4, i5, i6, j2, i7);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void c(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void d() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void flush() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void shutdown() {
    }

    @Override // androidx.media3.exoplayer.mediacodec.i
    public void start() {
    }
}
