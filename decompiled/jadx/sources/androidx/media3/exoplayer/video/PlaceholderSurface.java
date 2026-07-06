package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil;
import y0.n;

/* loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {

    /* renamed from: e, reason: collision with root package name */
    private static int f7179e;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f7180f;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f7181b;

    /* renamed from: c, reason: collision with root package name */
    private final b f7182c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7183d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends HandlerThread implements Handler.Callback {

        /* renamed from: b, reason: collision with root package name */
        private androidx.media3.common.util.a f7184b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f7185c;

        /* renamed from: d, reason: collision with root package name */
        private Error f7186d;

        /* renamed from: e, reason: collision with root package name */
        private RuntimeException f7187e;

        /* renamed from: f, reason: collision with root package name */
        private PlaceholderSurface f7188f;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i4) {
            y0.a.e(this.f7184b);
            this.f7184b.h(i4);
            this.f7188f = new PlaceholderSurface(this, this.f7184b.g(), i4 != 0);
        }

        private void d() {
            y0.a.e(this.f7184b);
            this.f7184b.i();
        }

        public PlaceholderSurface a(int i4) {
            boolean z4;
            start();
            this.f7185c = new Handler(getLooper(), this);
            this.f7184b = new androidx.media3.common.util.a(this.f7185c);
            synchronized (this) {
                z4 = false;
                this.f7185c.obtainMessage(1, i4, 0).sendToTarget();
                while (this.f7188f == null && this.f7187e == null && this.f7186d == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z4 = true;
                    }
                }
            }
            if (z4) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f7187e;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f7186d;
            if (error == null) {
                return (PlaceholderSurface) y0.a.e(this.f7188f);
            }
            throw error;
        }

        public void c() {
            y0.a.e(this.f7185c);
            this.f7185c.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i4 = message.what;
            try {
                if (i4 != 1) {
                    if (i4 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } finally {
                        try {
                            return true;
                        } finally {
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (GlUtil.GlException e4) {
                    n.d("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                    this.f7187e = new IllegalStateException(e4);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e5) {
                    n.d("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                    this.f7186d = e5;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e6) {
                    n.d("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                    this.f7187e = e6;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th) {
                synchronized (this) {
                    notify();
                    throw th;
                }
            }
        }
    }

    private PlaceholderSurface(b bVar, SurfaceTexture surfaceTexture, boolean z4) {
        super(surfaceTexture);
        this.f7182c = bVar;
        this.f7181b = z4;
    }

    private static int a(Context context) {
        if (GlUtil.i(context)) {
            return GlUtil.j() ? 1 : 2;
        }
        return 0;
    }

    public static synchronized boolean b(Context context) {
        boolean z4;
        synchronized (PlaceholderSurface.class) {
            try {
                if (!f7180f) {
                    f7179e = a(context);
                    f7180f = true;
                }
                z4 = f7179e != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }

    public static PlaceholderSurface c(Context context, boolean z4) {
        y0.a.g(!z4 || b(context));
        return new b().a(z4 ? f7179e : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f7182c) {
            try {
                if (!this.f7183d) {
                    this.f7182c.c();
                    this.f7183d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
