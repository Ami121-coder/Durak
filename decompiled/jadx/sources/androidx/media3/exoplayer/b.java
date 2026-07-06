package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes.dex */
final class b {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final a f6234b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6235c;

    /* loaded from: classes.dex */
    private final class a extends BroadcastReceiver implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC0055b f6236b;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f6237c;

        public a(Handler handler, InterfaceC0055b interfaceC0055b) {
            this.f6237c = handler;
            this.f6236b = interfaceC0055b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f6237c.post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f6235c) {
                this.f6236b.x();
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0055b {
        void x();
    }

    public b(Context context, Handler handler, InterfaceC0055b interfaceC0055b) {
        this.a = context.getApplicationContext();
        this.f6234b = new a(handler, interfaceC0055b);
    }

    public void b(boolean z4) {
        if (z4 && !this.f6235c) {
            this.a.registerReceiver(this.f6234b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            this.f6235c = true;
        } else {
            if (z4 || !this.f6235c) {
                return;
            }
            this.a.unregisterReceiver(this.f6234b);
            this.f6235c = false;
        }
    }
}
