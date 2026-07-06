package androidx.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.app.b0;
import androidx.media3.common.util.GlUtil;
import com.badlogic.gdx.graphics.GL20;
import d1.j;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements t1.h {

    /* renamed from: b, reason: collision with root package name */
    private final a f7189b;

    /* loaded from: classes.dex */
    private static final class a implements GLSurfaceView.Renderer {

        /* renamed from: k, reason: collision with root package name */
        private static final float[] f7190k = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* renamed from: l, reason: collision with root package name */
        private static final float[] f7191l = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* renamed from: m, reason: collision with root package name */
        private static final float[] f7192m = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* renamed from: n, reason: collision with root package name */
        private static final String[] f7193n = {"y_tex", "u_tex", "v_tex"};

        /* renamed from: o, reason: collision with root package name */
        private static final FloatBuffer f7194o = GlUtil.e(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        /* renamed from: b, reason: collision with root package name */
        private final GLSurfaceView f7195b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f7196c = new int[3];

        /* renamed from: d, reason: collision with root package name */
        private final int[] f7197d = new int[3];

        /* renamed from: e, reason: collision with root package name */
        private final int[] f7198e = new int[3];

        /* renamed from: f, reason: collision with root package name */
        private final int[] f7199f = new int[3];

        /* renamed from: g, reason: collision with root package name */
        private final AtomicReference f7200g = new AtomicReference();

        /* renamed from: h, reason: collision with root package name */
        private final FloatBuffer[] f7201h = new FloatBuffer[3];

        /* renamed from: i, reason: collision with root package name */
        private androidx.media3.common.util.b f7202i;

        /* renamed from: j, reason: collision with root package name */
        private int f7203j;

        public a(GLSurfaceView gLSurfaceView) {
            this.f7195b = gLSurfaceView;
            for (int i4 = 0; i4 < 3; i4++) {
                int[] iArr = this.f7198e;
                this.f7199f[i4] = -1;
                iArr[i4] = -1;
            }
        }

        private void b() {
            try {
                GLES20.glGenTextures(3, this.f7196c, 0);
                for (int i4 = 0; i4 < 3; i4++) {
                    GLES20.glUniform1i(this.f7202i.j(f7193n[i4]), i4);
                    GLES20.glActiveTexture(GL20.GL_TEXTURE0 + i4);
                    GlUtil.a(GL20.GL_TEXTURE_2D, this.f7196c[i4], GL20.GL_LINEAR);
                }
                GlUtil.b();
            } catch (GlUtil.GlException e4) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures", e4);
            }
        }

        public void a(j jVar) {
            b0.a(this.f7200g.getAndSet(jVar));
            this.f7195b.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            b0.a(this.f7200g.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i4, int i5) {
            GLES20.glViewport(0, 0, i4, i5);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                androidx.media3.common.util.b bVar = new androidx.media3.common.util.b("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f7202i = bVar;
                GLES20.glVertexAttribPointer(bVar.e("in_pos"), 2, GL20.GL_FLOAT, false, 0, (Buffer) f7194o);
                this.f7197d[0] = this.f7202i.e("in_tc_y");
                this.f7197d[1] = this.f7202i.e("in_tc_u");
                this.f7197d[2] = this.f7202i.e("in_tc_v");
                this.f7203j = this.f7202i.j("mColorConversion");
                GlUtil.b();
                b();
                GlUtil.b();
            } catch (GlUtil.GlException e4) {
                Log.e("VideoDecoderGLSV", "Failed to set up the textures and program", e4);
            }
        }
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f7189b = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public t1.h getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(j jVar) {
        this.f7189b.a(jVar);
    }
}
