package androidx.media3.exoplayer.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import y0.n0;

/* loaded from: classes.dex */
final class n extends androidx.media3.common.audio.b {

    /* renamed from: i, reason: collision with root package name */
    private int f6227i;

    /* renamed from: j, reason: collision with root package name */
    private int f6228j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6229k;

    /* renamed from: l, reason: collision with root package name */
    private int f6230l;

    /* renamed from: m, reason: collision with root package name */
    private byte[] f6231m = n0.f;

    /* renamed from: n, reason: collision with root package name */
    private int f6232n;

    /* renamed from: o, reason: collision with root package name */
    private long f6233o;

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public ByteBuffer a() {
        int i4;
        if (super.isEnded() && (i4 = this.f6232n) > 0) {
            j(i4).put(this.f6231m, 0, this.f6232n).flip();
            this.f6232n = 0;
        }
        return super.a();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i4 = limit - position;
        if (i4 == 0) {
            return;
        }
        int min = Math.min(i4, this.f6230l);
        this.f6233o += min / this.f5773b.f5767d;
        this.f6230l -= min;
        byteBuffer.position(position + min);
        if (this.f6230l > 0) {
            return;
        }
        int i5 = i4 - min;
        int length = (this.f6232n + i5) - this.f6231m.length;
        ByteBuffer j2 = j(length);
        int o2 = n0.o(length, 0, this.f6232n);
        j2.put(this.f6231m, 0, o2);
        int o4 = n0.o(length - o2, 0, i5);
        byteBuffer.limit(byteBuffer.position() + o4);
        j2.put(byteBuffer);
        byteBuffer.limit(limit);
        int i6 = i5 - o4;
        int i7 = this.f6232n - o2;
        this.f6232n = i7;
        byte[] bArr = this.f6231m;
        System.arraycopy(bArr, o2, bArr, 0, i7);
        byteBuffer.get(this.f6231m, this.f6232n, i6);
        this.f6232n += i6;
        j2.flip();
    }

    @Override // androidx.media3.common.audio.b
    public AudioProcessor.a f(AudioProcessor.a aVar) {
        if (aVar.f5766c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f6229k = true;
        return (this.f6227i == 0 && this.f6228j == 0) ? AudioProcessor.a.f5764e : aVar;
    }

    @Override // androidx.media3.common.audio.b
    protected void g() {
        if (this.f6229k) {
            this.f6229k = false;
            int i4 = this.f6228j;
            int i5 = this.f5773b.f5767d;
            this.f6231m = new byte[i4 * i5];
            this.f6230l = this.f6227i * i5;
        }
        this.f6232n = 0;
    }

    @Override // androidx.media3.common.audio.b
    protected void h() {
        if (this.f6229k) {
            if (this.f6232n > 0) {
                this.f6233o += r0 / this.f5773b.f5767d;
            }
            this.f6232n = 0;
        }
    }

    @Override // androidx.media3.common.audio.b
    protected void i() {
        this.f6231m = n0.f;
    }

    @Override // androidx.media3.common.audio.b, androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f6232n == 0;
    }

    public long k() {
        return this.f6233o;
    }

    public void l() {
        this.f6233o = 0L;
    }

    public void m(int i4, int i5) {
        this.f6227i = i4;
        this.f6228j = i5;
    }
}
