package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public abstract class b implements AudioProcessor {

    /* renamed from: b, reason: collision with root package name */
    protected AudioProcessor.a f5773b;

    /* renamed from: c, reason: collision with root package name */
    protected AudioProcessor.a f5774c;

    /* renamed from: d, reason: collision with root package name */
    private AudioProcessor.a f5775d;

    /* renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f5776e;

    /* renamed from: f, reason: collision with root package name */
    private ByteBuffer f5777f;

    /* renamed from: g, reason: collision with root package name */
    private ByteBuffer f5778g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5779h;

    public b() {
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.f5777f = byteBuffer;
        this.f5778g = byteBuffer;
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5775d = aVar;
        this.f5776e = aVar;
        this.f5773b = aVar;
        this.f5774c = aVar;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f5778g;
        this.f5778g = AudioProcessor.a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void c() {
        this.f5779h = true;
        h();
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a d(AudioProcessor.a aVar) {
        this.f5775d = aVar;
        this.f5776e = f(aVar);
        return isActive() ? this.f5776e : AudioProcessor.a.f5764e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean e() {
        return this.f5778g.hasRemaining();
    }

    protected abstract AudioProcessor.a f(AudioProcessor.a aVar);

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        this.f5778g = AudioProcessor.a;
        this.f5779h = false;
        this.f5773b = this.f5775d;
        this.f5774c = this.f5776e;
        g();
    }

    protected void g() {
    }

    protected void h() {
    }

    protected void i() {
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return this.f5776e != AudioProcessor.a.f5764e;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return this.f5779h && this.f5778g == AudioProcessor.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ByteBuffer j(int i4) {
        if (this.f5777f.capacity() < i4) {
            this.f5777f = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        } else {
            this.f5777f.clear();
        }
        ByteBuffer byteBuffer = this.f5777f;
        this.f5778g = byteBuffer;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        flush();
        this.f5777f = AudioProcessor.a;
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5775d = aVar;
        this.f5776e = aVar;
        this.f5773b = aVar;
        this.f5774c = aVar;
        i();
    }
}
