package com.badlogic.gdx;

import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.GL32;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.glutils.GLVersion;

/* loaded from: classes.dex */
public interface Graphics {

    /* loaded from: classes.dex */
    public static class BufferFormat {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f8763b;
        public final boolean coverageSampling;
        public final int depth;

        /* renamed from: g, reason: collision with root package name */
        public final int f8764g;

        /* renamed from: r, reason: collision with root package name */
        public final int f8765r;
        public final int samples;
        public final int stencil;

        public BufferFormat(int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z4) {
            this.f8765r = i4;
            this.f8764g = i5;
            this.f8763b = i6;
            this.a = i7;
            this.depth = i8;
            this.stencil = i9;
            this.samples = i10;
            this.coverageSampling = z4;
        }

        public String toString() {
            return com.google.android.play.core.common.Application.s("̽") + this.f8765r + com.google.android.play.core.common.Application.s("̾") + this.f8764g + com.google.android.play.core.common.Application.s("̿") + this.f8763b + com.google.android.play.core.common.Application.s("̀") + this.a + com.google.android.play.core.common.Application.s("́") + this.depth + com.google.android.play.core.common.Application.s("͂") + this.stencil + com.google.android.play.core.common.Application.s("̓") + this.samples + com.google.android.play.core.common.Application.s("̈́") + this.coverageSampling;
        }
    }

    /* loaded from: classes.dex */
    public static class DisplayMode {
        public final int bitsPerPixel;
        public final int height;
        public final int refreshRate;
        public final int width;

        /* JADX INFO: Access modifiers changed from: protected */
        public DisplayMode(int i4, int i5, int i6, int i7) {
            this.width = i4;
            this.height = i5;
            this.refreshRate = i6;
            this.bitsPerPixel = i7;
        }

        public String toString() {
            return this.width + com.google.android.play.core.common.Application.s("ͅ") + this.height + com.google.android.play.core.common.Application.s("͆") + this.bitsPerPixel + com.google.android.play.core.common.Application.s("͇") + this.refreshRate;
        }
    }

    /* loaded from: classes.dex */
    public enum GraphicsType {
        AndroidGL,
        LWJGL,
        WebGL,
        iOSGL,
        JGLFW,
        Mock,
        LWJGL3
    }

    /* loaded from: classes.dex */
    public static class Monitor {
        public final String name;
        public final int virtualX;
        public final int virtualY;

        /* JADX INFO: Access modifiers changed from: protected */
        public Monitor(int i4, int i5, String str) {
            this.virtualX = i4;
            this.virtualY = i5;
            this.name = str;
        }
    }

    int getBackBufferHeight();

    float getBackBufferScale();

    int getBackBufferWidth();

    BufferFormat getBufferFormat();

    float getDeltaTime();

    float getDensity();

    DisplayMode getDisplayMode();

    DisplayMode getDisplayMode(Monitor monitor);

    DisplayMode[] getDisplayModes();

    DisplayMode[] getDisplayModes(Monitor monitor);

    long getFrameId();

    int getFramesPerSecond();

    GL20 getGL20();

    GL30 getGL30();

    GL31 getGL31();

    GL32 getGL32();

    GLVersion getGLVersion();

    int getHeight();

    Monitor getMonitor();

    Monitor[] getMonitors();

    float getPpcX();

    float getPpcY();

    float getPpiX();

    float getPpiY();

    Monitor getPrimaryMonitor();

    @Deprecated
    float getRawDeltaTime();

    int getSafeInsetBottom();

    int getSafeInsetLeft();

    int getSafeInsetRight();

    int getSafeInsetTop();

    GraphicsType getType();

    int getWidth();

    boolean isContinuousRendering();

    boolean isFullscreen();

    boolean isGL30Available();

    boolean isGL31Available();

    boolean isGL32Available();

    Cursor newCursor(Pixmap pixmap, int i4, int i5);

    void requestRendering();

    void setContinuousRendering(boolean z4);

    void setCursor(Cursor cursor);

    void setForegroundFPS(int i4);

    boolean setFullscreenMode(DisplayMode displayMode);

    void setGL20(GL20 gl20);

    void setGL30(GL30 gl30);

    void setGL31(GL31 gl31);

    void setGL32(GL32 gl32);

    void setResizable(boolean z4);

    void setSystemCursor(Cursor.SystemCursor systemCursor);

    void setTitle(String str);

    void setUndecorated(boolean z4);

    void setVSync(boolean z4);

    boolean setWindowedMode(int i4, int i5);

    boolean supportsDisplayModeChange();

    boolean supportsExtension(String str);
}
