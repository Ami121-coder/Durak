package x3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.k;

/* loaded from: classes.dex */
public abstract class c extends d {

    /* renamed from: h, reason: collision with root package name */
    private static final String f14545h = k.f("BrdcstRcvrCnstrntTrckr");

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f14546g;

    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.h(context, intent);
            }
        }
    }

    public c(Context context, b4.a aVar) {
        super(context, aVar);
        this.f14546g = new a();
    }

    @Override // x3.d
    public void e() {
        k.c().a(f14545h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f14548b.registerReceiver(this.f14546g, g());
    }

    @Override // x3.d
    public void f() {
        k.c().a(f14545h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f14548b.unregisterReceiver(this.f14546g);
    }

    public abstract IntentFilter g();

    public abstract void h(Context context, Intent intent);
}
