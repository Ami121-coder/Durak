package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import androidx.media3.common.util.GlUtil;
import androidx.media3.exoplayer.video.spherical.b;
import androidx.media3.exoplayer.video.spherical.h;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import t1.i;

/* loaded from: classes.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f7290b;

    /* renamed from: c, reason: collision with root package name */
    private final SensorManager f7291c;

    /* renamed from: d, reason: collision with root package name */
    private final Sensor f7292d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.spherical.b f7293e;

    /* renamed from: f, reason: collision with root package name */
    private final Handler f7294f;

    /* renamed from: g, reason: collision with root package name */
    private final h f7295g;

    /* renamed from: h, reason: collision with root package name */
    private final g f7296h;

    /* renamed from: i, reason: collision with root package name */
    private SurfaceTexture f7297i;

    /* renamed from: j, reason: collision with root package name */
    private Surface f7298j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7299k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7300l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f7301m;

    /* loaded from: classes.dex */
    final class a implements GLSurfaceView.Renderer, h.a, b.a {

        /* renamed from: b, reason: collision with root package name */
        private final g f7302b;

        /* renamed from: e, reason: collision with root package name */
        private final float[] f7305e;

        /* renamed from: f, reason: collision with root package name */
        private final float[] f7306f;

        /* renamed from: g, reason: collision with root package name */
        private final float[] f7307g;

        /* renamed from: h, reason: collision with root package name */
        private float f7308h;

        /* renamed from: i, reason: collision with root package name */
        private float f7309i;

        /* renamed from: c, reason: collision with root package name */
        private final float[] f7303c = new float[16];

        /* renamed from: d, reason: collision with root package name */
        private final float[] f7304d = new float[16];

        /* renamed from: j, reason: collision with root package name */
        private final float[] f7310j = new float[16];

        /* renamed from: k, reason: collision with root package name */
        private final float[] f7311k = new float[16];

        public a(g gVar) {
            float[] fArr = new float[16];
            this.f7305e = fArr;
            float[] fArr2 = new float[16];
            this.f7306f = fArr2;
            float[] fArr3 = new float[16];
            this.f7307g = fArr3;
            this.f7302b = gVar;
            GlUtil.k(fArr);
            GlUtil.k(fArr2);
            GlUtil.k(fArr3);
            this.f7309i = 3.1415927f;
        }

        private float c(float f4) {
            if (f4 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / f4)) * 2.0d);
            }
            return 90.0f;
        }

        private void d() {
            Matrix.setRotateM(this.f7306f, 0, -this.f7308h, (float) Math.cos(this.f7309i), (float) Math.sin(this.f7309i), 0.0f);
        }

        @Override // androidx.media3.exoplayer.video.spherical.b.a
        public synchronized void a(float[] fArr, float f4) {
            float[] fArr2 = this.f7305e;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f7309i = -f4;
            d();
        }

        @Override // androidx.media3.exoplayer.video.spherical.h.a
        public synchronized void b(PointF pointF) {
            this.f7308h = pointF.y;
            d();
            Matrix.setRotateM(this.f7307g, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f7311k, 0, this.f7305e, 0, this.f7307g, 0);
                Matrix.multiplyMM(this.f7310j, 0, this.f7306f, 0, this.f7311k, 0);
            }
            Matrix.multiplyMM(this.f7304d, 0, this.f7303c, 0, this.f7310j, 0);
            this.f7302b.c(this.f7304d, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.h.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i4, int i5) {
            GLES20.glViewport(0, 0, i4, i5);
            float f4 = i4 / i5;
            Matrix.perspectiveM(this.f7303c, 0, c(f4), f4, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.f(this.f7302b.d());
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void A(Surface surface);

        void y(Surface surface);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7290b = new CopyOnWriteArrayList();
        this.f7294f = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) y0.a.e(context.getSystemService("sensor"));
        this.f7291c = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f7292d = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        g gVar = new g();
        this.f7296h = gVar;
        a aVar = new a(gVar);
        h hVar = new h(context, aVar, 25.0f);
        this.f7295g = hVar;
        this.f7293e = new androidx.media3.exoplayer.video.spherical.b(((WindowManager) y0.a.e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), hVar, aVar);
        this.f7299k = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        Surface surface = this.f7298j;
        if (surface != null) {
            Iterator it = this.f7290b.iterator();
            while (it.hasNext()) {
                ((b) it.next()).y(surface);
            }
        }
        g(this.f7297i, surface);
        this.f7297i = null;
        this.f7298j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.f7297i;
        Surface surface = this.f7298j;
        Surface surface2 = new Surface(surfaceTexture);
        this.f7297i = surfaceTexture;
        this.f7298j = surface2;
        Iterator it = this.f7290b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).A(surface2);
        }
        g(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(SurfaceTexture surfaceTexture) {
        this.f7294f.post(new u1.d(this, surfaceTexture));
    }

    private static void g(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void i() {
        boolean z4 = this.f7299k && this.f7300l;
        Sensor sensor = this.f7292d;
        if (sensor == null || z4 == this.f7301m) {
            return;
        }
        if (z4) {
            this.f7291c.registerListener(this.f7293e, sensor, 0);
        } else {
            this.f7291c.unregisterListener(this.f7293e);
        }
        this.f7301m = z4;
    }

    public u1.a getCameraMotionListener() {
        return this.f7296h;
    }

    public i getVideoFrameMetadataListener() {
        return this.f7296h;
    }

    public Surface getVideoSurface() {
        return this.f7298j;
    }

    public void h(b bVar) {
        this.f7290b.remove(bVar);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f7294f.post(new u1.c(this));
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f7300l = false;
        i();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f7300l = true;
        i();
    }

    public void setDefaultStereoMode(int i4) {
        this.f7296h.f(i4);
    }

    public void setUseSensorRotation(boolean z4) {
        this.f7299k = z4;
        i();
    }
}
