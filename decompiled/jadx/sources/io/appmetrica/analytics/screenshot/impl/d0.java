package io.appmetrica.analytics.screenshot.impl;

import android.app.ActivityManager;
import android.content.Context;
import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class d0 implements Runnable {
    public final /* synthetic */ g0 a;

    public d0(g0 g0Var) {
        this.a = g0Var;
    }

    public static final Boolean a(g0 g0Var, d0 d0Var, C0827n c0827n, ActivityManager activityManager) {
        Object obj;
        List<ActivityManager.RunningServiceInfo> runningServices = activityManager.getRunningServices(HttpStatus.SC_OK);
        if (runningServices == null) {
            runningServices = a7.r.j();
        }
        for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
        }
        Iterator<T> it = runningServices.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (kotlin.jvm.internal.p.e(((ActivityManager.RunningServiceInfo) obj).process, Application.s("ﾐ"))) {
                break;
            }
        }
        if (((ActivityManager.RunningServiceInfo) obj) != null) {
            ((C0836x) g0Var.f12466b).a(Application.s("ﾑ"));
        }
        return Boolean.valueOf(g0Var.f12467c.postDelayed(d0Var, TimeUnit.SECONDS.toMillis(c0827n.f12482b)));
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0827n c0827n = this.a.f12469e;
        if (this.a.f12468d || c0827n == null || !c0827n.a) {
            return;
        }
        Context context = this.a.a.getContext();
        x6.e eVar = new x6.e(this.a, this, c0827n);
        SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("ﾔ"), Application.s("ﾒ"), Application.s("ﾓ"), eVar);
    }
}
