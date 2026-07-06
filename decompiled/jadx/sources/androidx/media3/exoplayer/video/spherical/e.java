package androidx.media3.exoplayer.video.spherical;

import android.opengl.GLES20;
import android.util.Log;
import androidx.media3.common.util.GlUtil;
import androidx.media3.exoplayer.video.spherical.c;
import com.badlogic.gdx.graphics.GL20;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
final class e {

    /* renamed from: j, reason: collision with root package name */
    private static final float[] f7328j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    private static final float[] f7329k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f7330l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: m, reason: collision with root package name */
    private static final float[] f7331m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* renamed from: n, reason: collision with root package name */
    private static final float[] f7332n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private a f7333b;

    /* renamed from: c, reason: collision with root package name */
    private a f7334c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.media3.common.util.b f7335d;

    /* renamed from: e, reason: collision with root package name */
    private int f7336e;

    /* renamed from: f, reason: collision with root package name */
    private int f7337f;

    /* renamed from: g, reason: collision with root package name */
    private int f7338g;

    /* renamed from: h, reason: collision with root package name */
    private int f7339h;

    /* renamed from: i, reason: collision with root package name */
    private int f7340i;

    /* loaded from: classes.dex */
    private static class a {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final FloatBuffer f7341b;

        /* renamed from: c, reason: collision with root package name */
        private final FloatBuffer f7342c;

        /* renamed from: d, reason: collision with root package name */
        private final int f7343d;

        public a(c.b bVar) {
            this.a = bVar.a();
            this.f7341b = GlUtil.e(bVar.f7326c);
            this.f7342c = GlUtil.e(bVar.f7327d);
            int i4 = bVar.f7325b;
            if (i4 == 1) {
                this.f7343d = 5;
            } else if (i4 != 2) {
                this.f7343d = 4;
            } else {
                this.f7343d = 6;
            }
        }
    }

    public static boolean c(c cVar) {
        c.a aVar = cVar.a;
        c.a aVar2 = cVar.f7322b;
        return aVar.b() == 1 && aVar.a(0).a == 0 && aVar2.b() == 1 && aVar2.a(0).a == 0;
    }

    public void a(int i4, float[] fArr, boolean z4) {
        a aVar = z4 ? this.f7334c : this.f7333b;
        if (aVar == null) {
            return;
        }
        int i5 = this.a;
        GLES20.glUniformMatrix3fv(this.f7337f, 1, false, i5 == 1 ? z4 ? f7330l : f7329k : i5 == 2 ? z4 ? f7332n : f7331m : f7328j, 0);
        GLES20.glUniformMatrix4fv(this.f7336e, 1, false, fArr, 0);
        GLES20.glActiveTexture(GL20.GL_TEXTURE0);
        GLES20.glBindTexture(36197, i4);
        GLES20.glUniform1i(this.f7340i, 0);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e4) {
            Log.e("ProjectionRenderer", "Failed to bind uniforms", e4);
        }
        GLES20.glVertexAttribPointer(this.f7338g, 3, GL20.GL_FLOAT, false, 12, (Buffer) aVar.f7341b);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e5) {
            Log.e("ProjectionRenderer", "Failed to load position data", e5);
        }
        GLES20.glVertexAttribPointer(this.f7339h, 2, GL20.GL_FLOAT, false, 8, (Buffer) aVar.f7342c);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e6) {
            Log.e("ProjectionRenderer", "Failed to load texture data", e6);
        }
        GLES20.glDrawArrays(aVar.f7343d, 0, aVar.a);
        try {
            GlUtil.b();
        } catch (GlUtil.GlException e7) {
            Log.e("ProjectionRenderer", "Failed to render", e7);
        }
    }

    public void b() {
        try {
            androidx.media3.common.util.b bVar = new androidx.media3.common.util.b("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f7335d = bVar;
            this.f7336e = bVar.j("uMvpMatrix");
            this.f7337f = this.f7335d.j("uTexMatrix");
            this.f7338g = this.f7335d.e("aPosition");
            this.f7339h = this.f7335d.e("aTexCoords");
            this.f7340i = this.f7335d.j("uTexture");
        } catch (GlUtil.GlException e4) {
            Log.e("ProjectionRenderer", "Failed to initialize the program", e4);
        }
    }

    public void d(c cVar) {
        if (c(cVar)) {
            this.a = cVar.f7323c;
            a aVar = new a(cVar.a.a(0));
            this.f7333b = aVar;
            if (!cVar.f7324d) {
                aVar = new a(cVar.f7322b.a(0));
            }
            this.f7334c = aVar;
        }
    }
}
