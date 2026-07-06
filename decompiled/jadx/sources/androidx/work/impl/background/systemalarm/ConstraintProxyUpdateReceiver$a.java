package androidx.work.impl.background.systemalarm;

import a4.g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.k;

/* loaded from: classes.dex */
class ConstraintProxyUpdateReceiver$a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f8561b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Context f8562c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ BroadcastReceiver.PendingResult f8563d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ ConstraintProxyUpdateReceiver f8564e;

    ConstraintProxyUpdateReceiver$a(ConstraintProxyUpdateReceiver constraintProxyUpdateReceiver, Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.f8564e = constraintProxyUpdateReceiver;
        this.f8561b = intent;
        this.f8562c = context;
        this.f8563d = pendingResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            boolean booleanExtra = this.f8561b.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra2 = this.f8561b.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean booleanExtra3 = this.f8561b.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra4 = this.f8561b.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            k.c().a(ConstraintProxyUpdateReceiver.a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
            g.a(this.f8562c, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
            g.a(this.f8562c, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
            g.a(this.f8562c, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
            g.a(this.f8562c, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
        } finally {
            this.f8563d.finish();
        }
    }
}
