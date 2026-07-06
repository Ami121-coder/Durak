package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import y0.n0;

/* loaded from: classes.dex */
public class d implements AudioProcessor {

    /* renamed from: b, reason: collision with root package name */
    private int f5801b;

    /* renamed from: c, reason: collision with root package name */
    private float f5802c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f5803d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    private AudioProcessor.a f5804e;

    /* renamed from: f, reason: collision with root package name */
    private AudioProcessor.a f5805f;

    /* renamed from: g, reason: collision with root package name */
    private AudioProcessor.a f5806g;

    /* renamed from: h, reason: collision with root package name */
    private AudioProcessor.a f5807h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5808i;

    /* renamed from: j, reason: collision with root package name */
    private c f5809j;

    /* renamed from: k, reason: collision with root package name */
    private ByteBuffer f5810k;

    /* renamed from: l, reason: collision with root package name */
    private ShortBuffer f5811l;

    /* renamed from: m, reason: collision with root package name */
    private ByteBuffer f5812m;

    /* renamed from: n, reason: collision with root package name */
    private long f5813n;

    /* renamed from: o, reason: collision with root package name */
    private long f5814o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5815p;

    public d() {
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5804e = aVar;
        this.f5805f = aVar;
        this.f5806g = aVar;
        this.f5807h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.f5810k = byteBuffer;
        this.f5811l = byteBuffer.asShortBuffer();
        this.f5812m = byteBuffer;
        this.f5801b = -1;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer a() {
        int k4;
        c cVar = this.f5809j;
        if (cVar != null && (k4 = cVar.k()) > 0) {
            if (this.f5810k.capacity() < k4) {
                ByteBuffer order = ByteBuffer.allocateDirect(k4).order(ByteOrder.nativeOrder());
                this.f5810k = order;
                this.f5811l = order.asShortBuffer();
            } else {
                this.f5810k.clear();
                this.f5811l.clear();
            }
            cVar.j(this.f5811l);
            this.f5814o += k4;
            this.f5810k.limit(k4);
            this.f5812m = this.f5810k;
        }
        ByteBuffer byteBuffer = this.f5812m;
        this.f5812m = AudioProcessor.a;
        return byteBuffer;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            c cVar = (c) y0.a.e(this.f5809j);
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f5813n += remaining;
            cVar.t(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void c() {
        c cVar = this.f5809j;
        if (cVar != null) {
            cVar.s();
        }
        this.f5815p = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.a d(AudioProcessor.a aVar) {
        if (aVar.f5766c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        int i4 = this.f5801b;
        if (i4 == -1) {
            i4 = aVar.a;
        }
        this.f5804e = aVar;
        AudioProcessor.a aVar2 = new AudioProcessor.a(i4, aVar.f5765b, 2);
        this.f5805f = aVar2;
        this.f5808i = true;
        return aVar2;
    }

    public final long e(long j2) {
        if (this.f5814o < 1024) {
            return (long) (this.f5802c * j2);
        }
        long l4 = this.f5813n - ((c) y0.a.e(this.f5809j)).l();
        int i4 = this.f5807h.a;
        int i5 = this.f5806g.a;
        return i4 == i5 ? n0.S0(j2, l4, this.f5814o) : n0.S0(j2, l4 * i4, this.f5814o * i5);
    }

    public final void f(float f4) {
        if (this.f5803d != f4) {
            this.f5803d = f4;
            this.f5808i = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush() {
        if (isActive()) {
            AudioProcessor.a aVar = this.f5804e;
            this.f5806g = aVar;
            AudioProcessor.a aVar2 = this.f5805f;
            this.f5807h = aVar2;
            if (this.f5808i) {
                this.f5809j = new c(aVar.a, aVar.f5765b, this.f5802c, this.f5803d, aVar2.a);
            } else {
                c cVar = this.f5809j;
                if (cVar != null) {
                    cVar.i();
                }
            }
        }
        this.f5812m = AudioProcessor.a;
        this.f5813n = 0L;
        this.f5814o = 0L;
        this.f5815p = false;
    }

    public final void g(float f4) {
        if (this.f5802c != f4) {
            this.f5802c = f4;
            this.f5808i = true;
        }
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        return this.f5805f.a != -1 && (Math.abs(this.f5802c - 1.0f) >= 1.0E-4f || Math.abs(this.f5803d - 1.0f) >= 1.0E-4f || this.f5805f.a != this.f5804e.a);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        c cVar;
        return this.f5815p && ((cVar = this.f5809j) == null || cVar.k() == 0);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        this.f5802c = 1.0f;
        this.f5803d = 1.0f;
        AudioProcessor.a aVar = AudioProcessor.a.f5764e;
        this.f5804e = aVar;
        this.f5805f = aVar;
        this.f5806g = aVar;
        this.f5807h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.f5810k = byteBuffer;
        this.f5811l = byteBuffer.asShortBuffer();
        this.f5812m = byteBuffer;
        this.f5801b = -1;
        this.f5808i = false;
        this.f5809j = null;
        this.f5813n = 0L;
        this.f5814o = 0L;
        this.f5815p = false;
    }
}
