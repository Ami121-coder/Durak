package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.internal.AppMetricaService;

/* loaded from: classes4.dex */
public final class H1 {
    public static Intent a(Context context) {
        C0178aj c0178aj;
        C0215c4.l().f11020u.getClass();
        Intent data = new Intent(context, (Class<?>) AppMetricaService.class).setAction(Application.s("\uf770")).setData(new Uri.Builder().scheme(Application.s("\uf771")).authority(context.getPackageName()).path(Application.s("\uf772")).appendQueryParameter(Application.s("\uf773"), String.valueOf(Process.myPid())).appendQueryParameter(Application.s("\uf774"), Af.f9934c).build());
        String s4 = Application.s("\uf775");
        C0215c4 l4 = C0215c4.l();
        synchronized (l4) {
            try {
                if (l4.f11014o == null) {
                    C0178aj c0178aj2 = new C0178aj();
                    l4.f11014o = c0178aj2;
                    l4.f11007h.a(c0178aj2);
                }
                c0178aj = l4.f11014o;
            } catch (Throwable th) {
                throw th;
            }
        }
        ScreenInfo b2 = c0178aj.b(context);
        return data.putExtra(s4, b2 != null ? AbstractC0351hb.a(b2) : null);
    }
}
