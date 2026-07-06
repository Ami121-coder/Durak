package androidx.media3.exoplayer.video.spherical;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.util.GlUtil;
import com.badlogic.gdx.graphics.GL20;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import t1.i;
import y0.f0;
import y0.n;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class g implements i, u1.a {

    /* renamed from: j, reason: collision with root package name */
    private int f7353j;

    /* renamed from: k, reason: collision with root package name */
    private SurfaceTexture f7354k;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f7357n;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f7345b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f7346c = new AtomicBoolean(true);

    /* renamed from: d, reason: collision with root package name */
    private final e f7347d = new e();

    /* renamed from: e, reason: collision with root package name */
    private final a f7348e = new a();

    /* renamed from: f, reason: collision with root package name */
    private final f0 f7349f = new f0();

    /* renamed from: g, reason: collision with root package name */
    private final f0 f7350g = new f0();

    /* renamed from: h, reason: collision with root package name */
    private final float[] f7351h = new float[16];

    /* renamed from: i, reason: collision with root package name */
    private final float[] f7352i = new float[16];

    /* renamed from: l, reason: collision with root package name */
    private volatile int f7355l = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f7356m = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(SurfaceTexture surfaceTexture) {
        this.f7345b.set(true);
    }

    private void g(byte[] bArr, int i4, long j2) {
        byte[] bArr2 = this.f7357n;
        int i5 = this.f7356m;
        this.f7357n = bArr;
        if (i4 == -1) {
            i4 = this.f7355l;
        }
        this.f7356m = i4;
        if (i5 == i4 && Arrays.equals(bArr2, this.f7357n)) {
            return;
        }
        byte[] bArr3 = this.f7357n;
        c a = bArr3 != null ? d.a(bArr3, this.f7356m) : null;
        if (a == null || !e.c(a)) {
            a = c.b(this.f7356m);
        }
        this.f7350g.a(j2, a);
    }

    @Override // t1.i
    public void a(long j2, long j4, androidx.media3.common.a aVar, MediaFormat mediaFormat) {
        this.f7349f.a(j4, Long.valueOf(j2));
        g(aVar.f5737y, aVar.f5738z, j4);
    }

    public void c(float[] fArr, boolean z4) {
        GLES20.glClear(GL20.GL_COLOR_BUFFER_BIT);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e4) {
            n.d("SceneRenderer", "Failed to draw a frame", e4);
        }
        if (this.f7345b.compareAndSet(true, false)) {
            ((SurfaceTexture) y0.a.e(this.f7354k)).updateTexImage();
            try {
                GlUtil.b();
            } catch (GlUtil.GlException e5) {
                n.d("SceneRenderer", "Failed to draw a frame", e5);
            }
            if (this.f7346c.compareAndSet(true, false)) {
                GlUtil.k(this.f7351h);
            }
            long timestamp = this.f7354k.getTimestamp();
            Long l4 = (Long) this.f7349f.g(timestamp);
            if (l4 != null) {
                this.f7348e.c(this.f7351h, l4.longValue());
            }
            c cVar = (c) this.f7350g.j(timestamp);
            if (cVar != null) {
                this.f7347d.d(cVar);
            }
        }
        Matrix.multiplyMM(this.f7352i, 0, fArr, 0, this.f7351h, 0);
        this.f7347d.a(this.f7353j, this.f7352i, z4);
    }

    public SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            GlUtil.b();
            this.f7347d.b();
            GlUtil.b();
            this.f7353j = GlUtil.f();
        } catch (GlUtil.GlException e4) {
            n.d("SceneRenderer", "Failed to initialize the renderer", e4);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f7353j);
        this.f7354k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: androidx.media3.exoplayer.video.spherical.f
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                g.this.e(surfaceTexture2);
            }
        });
        return this.f7354k;
    }

    public void f(int i4) {
        this.f7355l = i4;
    }

    @Override // u1.a
    public void onCameraMotion(long j2, float[] fArr) {
        this.f7348e.e(j2, fArr);
    }

    @Override // u1.a
    public void onCameraMotionReset() {
        this.f7349f.c();
        this.f7348e.d();
        this.f7346c.set(true);
    }
}
