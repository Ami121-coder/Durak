package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
final class h extends androidx.media3.common.audio.b {

    /* renamed from: i, reason: collision with root package name */
    private int[] f6210i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f6211j;

    @Override // androidx.media3.common.audio.AudioProcessor
    public void b(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) y0.a.e(this.f6211j);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer j2 = j(((limit - position) / this.f5773b.f5767d) * this.f5774c.f5767d);
        while (position < limit) {
            for (int i4 : iArr) {
                j2.putShort(byteBuffer.getShort((i4 * 2) + position));
            }
            position += this.f5773b.f5767d;
        }
        byteBuffer.position(limit);
        j2.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a f(AudioProcessor.a aVar) {
        int[] iArr = this.f6210i;
        if (iArr == null) {
            return AudioProcessor.a.f5764e;
        }
        if (aVar.f5766c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z4 = aVar.f5765b != iArr.length;
        int i4 = 0;
        while (i4 < iArr.length) {
            int i5 = iArr[i4];
            if (i5 >= aVar.f5765b) {
                throw new AudioProcessor.UnhandledAudioFormatException(aVar);
            }
            z4 |= i5 != i4;
            i4++;
        }
        return z4 ? new AudioProcessor.a(aVar.a, iArr.length, 2) : AudioProcessor.a.f5764e;
    }

    @Override // androidx.media3.common.audio.b
    protected void g() {
        this.f6211j = this.f6210i;
    }

    @Override // androidx.media3.common.audio.b
    protected void i() {
        this.f6211j = null;
        this.f6210i = null;
    }

    public void k(int[] iArr) {
        this.f6210i = iArr;
    }
}
