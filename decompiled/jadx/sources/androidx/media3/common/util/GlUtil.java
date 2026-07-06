package androidx.media3.common.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import com.badlogic.gdx.graphics.GL20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import y0.n0;

/* loaded from: classes.dex */
public abstract class GlUtil {
    public static final int[] a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f5882b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f5883c = {12445, 13120, 12344, 12344};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f5884d = {12445, 13632, 12344, 12344};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f5885e = {12344};

    /* loaded from: classes.dex */
    public static final class GlException extends Exception {
        public GlException(String str) {
            super(str);
        }
    }

    public static void a(int i4, int i5, int i6) {
        GLES20.glBindTexture(i4, i5);
        b();
        GLES20.glTexParameteri(i4, GL20.GL_TEXTURE_MAG_FILTER, i6);
        b();
        GLES20.glTexParameteri(i4, GL20.GL_TEXTURE_MIN_FILTER, i6);
        b();
        GLES20.glTexParameteri(i4, GL20.GL_TEXTURE_WRAP_S, GL20.GL_CLAMP_TO_EDGE);
        b();
        GLES20.glTexParameteri(i4, GL20.GL_TEXTURE_WRAP_T, GL20.GL_CLAMP_TO_EDGE);
        b();
    }

    public static void b() {
        StringBuilder sb = new StringBuilder();
        boolean z4 = false;
        while (true) {
            int glGetError = GLES20.glGetError();
            if (glGetError == 0) {
                break;
            }
            if (z4) {
                sb.append('\n');
            }
            String gluErrorString = GLU.gluErrorString(glGetError);
            if (gluErrorString == null) {
                gluErrorString = "error code: 0x" + Integer.toHexString(glGetError);
            }
            sb.append("glError: ");
            sb.append(gluErrorString);
            z4 = true;
        }
        if (z4) {
            throw new GlException(sb.toString());
        }
    }

    public static void c(boolean z4, String str) {
        if (!z4) {
            throw new GlException(str);
        }
    }

    private static FloatBuffer d(int i4) {
        return ByteBuffer.allocateDirect(i4 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static FloatBuffer e(float[] fArr) {
        return (FloatBuffer) d(fArr.length).put(fArr).flip();
    }

    public static int f() {
        int g4 = g();
        a(36197, g4, GL20.GL_LINEAR);
        return g4;
    }

    public static int g() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b();
        return iArr[0];
    }

    private static boolean h(String str) {
        String eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        return eglQueryString != null && eglQueryString.contains(str);
    }

    public static boolean i(Context context) {
        int i4 = n0.a;
        if (i4 < 24) {
            return false;
        }
        if (i4 < 26 && ("samsung".equals(n0.c) || "XT1650".equals(n0.d))) {
            return false;
        }
        if (i4 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return h("EGL_EXT_protected_content");
        }
        return false;
    }

    public static boolean j() {
        return h("EGL_KHR_surfaceless_context");
    }

    public static void k(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
