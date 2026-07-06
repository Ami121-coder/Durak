package androidx.media3.common.util;

import android.opengl.GLES20;
import com.badlogic.gdx.graphics.GL20;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class b {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final a[] f5893b;

    /* renamed from: c, reason: collision with root package name */
    private final C0049b[] f5894c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f5895d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f5896e;

    /* loaded from: classes.dex */
    private static final class a {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        private final int f5897b;

        private a(String str, int i4) {
            this.a = str;
            this.f5897b = i4;
        }

        public static a a(int i4, int i5) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i4, GL20.GL_ACTIVE_ATTRIBUTE_MAX_LENGTH, iArr, 0);
            int i6 = iArr[0];
            byte[] bArr = new byte[i6];
            GLES20.glGetActiveAttrib(i4, i5, i6, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new a(str, b.f(i4, str));
        }
    }

    /* renamed from: androidx.media3.common.util.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0049b {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        private final int f5898b;

        /* renamed from: c, reason: collision with root package name */
        private final int f5899c;

        /* renamed from: d, reason: collision with root package name */
        private final float[] f5900d = new float[16];

        /* renamed from: e, reason: collision with root package name */
        private final int[] f5901e = new int[4];

        private C0049b(String str, int i4, int i5) {
            this.a = str;
            this.f5898b = i4;
            this.f5899c = i5;
        }

        public static C0049b a(int i4, int i5) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i4, GL20.GL_ACTIVE_UNIFORM_MAX_LENGTH, iArr, 0);
            int[] iArr2 = new int[1];
            int i6 = iArr[0];
            byte[] bArr = new byte[i6];
            GLES20.glGetActiveUniform(i4, i5, i6, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new C0049b(str, b.i(i4, str), iArr2[0]);
        }
    }

    public b(String str, String str2) {
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        GlUtil.b();
        d(glCreateProgram, GL20.GL_VERTEX_SHADER, str);
        d(glCreateProgram, GL20.GL_FRAGMENT_SHADER, str2);
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, GL20.GL_LINK_STATUS, iArr, 0);
        GlUtil.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram));
        GLES20.glUseProgram(glCreateProgram);
        this.f5895d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, GL20.GL_ACTIVE_ATTRIBUTES, iArr2, 0);
        this.f5893b = new a[iArr2[0]];
        for (int i4 = 0; i4 < iArr2[0]; i4++) {
            a a3 = a.a(this.a, i4);
            this.f5893b[i4] = a3;
            this.f5895d.put(a3.a, a3);
        }
        this.f5896e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.a, GL20.GL_ACTIVE_UNIFORMS, iArr3, 0);
        this.f5894c = new C0049b[iArr3[0]];
        for (int i5 = 0; i5 < iArr3[0]; i5++) {
            C0049b a5 = C0049b.a(this.a, i5);
            this.f5894c[i5] = a5;
            this.f5896e.put(a5.a, a5);
        }
        GlUtil.b();
    }

    private static void d(int i4, int i5, String str) {
        int glCreateShader = GLES20.glCreateShader(i5);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, GL20.GL_COMPILE_STATUS, iArr, 0);
        GlUtil.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i4, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        GlUtil.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i4, String str) {
        return GLES20.glGetAttribLocation(i4, str);
    }

    private int g(String str) {
        return f(this.a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i4 = 0; i4 < bArr.length; i4++) {
            if (bArr[i4] == 0) {
                return i4;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i4, String str) {
        return GLES20.glGetUniformLocation(i4, str);
    }

    public int e(String str) {
        int g4 = g(str);
        GLES20.glEnableVertexAttribArray(g4);
        GlUtil.b();
        return g4;
    }

    public int j(String str) {
        return i(this.a, str);
    }
}
