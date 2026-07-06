package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import y0.n0;

/* loaded from: classes.dex */
final class m extends androidx.media3.common.audio.b {

    /* renamed from: i, reason: collision with root package name */
    private static final int f6226i = Float.floatToIntBits(Float.NaN);

    private static void k(int i4, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i4 * 4.656612875245797E-10d));
        if (floatToIntBits == f6226i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void b(ByteBuffer byteBuffer) {
        ByteBuffer j2;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i4 = limit - position;
        int i5 = this.f5773b.f5766c;
        if (i5 == 21) {
            j2 = j((i4 / 3) * 4);
            while (position < limit) {
                k(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), j2);
                position += 3;
            }
        } else if (i5 == 22) {
            j2 = j(i4);
            while (position < limit) {
                k((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), j2);
                position += 4;
            }
        } else if (i5 == 1342177280) {
            j2 = j((i4 / 3) * 4);
            while (position < limit) {
                k(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), j2);
                position += 3;
            }
        } else {
            if (i5 != 1610612736) {
                throw new IllegalStateException();
            }
            j2 = j(i4);
            while (position < limit) {
                k((byteBuffer.get(position + 3) & 255) | ((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), j2);
                position += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        j2.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a f(AudioProcessor.a aVar) {
        int i4 = aVar.f5766c;
        if (n0.w0(i4)) {
            return i4 != 4 ? new AudioProcessor.a(aVar.a, aVar.f5765b, 4) : AudioProcessor.a.f5764e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }
}
