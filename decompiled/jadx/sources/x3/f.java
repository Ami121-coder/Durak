package x3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import androidx.work.k;

/* loaded from: classes.dex */
public class f extends d {

    /* renamed from: j, reason: collision with root package name */
    static final String f14554j = k.f("NetworkStateTracker");

    /* renamed from: g, reason: collision with root package name */
    private final ConnectivityManager f14555g;

    /* renamed from: h, reason: collision with root package name */
    private b f14556h;

    /* renamed from: i, reason: collision with root package name */
    private a f14557i;

    /* loaded from: classes.dex */
    private class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            k.c().a(f.f14554j, "Network broadcast received", new Throwable[0]);
            f fVar = f.this;
            fVar.d(fVar.g());
        }
    }

    /* loaded from: classes.dex */
    private class b extends ConnectivityManager.NetworkCallback {
        b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            k.c().a(f.f14554j, String.format("Network capabilities changed: %s", networkCapabilities), new Throwable[0]);
            f fVar = f.this;
            fVar.d(fVar.g());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            k.c().a(f.f14554j, "Network connection lost", new Throwable[0]);
            f fVar = f.this;
            fVar.d(fVar.g());
        }
    }

    public f(Context context, b4.a aVar) {
        super(context, aVar);
        this.f14555g = (ConnectivityManager) this.f14548b.getSystemService("connectivity");
        if (j()) {
            this.f14556h = new b();
        } else {
            this.f14557i = new a();
        }
    }

    private static boolean j() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Override // x3.d
    public void e() {
        if (!j()) {
            k.c().a(f14554j, "Registering broadcast receiver", new Throwable[0]);
            this.f14548b.registerReceiver(this.f14557i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            return;
        }
        try {
            k.c().a(f14554j, "Registering network callback", new Throwable[0]);
            e.a(this.f14555g, this.f14556h);
        } catch (IllegalArgumentException | SecurityException e4) {
            k.c().b(f14554j, "Received exception while registering network callback", e4);
        }
    }

    @Override // x3.d
    public void f() {
        if (!j()) {
            k.c().a(f14554j, "Unregistering broadcast receiver", new Throwable[0]);
            this.f14548b.unregisterReceiver(this.f14557i);
            return;
        }
        try {
            k.c().a(f14554j, "Unregistering network callback", new Throwable[0]);
            this.f14555g.unregisterNetworkCallback(this.f14556h);
        } catch (IllegalArgumentException | SecurityException e4) {
            k.c().b(f14554j, "Received exception while unregistering network callback", e4);
        }
    }

    v3.b g() {
        NetworkInfo activeNetworkInfo = this.f14555g.getActiveNetworkInfo();
        boolean z4 = false;
        boolean z5 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean i4 = i();
        boolean a3 = b0.a.a(this.f14555g);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z4 = true;
        }
        return new v3.b(z5, i4, a3, z4);
    }

    @Override // x3.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public v3.b b() {
        return g();
    }

    boolean i() {
        try {
            NetworkCapabilities networkCapabilities = this.f14555g.getNetworkCapabilities(this.f14555g.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e4) {
            k.c().b(f14554j, "Unable to validate active network", e4);
            return false;
        }
    }
}
