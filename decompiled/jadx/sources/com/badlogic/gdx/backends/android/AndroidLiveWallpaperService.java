package com.badlogic.gdx.backends.android;

import android.app.WallpaperColors;
import android.os.Build;
import android.os.Bundle;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.WindowManager;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class AndroidLiveWallpaperService extends WallpaperService {
    static boolean DEBUG;
    static final String TAG = Application.s("Ӎ");
    protected int viewFormat;
    protected int viewHeight;
    protected int viewWidth;
    protected volatile AndroidLiveWallpaper app = null;
    protected SurfaceHolder.Callback view = null;
    protected int engines = 0;
    protected int visibleEngines = 0;
    protected volatile AndroidWallpaperEngine linkedEngine = null;
    protected volatile boolean isPreviewNotified = false;
    protected volatile boolean notifiedPreviewState = false;
    volatile int[] sync = new int[0];

    /* loaded from: classes.dex */
    public class AndroidWallpaperEngine extends WallpaperService.Engine {
        protected int engineFormat;
        protected int engineHeight;
        protected boolean engineIsVisible;
        protected int engineWidth;
        boolean iconDropConsumed;
        boolean offsetsConsumed;
        int xIconDrop;
        float xOffset;
        float xOffsetStep;
        int xPixelOffset;
        int yIconDrop;
        float yOffset;
        float yOffsetStep;
        int yPixelOffset;

        public AndroidWallpaperEngine() {
            super(AndroidLiveWallpaperService.this);
            this.engineIsVisible = false;
            this.iconDropConsumed = true;
            this.offsetsConsumed = true;
            this.xOffset = 0.0f;
            this.yOffset = 0.0f;
            this.xOffsetStep = 0.0f;
            this.yOffsetStep = 0.0f;
            this.xPixelOffset = 0;
            this.yPixelOffset = 0;
            if (AndroidLiveWallpaperService.DEBUG) {
                Log.d(Application.s("Ҫ"), Application.s("ҩ") + hashCode());
            }
        }

        private void notifySurfaceChanged(int i4, int i5, int i6, boolean z4) {
            String s4 = Application.s("Ҫ");
            if (!z4) {
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (i4 == androidLiveWallpaperService.viewFormat && i5 == androidLiveWallpaperService.viewWidth && i6 == androidLiveWallpaperService.viewHeight) {
                    if (AndroidLiveWallpaperService.DEBUG) {
                        Log.d(s4, Application.s("ҫ"));
                        return;
                    }
                    return;
                }
            }
            this.engineFormat = i4;
            this.engineWidth = i5;
            this.engineHeight = i6;
            if (AndroidLiveWallpaperService.this.linkedEngine != this) {
                if (AndroidLiveWallpaperService.DEBUG) {
                    Log.d(s4, Application.s("Ҭ"));
                    return;
                }
                return;
            }
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService2.viewFormat = this.engineFormat;
            androidLiveWallpaperService2.viewWidth = this.engineWidth;
            androidLiveWallpaperService2.viewHeight = this.engineHeight;
            SurfaceHolder.Callback callback = androidLiveWallpaperService2.view;
            SurfaceHolder surfaceHolder = getSurfaceHolder();
            AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
            callback.surfaceChanged(surfaceHolder, androidLiveWallpaperService3.viewFormat, androidLiveWallpaperService3.viewWidth, androidLiveWallpaperService3.viewHeight);
        }

        private void notifyVisibilityChanged(boolean z4) {
            if (this.engineIsVisible == z4) {
                if (AndroidLiveWallpaperService.DEBUG) {
                    Log.d(Application.s("Ҫ"), Application.s("ҭ"));
                }
            } else {
                this.engineIsVisible = z4;
                if (z4) {
                    onResume();
                } else {
                    onPause();
                }
            }
        }

        protected void notifyIconDropped() {
            if (AndroidLiveWallpaperService.this.linkedEngine == this && (AndroidLiveWallpaperService.this.app.listener instanceof AndroidWallpaperListener) && !this.iconDropConsumed) {
                this.iconDropConsumed = true;
                AndroidLiveWallpaperService.this.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.AndroidLiveWallpaperService.AndroidWallpaperEngine.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AndroidWallpaperEngine androidWallpaperEngine;
                        boolean z4;
                        synchronized (AndroidLiveWallpaperService.this.sync) {
                            AndroidWallpaperEngine androidWallpaperEngine2 = AndroidLiveWallpaperService.this.linkedEngine;
                            androidWallpaperEngine = AndroidWallpaperEngine.this;
                            z4 = androidWallpaperEngine2 == androidWallpaperEngine;
                        }
                        if (z4) {
                            AndroidWallpaperListener androidWallpaperListener = (AndroidWallpaperListener) AndroidLiveWallpaperService.this.app.listener;
                            AndroidWallpaperEngine androidWallpaperEngine3 = AndroidWallpaperEngine.this;
                            androidWallpaperListener.iconDropped(androidWallpaperEngine3.xIconDrop, androidWallpaperEngine3.yIconDrop);
                        }
                    }
                });
            }
        }

        protected void notifyOffsetsChanged() {
            if (AndroidLiveWallpaperService.this.linkedEngine == this && (AndroidLiveWallpaperService.this.app.listener instanceof AndroidWallpaperListener) && !this.offsetsConsumed) {
                this.offsetsConsumed = true;
                AndroidLiveWallpaperService.this.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.AndroidLiveWallpaperService.AndroidWallpaperEngine.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AndroidWallpaperEngine androidWallpaperEngine;
                        boolean z4;
                        synchronized (AndroidLiveWallpaperService.this.sync) {
                            AndroidWallpaperEngine androidWallpaperEngine2 = AndroidLiveWallpaperService.this.linkedEngine;
                            androidWallpaperEngine = AndroidWallpaperEngine.this;
                            z4 = androidWallpaperEngine2 == androidWallpaperEngine;
                        }
                        if (z4) {
                            AndroidWallpaperListener androidWallpaperListener = (AndroidWallpaperListener) AndroidLiveWallpaperService.this.app.listener;
                            AndroidWallpaperEngine androidWallpaperEngine3 = AndroidWallpaperEngine.this;
                            androidWallpaperListener.offsetChange(androidWallpaperEngine3.xOffset, androidWallpaperEngine3.yOffset, androidWallpaperEngine3.xOffsetStep, androidWallpaperEngine3.yOffsetStep, androidWallpaperEngine3.xPixelOffset, androidWallpaperEngine3.yPixelOffset);
                        }
                    }
                });
            }
        }

        protected void notifyPreviewState() {
            if (AndroidLiveWallpaperService.this.linkedEngine == this && (AndroidLiveWallpaperService.this.app.listener instanceof AndroidWallpaperListener)) {
                final boolean isPreview = AndroidLiveWallpaperService.this.linkedEngine.isPreview();
                AndroidLiveWallpaperService.this.app.postRunnable(new Runnable() { // from class: com.badlogic.gdx.backends.android.AndroidLiveWallpaperService.AndroidWallpaperEngine.3
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z4;
                        AndroidLiveWallpaper androidLiveWallpaper;
                        synchronized (AndroidLiveWallpaperService.this.sync) {
                            try {
                                if (AndroidLiveWallpaperService.this.isPreviewNotified && AndroidLiveWallpaperService.this.notifiedPreviewState == isPreview) {
                                    z4 = false;
                                }
                                AndroidLiveWallpaperService.this.notifiedPreviewState = isPreview;
                                AndroidLiveWallpaperService.this.isPreviewNotified = true;
                                z4 = true;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (!z4 || (androidLiveWallpaper = AndroidLiveWallpaperService.this.app) == null) {
                            return;
                        }
                        ((AndroidWallpaperListener) androidLiveWallpaper.listener).previewStateChange(isPreview);
                    }
                });
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public Bundle onCommand(String str, int i4, int i5, int i6, Bundle bundle, boolean z4) {
            if (AndroidLiveWallpaperService.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ү"));
                sb.append(str);
                String s4 = Application.s("ү");
                sb.append(s4);
                sb.append(i4);
                sb.append(s4);
                sb.append(i5);
                sb.append(s4);
                sb.append(i6);
                sb.append(s4);
                sb.append(bundle);
                sb.append(s4);
                sb.append(z4);
                sb.append(Application.s("Ұ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                Log.d(Application.s("Ҫ"), sb.toString());
            }
            if (str.equals(Application.s("ұ"))) {
                this.iconDropConsumed = false;
                this.xIconDrop = i4;
                this.yIconDrop = i5;
                notifyIconDropped();
            }
            return super.onCommand(str, i4, i5, i6, bundle, z4);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public WallpaperColors onComputeColors() {
            Color[] colorArr;
            android.graphics.Color valueOf;
            android.graphics.Color valueOf2;
            android.graphics.Color valueOf3;
            com.badlogic.gdx.Application application = Gdx.app;
            if (Build.VERSION.SDK_INT < 27 || !(application instanceof AndroidLiveWallpaper) || (colorArr = ((AndroidLiveWallpaper) application).wallpaperColors) == null) {
                return super.onComputeColors();
            }
            p.a();
            Color color = colorArr[0];
            valueOf = android.graphics.Color.valueOf(color.f8773r, color.f8772g, color.f8771b, color.a);
            Color color2 = colorArr[1];
            valueOf2 = android.graphics.Color.valueOf(color2.f8773r, color2.f8772g, color2.f8771b, color2.a);
            Color color3 = colorArr[2];
            valueOf3 = android.graphics.Color.valueOf(color3.f8773r, color3.f8772g, color3.f8771b, color3.a);
            return o.a(valueOf, valueOf2, valueOf3);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onCreate(SurfaceHolder surfaceHolder) {
            if (AndroidLiveWallpaperService.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ҳ"));
                sb.append(hashCode());
                sb.append(Application.s("ҳ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("Ҵ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                sb.append(Application.s("ҵ"));
                sb.append(Thread.currentThread().toString());
                Log.d(Application.s("Ҫ"), sb.toString());
            }
            super.onCreate(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onDestroy() {
            super.onDestroy();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onOffsetsChanged(float f4, float f5, float f6, float f7, int i4, int i5) {
            this.offsetsConsumed = false;
            this.xOffset = f4;
            this.yOffset = f5;
            this.xOffsetStep = f6;
            this.yOffsetStep = f7;
            this.xPixelOffset = i4;
            this.yPixelOffset = i5;
            notifyOffsetsChanged();
            if (!Gdx.graphics.isContinuousRendering()) {
                Gdx.graphics.requestRendering();
            }
            super.onOffsetsChanged(f4, f5, f6, f7, i4, i5);
        }

        public void onPause() {
            AndroidLiveWallpaperService.this.visibleEngines--;
            boolean z4 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ҷ"));
                sb.append(hashCode());
                sb.append(Application.s("ҷ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("Ҵ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                sb.append(Application.s("Ҹ"));
                sb.append(AndroidLiveWallpaperService.this.visibleEngines);
                Log.d(s4, sb.toString());
            }
            Log.i(s4, Application.s("ҹ"));
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.visibleEngines >= androidLiveWallpaperService.engines) {
                Log.e(s4, Application.s("Һ"));
                AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
                androidLiveWallpaperService2.visibleEngines = Math.max(androidLiveWallpaperService2.engines - 1, 0);
            }
            if (AndroidLiveWallpaperService.this.linkedEngine != null) {
                AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService3.visibleEngines == 0) {
                    androidLiveWallpaperService3.app.onPause();
                }
            }
            if (AndroidLiveWallpaperService.DEBUG) {
                Log.d(s4, Application.s("һ"));
            }
        }

        public void onResume() {
            AndroidLiveWallpaperService.this.visibleEngines++;
            boolean z4 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ҽ"));
                sb.append(hashCode());
                sb.append(Application.s("ҷ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("Ҵ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                sb.append(Application.s("Ҹ"));
                sb.append(AndroidLiveWallpaperService.this.visibleEngines);
                Log.d(s4, sb.toString());
            }
            Log.i(s4, Application.s("ҽ"));
            if (AndroidLiveWallpaperService.this.linkedEngine != null) {
                if (AndroidLiveWallpaperService.this.linkedEngine != this) {
                    AndroidLiveWallpaperService.this.setLinkedEngine(this);
                    AndroidLiveWallpaperService.this.view.surfaceDestroyed(getSurfaceHolder());
                    notifySurfaceChanged(this.engineFormat, this.engineWidth, this.engineHeight, false);
                    AndroidLiveWallpaperService.this.view.surfaceCreated(getSurfaceHolder());
                } else {
                    notifySurfaceChanged(this.engineFormat, this.engineWidth, this.engineHeight, false);
                }
                AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
                if (androidLiveWallpaperService.visibleEngines == 1) {
                    androidLiveWallpaperService.app.onResume();
                }
                notifyPreviewState();
                notifyOffsetsChanged();
                if (Gdx.graphics.isContinuousRendering()) {
                    return;
                }
                Gdx.graphics.requestRendering();
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i4, int i5, int i6) {
            boolean z4 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ҿ"));
                sb.append(isPreview());
                sb.append(Application.s("ҿ"));
                sb.append(hashCode());
                sb.append(Application.s("ҷ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("Ҵ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                sb.append(Application.s("Ӏ"));
                sb.append(getSurfaceHolder().getSurface().isValid());
                Log.d(s4, sb.toString());
            }
            Log.i(s4, Application.s("Ӂ"));
            super.onSurfaceChanged(surfaceHolder, i4, i5, i6);
            notifySurfaceChanged(i4, i5, i6, true);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceCreated(SurfaceHolder surfaceHolder) {
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService.engines++;
            androidLiveWallpaperService.setLinkedEngine(this);
            boolean z4 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("ӂ"));
                sb.append(hashCode());
                sb.append(Application.s("ҷ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("Ҵ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                Log.d(s4, sb.toString());
            }
            Log.i(s4, Application.s("Ӄ"));
            super.onSurfaceCreated(surfaceHolder);
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            int i4 = androidLiveWallpaperService2.engines;
            if (i4 == 1) {
                androidLiveWallpaperService2.visibleEngines = 0;
            }
            if (i4 == 1 && androidLiveWallpaperService2.app == null) {
                AndroidLiveWallpaperService androidLiveWallpaperService3 = AndroidLiveWallpaperService.this;
                androidLiveWallpaperService3.viewFormat = 0;
                androidLiveWallpaperService3.viewWidth = 0;
                androidLiveWallpaperService3.viewHeight = 0;
                androidLiveWallpaperService3.app = new AndroidLiveWallpaper(androidLiveWallpaperService3);
                AndroidLiveWallpaperService.this.onCreateApplication();
                if (AndroidLiveWallpaperService.this.app.graphics == null) {
                    throw new Error(Application.s("ӄ"));
                }
            }
            AndroidLiveWallpaperService androidLiveWallpaperService4 = AndroidLiveWallpaperService.this;
            androidLiveWallpaperService4.view = androidLiveWallpaperService4.app.graphics.view;
            getSurfaceHolder().removeCallback(AndroidLiveWallpaperService.this.view);
            AndroidLiveWallpaperService androidLiveWallpaperService5 = AndroidLiveWallpaperService.this;
            this.engineFormat = androidLiveWallpaperService5.viewFormat;
            this.engineWidth = androidLiveWallpaperService5.viewWidth;
            this.engineHeight = androidLiveWallpaperService5.viewHeight;
            if (androidLiveWallpaperService5.engines == 1) {
                androidLiveWallpaperService5.view.surfaceCreated(surfaceHolder);
            } else {
                androidLiveWallpaperService5.view.surfaceDestroyed(surfaceHolder);
                notifySurfaceChanged(this.engineFormat, this.engineWidth, this.engineHeight, false);
                AndroidLiveWallpaperService.this.view.surfaceCreated(surfaceHolder);
            }
            notifyPreviewState();
            notifyOffsetsChanged();
            if (Gdx.graphics.isContinuousRendering()) {
                return;
            }
            Gdx.graphics.requestRendering();
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            SurfaceHolder.Callback callback;
            AndroidLiveWallpaperService.this.engines--;
            boolean z4 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z4) {
                StringBuilder sb = new StringBuilder();
                sb.append(Application.s("Ӆ"));
                sb.append(hashCode());
                sb.append(Application.s("ҷ"));
                sb.append(AndroidLiveWallpaperService.this.engines);
                sb.append(Application.s("ӆ"));
                sb.append(AndroidLiveWallpaperService.this.linkedEngine == this);
                sb.append(Application.s("Ӈ"));
                sb.append(this.engineIsVisible);
                Log.d(s4, sb.toString());
            }
            Log.i(s4, Application.s("ӈ"));
            AndroidLiveWallpaperService androidLiveWallpaperService = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService.engines == 0) {
                androidLiveWallpaperService.onDeepPauseApplication();
            }
            if (AndroidLiveWallpaperService.this.linkedEngine == this && (callback = AndroidLiveWallpaperService.this.view) != null) {
                callback.surfaceDestroyed(surfaceHolder);
            }
            this.engineFormat = 0;
            this.engineWidth = 0;
            this.engineHeight = 0;
            AndroidLiveWallpaperService androidLiveWallpaperService2 = AndroidLiveWallpaperService.this;
            if (androidLiveWallpaperService2.engines == 0) {
                androidLiveWallpaperService2.linkedEngine = null;
            }
            super.onSurfaceDestroyed(surfaceHolder);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onTouchEvent(MotionEvent motionEvent) {
            if (AndroidLiveWallpaperService.this.linkedEngine == this) {
                AndroidLiveWallpaperService.this.app.input.onTouch(null, motionEvent);
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onVisibilityChanged(boolean z4) {
            boolean isVisible = isVisible();
            boolean z5 = AndroidLiveWallpaperService.DEBUG;
            String s4 = Application.s("Ҫ");
            if (z5) {
                Log.d(s4, Application.s("Ӊ") + z4 + Application.s("ӊ") + isVisible + Application.s("Ӌ") + hashCode() + Application.s("Ӏ") + getSurfaceHolder().getSurface().isValid());
            }
            super.onVisibilityChanged(z4);
            if (isVisible || !z4) {
                notifyVisibilityChanged(z4);
            } else if (AndroidLiveWallpaperService.DEBUG) {
                Log.d(s4, Application.s("ӌ"));
            }
        }
    }

    protected void finalize() {
        Log.i(Application.s("Ӎ"), Application.s("ӎ"));
        super.finalize();
    }

    public AndroidLiveWallpaper getLiveWallpaper() {
        return this.app;
    }

    public SurfaceHolder getSurfaceHolder() {
        if (DEBUG) {
            Log.d(Application.s("Ӎ"), Application.s("ӏ"));
        }
        synchronized (this.sync) {
            try {
                if (this.linkedEngine == null) {
                    return null;
                }
                return this.linkedEngine.getSurfaceHolder();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public WindowManager getWindowManager() {
        return (WindowManager) getSystemService(Application.s("Ӑ"));
    }

    public void initialize(ApplicationListener applicationListener) {
        initialize(applicationListener, new AndroidApplicationConfiguration());
    }

    public void initialize(ApplicationListener applicationListener, AndroidApplicationConfiguration androidApplicationConfiguration) {
        if (DEBUG) {
            Log.d(Application.s("Ӎ"), Application.s("ӑ"));
        }
        this.app.initialize(applicationListener, androidApplicationConfiguration);
        if (!androidApplicationConfiguration.getTouchEventsForLiveWallpaper || Integer.parseInt(Build.VERSION.SDK) < 7) {
            return;
        }
        this.linkedEngine.setTouchEventsEnabled(true);
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onCreate() {
        boolean z4 = DEBUG;
        String s4 = Application.s("Ӎ");
        if (z4) {
            Log.d(s4, Application.s("Ӓ") + hashCode());
        }
        Log.i(s4, Application.s("ӓ"));
        super.onCreate();
    }

    public void onCreateApplication() {
        if (DEBUG) {
            Log.d(Application.s("Ӎ"), Application.s("Ӕ"));
        }
    }

    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        boolean z4 = DEBUG;
        String s4 = Application.s("Ӎ");
        if (z4) {
            Log.d(s4, Application.s("ӕ"));
        }
        Log.i(s4, Application.s("Ӗ"));
        return new AndroidWallpaperEngine();
    }

    public void onDeepPauseApplication() {
        if (DEBUG) {
            Log.d(Application.s("Ӎ"), Application.s("ӗ"));
        }
        if (this.app != null) {
            this.app.graphics.clearManagedCaches();
        }
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public void onDestroy() {
        boolean z4 = DEBUG;
        String s4 = Application.s("Ӎ");
        if (z4) {
            Log.d(s4, Application.s("Ә") + hashCode());
        }
        Log.i(s4, Application.s("ә"));
        super.onDestroy();
        if (this.app != null) {
            this.app.onDestroy();
            this.app = null;
            this.view = null;
        }
    }

    protected void setLinkedEngine(AndroidWallpaperEngine androidWallpaperEngine) {
        synchronized (this.sync) {
            this.linkedEngine = androidWallpaperEngine;
        }
    }
}
