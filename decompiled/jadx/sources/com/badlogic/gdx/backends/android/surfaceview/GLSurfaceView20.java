package com.badlogic.gdx.backends.android.surfaceview;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.backends.android.DefaultAndroidInput;
import com.badlogic.gdx.backends.android.surfaceview.ResolutionStrategy;
import com.google.android.play.core.common.Application;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes.dex */
public class GLSurfaceView20 extends GLSurfaceView {
    private static final boolean DEBUG = false;
    static String TAG = Application.s("Ҙ");
    static int targetGLESVersion;
    public Input.OnscreenKeyboardType onscreenKeyboardType;
    final ResolutionStrategy resolutionStrategy;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ConfigChooser implements GLSurfaceView.EGLConfigChooser {
        private static int EGL_OPENGL_ES2_BIT = 4;
        private static int[] s_configAttribs2 = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
        protected int mAlphaSize;
        protected int mBlueSize;
        protected int mDepthSize;
        protected int mGreenSize;
        protected int mRedSize;
        protected int mStencilSize;
        private int[] mValue = new int[1];

        public ConfigChooser(int i4, int i5, int i6, int i7, int i8, int i9) {
            this.mRedSize = i4;
            this.mGreenSize = i5;
            this.mBlueSize = i6;
            this.mAlphaSize = i7;
            this.mDepthSize = i8;
            this.mStencilSize = i9;
        }

        private int findConfigAttrib(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i4, int i5) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i4, this.mValue) ? this.mValue[0] : i5;
        }

        private void printConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12320, 12321, 12322, 12323, 12324, 12325, 12326, 12327, 12328, 12329, 12330, 12331, 12332, 12333, 12334, 12335, 12336, 12337, 12338, 12339, 12340, 12343, 12342, 12341, 12345, 12346, 12347, 12348, 12349, 12350, 12351, 12352, 12354};
            String[] strArr = {Application.s("ԩ"), Application.s("Ԫ"), Application.s("ԫ"), Application.s("Ԭ"), Application.s("ԭ"), Application.s("Ԯ"), Application.s("ԯ"), Application.s("\u0530"), Application.s("Ա"), Application.s("Բ"), Application.s("Գ"), Application.s("Դ"), Application.s("Ե"), Application.s("Զ"), Application.s("Է"), Application.s("Ը"), Application.s("Թ"), Application.s("Ժ"), Application.s("Ի"), Application.s("Լ"), Application.s("Խ"), Application.s("Ծ"), Application.s("Կ"), Application.s("Հ"), Application.s("Ձ"), Application.s("Ղ"), Application.s("Ճ"), Application.s("Մ"), Application.s("Յ"), Application.s("Ն"), Application.s("Շ"), Application.s("ԧ"), Application.s("Ԩ")};
            int[] iArr2 = new int[1];
            for (int i4 = 0; i4 < 33; i4++) {
                int i5 = iArr[i4];
                String str = strArr[i4];
                if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i5, iArr2)) {
                    Log.w(GLSurfaceView20.TAG, String.format(Application.s("Ո"), str, Integer.valueOf(iArr2[0])));
                }
                do {
                } while (egl10.eglGetError() != 12288);
            }
        }

        private void printConfigs(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            Log.w(GLSurfaceView20.TAG, String.format(Application.s("Չ"), Integer.valueOf(length)));
            for (int i4 = 0; i4 < length; i4++) {
                Log.w(GLSurfaceView20.TAG, String.format(Application.s("Պ"), Integer.valueOf(i4)));
                printConfig(egl10, eGLDisplay, eGLConfigArr[i4]);
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            egl10.eglChooseConfig(eGLDisplay, s_configAttribs2, null, 0, iArr);
            int i4 = iArr[0];
            if (i4 <= 0) {
                throw new IllegalArgumentException(Application.s("Ջ"));
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i4];
            egl10.eglChooseConfig(eGLDisplay, s_configAttribs2, eGLConfigArr, i4, iArr);
            return chooseConfig(egl10, eGLDisplay, eGLConfigArr);
        }

        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int findConfigAttrib = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int findConfigAttrib2 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (findConfigAttrib >= this.mDepthSize && findConfigAttrib2 >= this.mStencilSize) {
                    int findConfigAttrib3 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int findConfigAttrib4 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int findConfigAttrib5 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int findConfigAttrib6 = findConfigAttrib(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (findConfigAttrib3 == this.mRedSize && findConfigAttrib4 == this.mGreenSize && findConfigAttrib5 == this.mBlueSize && findConfigAttrib6 == this.mAlphaSize) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ContextFactory implements GLSurfaceView.EGLContextFactory {
        private static int EGL_CONTEXT_CLIENT_VERSION = 12440;

        ContextFactory() {
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            Log.w(GLSurfaceView20.TAG, Application.s("Ռ") + GLSurfaceView20.targetGLESVersion + Application.s("Ս"));
            StringBuilder sb = new StringBuilder();
            sb.append(Application.s("Վ"));
            sb.append(GLSurfaceView20.targetGLESVersion);
            GLSurfaceView20.checkEglError(sb.toString(), egl10);
            EGLContext eglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{EGL_CONTEXT_CLIENT_VERSION, GLSurfaceView20.targetGLESVersion, 12344});
            if ((!GLSurfaceView20.checkEglError(Application.s("Տ") + GLSurfaceView20.targetGLESVersion, egl10) || eglCreateContext == null) && GLSurfaceView20.targetGLESVersion > 2) {
                Log.w(GLSurfaceView20.TAG, Application.s("Ր"));
                GLSurfaceView20.targetGLESVersion = 2;
                return createContext(egl10, eGLDisplay, eGLConfig);
            }
            Log.w(GLSurfaceView20.TAG, Application.s("Ց") + GLSurfaceView20.targetGLESVersion + Application.s("Ւ"));
            return eglCreateContext;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    public GLSurfaceView20(Context context, ResolutionStrategy resolutionStrategy) {
        this(context, resolutionStrategy, 2);
    }

    public GLSurfaceView20(Context context, ResolutionStrategy resolutionStrategy, int i4) {
        super(context);
        this.onscreenKeyboardType = Input.OnscreenKeyboardType.Default;
        targetGLESVersion = i4;
        this.resolutionStrategy = resolutionStrategy;
        init(false, 16, 0);
    }

    public GLSurfaceView20(Context context, boolean z4, int i4, int i5, ResolutionStrategy resolutionStrategy) {
        super(context);
        this.onscreenKeyboardType = Input.OnscreenKeyboardType.Default;
        this.resolutionStrategy = resolutionStrategy;
        init(z4, i4, i5);
    }

    static boolean checkEglError(String str, EGL10 egl10) {
        boolean z4 = true;
        while (true) {
            int eglGetError = egl10.eglGetError();
            if (eglGetError == 12288) {
                return z4;
            }
            Log.e(TAG, String.format(Application.s("ҙ"), str, Integer.valueOf(eglGetError)));
            z4 = false;
        }
    }

    private void init(boolean z4, int i4, int i5) {
        if (z4) {
            getHolder().setFormat(-3);
        }
        setEGLContextFactory(new ContextFactory());
        setEGLConfigChooser(z4 ? new ConfigChooser(8, 8, 8, 8, i4, i5) : new ConfigChooser(8, 8, 8, 0, i4, i5));
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            editorInfo.imeOptions |= 268435456;
            editorInfo.inputType = DefaultAndroidInput.getAndroidInputType(this.onscreenKeyboardType, true);
        }
        return new BaseInputConnection(this, false) { // from class: com.badlogic.gdx.backends.android.surfaceview.GLSurfaceView20.1
            private void sendDownUpKeyEventForBackwardCompatibility(int i4) {
                long uptimeMillis = SystemClock.uptimeMillis();
                super.sendKeyEvent(new KeyEvent(uptimeMillis, uptimeMillis, 0, i4, 0, 0, -1, 0, 6));
                super.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), uptimeMillis, 1, i4, 0, 0, -1, 0, 6));
            }

            @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
            public boolean deleteSurroundingText(int i4, int i5) {
                if (i4 != 1 || i5 != 0) {
                    return super.deleteSurroundingText(i4, i5);
                }
                sendDownUpKeyEventForBackwardCompatibility(67);
                return true;
            }
        };
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i4, int i5) {
        ResolutionStrategy.MeasuredDimension calcMeasures = this.resolutionStrategy.calcMeasures(i4, i5);
        setMeasuredDimension(calcMeasures.width, calcMeasures.height);
    }
}
