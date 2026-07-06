package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y2 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f7443b;

    /* renamed from: c, reason: collision with root package name */
    private final b f7444c;

    /* renamed from: d, reason: collision with root package name */
    private final AudioManager f7445d;

    /* renamed from: e, reason: collision with root package name */
    private c f7446e;

    /* renamed from: f, reason: collision with root package name */
    private int f7447f;

    /* renamed from: g, reason: collision with root package name */
    private int f7448g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7449h;

    /* loaded from: classes.dex */
    public interface b {
        void B(int i4, boolean z4);

        void j(int i4);
    }

    /* loaded from: classes.dex */
    private final class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Handler handler = y2.this.f7443b;
            final y2 y2Var = y2.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.z2
                @Override // java.lang.Runnable
                public final void run() {
                    y2.b(y2.this);
                }
            });
        }
    }

    public y2(Context context, Handler handler, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f7443b = handler;
        this.f7444c = bVar;
        AudioManager audioManager = (AudioManager) y0.a.i((AudioManager) applicationContext.getSystemService("audio"));
        this.f7445d = audioManager;
        this.f7447f = 3;
        this.f7448g = f(audioManager, 3);
        this.f7449h = e(audioManager, this.f7447f);
        c cVar = new c();
        try {
            applicationContext.registerReceiver(cVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f7446e = cVar;
        } catch (RuntimeException e4) {
            y0.n.i("StreamVolumeManager", "Error registering stream volume receiver", e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void b(y2 y2Var) {
        y2Var.i();
    }

    private static boolean e(AudioManager audioManager, int i4) {
        return y0.n0.a >= 23 ? audioManager.isStreamMute(i4) : f(audioManager, i4) == 0;
    }

    private static int f(AudioManager audioManager, int i4) {
        try {
            return audioManager.getStreamVolume(i4);
        } catch (RuntimeException e4) {
            y0.n.i("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i4, e4);
            return audioManager.getStreamMaxVolume(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        int f4 = f(this.f7445d, this.f7447f);
        boolean e4 = e(this.f7445d, this.f7447f);
        if (this.f7448g == f4 && this.f7449h == e4) {
            return;
        }
        this.f7448g = f4;
        this.f7449h = e4;
        this.f7444c.B(f4, e4);
    }

    public int c() {
        return this.f7445d.getStreamMaxVolume(this.f7447f);
    }

    public int d() {
        int streamMinVolume;
        if (y0.n0.a < 28) {
            return 0;
        }
        streamMinVolume = this.f7445d.getStreamMinVolume(this.f7447f);
        return streamMinVolume;
    }

    public void g() {
        c cVar = this.f7446e;
        if (cVar != null) {
            try {
                this.a.unregisterReceiver(cVar);
            } catch (RuntimeException e4) {
                y0.n.i("StreamVolumeManager", "Error unregistering stream volume receiver", e4);
            }
            this.f7446e = null;
        }
    }

    public void h(int i4) {
        if (this.f7447f == i4) {
            return;
        }
        this.f7447f = i4;
        i();
        this.f7444c.j(i4);
    }
}
