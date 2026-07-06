package com.badlogic.gdx.backends.android.surfaceview;

import android.opengl.GLSurfaceView;
import android.util.Log;
import com.google.android.play.core.common.Application;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes.dex */
public class GdxEglConfigChooser implements GLSurfaceView.EGLConfigChooser {
    public static final int EGL_COVERAGE_BUFFERS_NV = 12512;
    public static final int EGL_COVERAGE_SAMPLES_NV = 12513;
    private static final int EGL_OPENGL_ES2_BIT = 4;
    private static final String TAG = Application.s("շ");
    protected int mAlphaSize;
    protected int mBlueSize;
    protected int mDepthSize;
    protected int mGreenSize;
    protected int mNumSamples;
    protected int mRedSize;
    protected int mStencilSize;
    private int[] mValue = new int[1];
    protected final int[] mConfigAttribs = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    public GdxEglConfigChooser(int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.mRedSize = i4;
        this.mGreenSize = i5;
        this.mBlueSize = i6;
        this.mAlphaSize = i7;
        this.mDepthSize = i8;
        this.mStencilSize = i9;
        this.mNumSamples = i10;
    }

    private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i4, int i5) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i4, this.mValue) ? this.mValue[0] : i5;
    }

    private void printConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        int[] iArr = {12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, 12354, EGL_COVERAGE_BUFFERS_NV, EGL_COVERAGE_SAMPLES_NV};
        String[] strArr = {Application.s("Օ"), Application.s("Ֆ"), Application.s("\u0557"), Application.s("\u0558"), Application.s("ՙ"), Application.s("՚"), Application.s("՛"), Application.s("՜"), Application.s("՝"), Application.s("՞"), Application.s("՟"), Application.s("ՠ"), Application.s("ա"), Application.s("բ"), Application.s("գ"), Application.s("դ"), Application.s("ե"), Application.s("զ"), Application.s("է"), Application.s("ը"), Application.s("թ"), Application.s("ժ"), Application.s("ի"), Application.s("լ"), Application.s("խ"), Application.s("ծ"), Application.s("կ"), Application.s("հ"), Application.s("ձ"), Application.s("ղ"), Application.s("ճ"), Application.s("մ"), Application.s("յ"), Application.s("Փ"), Application.s("Ք")};
        int[] iArr2 = new int[1];
        for (int i4 = 0; i4 < 35; i4++) {
            int i5 = iArr[i4];
            String str = strArr[i4];
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i5, iArr2)) {
                Log.w(Application.s("շ"), String.format(Application.s("ն"), str, Integer.valueOf(iArr2[0])));
            } else {
                egl10.eglGetError();
            }
        }
    }

    private void printConfigs(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        int length = eGLConfigArr.length;
        String format = String.format(Application.s("ո"), Integer.valueOf(length));
        String s4 = Application.s("շ");
        Log.w(s4, format);
        for (int i4 = 0; i4 < length; i4++) {
            Log.w(s4, String.format(Application.s("չ"), Integer.valueOf(i4)));
            printConfig(egl10, eGLDisplay, eGLConfigArr[i4]);
        }
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplay, this.mConfigAttribs, null, 0, iArr);
        int i4 = iArr[0];
        if (i4 <= 0) {
            throw new IllegalArgumentException(Application.s("պ"));
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i4];
        egl10.eglChooseConfig(eGLDisplay, this.mConfigAttribs, eGLConfigArr, i4, iArr);
        return chooseConfig(egl10, eGLDisplay, eGLConfigArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e4, code lost:
    
        if (r5 == r19.mAlphaSize) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public javax.microedition.khronos.egl.EGLConfig chooseConfig(javax.microedition.khronos.egl.EGL10 r20, javax.microedition.khronos.egl.EGLDisplay r21, javax.microedition.khronos.egl.EGLConfig[] r22) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.backends.android.surfaceview.GdxEglConfigChooser.chooseConfig(javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLDisplay, javax.microedition.khronos.egl.EGLConfig[]):javax.microedition.khronos.egl.EGLConfig");
    }
}
