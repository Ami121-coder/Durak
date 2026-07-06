package androidx.media3.exoplayer;

import android.content.Context;
import android.net.wifi.WifiManager;

/* loaded from: classes.dex */
final class b3 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private WifiManager.WifiLock f6242b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f6243c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6244d;

    public b3(Context context) {
        this.a = context.getApplicationContext();
    }

    private void c() {
        WifiManager.WifiLock wifiLock = this.f6242b;
        if (wifiLock == null) {
            return;
        }
        if (this.f6243c && this.f6244d) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void a(boolean z4) {
        if (z4 && this.f6242b == null) {
            WifiManager wifiManager = (WifiManager) this.a.getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                y0.n.h("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f6242b = createWifiLock;
                createWifiLock.setReferenceCounted(false);
            }
        }
        this.f6243c = z4;
        c();
    }

    public void b(boolean z4) {
        this.f6244d = z4;
        c();
    }
}
