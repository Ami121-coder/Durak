package u1;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.n;
import androidx.media3.exoplayer.r2;
import androidx.media3.exoplayer.source.r;
import java.nio.ByteBuffer;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class b extends n {

    /* renamed from: s, reason: collision with root package name */
    private final DecoderInputBuffer f13736s;

    /* renamed from: t, reason: collision with root package name */
    private final b0 f13737t;

    /* renamed from: u, reason: collision with root package name */
    private long f13738u;

    /* renamed from: v, reason: collision with root package name */
    private a f13739v;

    /* renamed from: w, reason: collision with root package name */
    private long f13740w;

    public b() {
        super(6);
        this.f13736s = new DecoderInputBuffer(1);
        this.f13737t = new b0();
    }

    private float[] a0(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.f13737t.S(byteBuffer.array(), byteBuffer.limit());
        this.f13737t.U(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i4 = 0; i4 < 3; i4++) {
            fArr[i4] = Float.intBitsToFloat(this.f13737t.u());
        }
        return fArr;
    }

    private void b0() {
        a aVar = this.f13739v;
        if (aVar != null) {
            aVar.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.n
    protected void M() {
        b0();
    }

    @Override // androidx.media3.exoplayer.n
    protected void P(long j2, boolean z4) {
        this.f13740w = Long.MIN_VALUE;
        b0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.n
    public void V(androidx.media3.common.a[] aVarArr, long j2, long j4, r.b bVar) {
        this.f13738u = j4;
    }

    @Override // androidx.media3.exoplayer.s2
    public int a(androidx.media3.common.a aVar) {
        return "application/x-camera-motion".equals(aVar.f5726n) ? r2.a(4) : r2.a(0);
    }

    @Override // androidx.media3.exoplayer.q2
    public void e(long j2, long j4) {
        while (!h() && this.f13740w < 100000 + j2) {
            this.f13736s.g();
            if (X(G(), this.f13736s, 0) != -4 || this.f13736s.j()) {
                return;
            }
            long j5 = this.f13736s.f6055g;
            this.f13740w = j5;
            boolean z4 = j5 < I();
            if (this.f13739v != null && !z4) {
                this.f13736s.q();
                float[] a02 = a0((ByteBuffer) n0.h(this.f13736s.f6053e));
                if (a02 != null) {
                    ((a) n0.h(this.f13739v)).onCameraMotion(this.f13740w - this.f13738u, a02);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // androidx.media3.exoplayer.n, androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
        if (i4 == 8) {
            this.f13739v = (a) obj;
        } else {
            super.handleMessage(i4, obj);
        }
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isEnded() {
        return h();
    }

    @Override // androidx.media3.exoplayer.q2
    public boolean isReady() {
        return true;
    }
}
