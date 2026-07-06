package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class o {
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f6708b;

    /* renamed from: c, reason: collision with root package name */
    public int f6709c;

    /* renamed from: d, reason: collision with root package name */
    public int f6710d;

    /* renamed from: e, reason: collision with root package name */
    public int f6711e;

    /* renamed from: f, reason: collision with root package name */
    public int f6712f;

    /* renamed from: g, reason: collision with root package name */
    public int f6713g;

    /* renamed from: h, reason: collision with root package name */
    public int f6714h;

    /* renamed from: i, reason: collision with root package name */
    public int f6715i;

    /* renamed from: j, reason: collision with root package name */
    public int f6716j;

    /* renamed from: k, reason: collision with root package name */
    public long f6717k;

    /* renamed from: l, reason: collision with root package name */
    public int f6718l;

    private void b(long j2, int i4) {
        this.f6717k += j2;
        this.f6718l += i4;
    }

    public void a(long j2) {
        b(j2, 1);
    }

    public synchronized void c() {
    }

    public String toString() {
        return y0.n0.F("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.f6708b), Integer.valueOf(this.f6709c), Integer.valueOf(this.f6710d), Integer.valueOf(this.f6711e), Integer.valueOf(this.f6712f), Integer.valueOf(this.f6713g), Integer.valueOf(this.f6714h), Integer.valueOf(this.f6715i), Integer.valueOf(this.f6716j), Long.valueOf(this.f6717k), Integer.valueOf(this.f6718l)});
    }
}
