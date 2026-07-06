package io.appmetrica.analytics.gpllibrary.internal;

import android.location.Location;
import android.location.LocationListener;
import com.google.android.gms.tasks.OnSuccessListener;

/* loaded from: classes4.dex */
class GplOnSuccessListener implements OnSuccessListener<Location> {
    private final LocationListener a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GplOnSuccessListener(LocationListener locationListener) {
        this.a = locationListener;
    }

    public void onSuccess(Location location) {
        this.a.onLocationChanged(location);
    }
}
