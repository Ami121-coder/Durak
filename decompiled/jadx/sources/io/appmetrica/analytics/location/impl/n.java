package io.appmetrica.analytics.location.impl;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class n implements LocationListener {
    public final p a;

    public n(p pVar) {
        this.a = pVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            p pVar = this.a;
            pVar.getClass();
            String provider = location.getProvider();
            t tVar = (t) pVar.f12277e.get(provider);
            if (tVar == null) {
                t tVar2 = new t(pVar.a.a);
                tVar2.f12282c.add(pVar.f12275c);
                Iterator it = pVar.f12276d.iterator();
                while (it.hasNext()) {
                    tVar2.f12282c.add((Consumer) it.next());
                }
                pVar.f12277e.put(provider, tVar2);
                tVar = tVar2;
            } else {
                tVar.a = pVar.a.a;
            }
            if (tVar.f12283d != null) {
                boolean didTimePassMillis = tVar.f12281b.didTimePassMillis(tVar.f12284e, tVar.a.getUpdateTimeInterval(), Application.s("﹛"));
                boolean z4 = location.distanceTo(tVar.f12283d) > tVar.a.getUpdateDistanceInterval();
                boolean z5 = tVar.f12283d == null || location.getTime() - tVar.f12283d.getTime() >= 0;
                if ((!didTimePassMillis && !z4) || !z5) {
                    return;
                }
            }
            tVar.f12283d = location;
            tVar.f12284e = System.currentTimeMillis();
            Iterator it2 = tVar.f12282c.iterator();
            while (it2.hasNext()) {
                ((Consumer) it2.next()).consume(location);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i4, Bundle bundle) {
    }
}
