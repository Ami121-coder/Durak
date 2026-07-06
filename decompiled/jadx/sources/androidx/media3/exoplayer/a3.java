package androidx.media3.exoplayer;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
final class a3 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private PowerManager.WakeLock f6070b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6071c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6072d;

    public a3(Context context) {
        this.a = context.getApplicationContext();
    }

    private void c() {
        PowerManager.WakeLock wakeLock = this.f6070b;
        if (wakeLock == null) {
            return;
        }
        if (this.f6071c && this.f6072d) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void a(boolean z4) {
        if (z4 && this.f6070b == null) {
            PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
            if (powerManager == null) {
                y0.n.h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.f6070b = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        this.f6071c = z4;
        c();
    }

    public void b(boolean z4) {
        this.f6072d = z4;
        c();
    }
}
