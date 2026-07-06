package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* loaded from: classes.dex */
class a0 {

    /* renamed from: d, reason: collision with root package name */
    private static a0 f2187d;
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f2188b;

    /* renamed from: c, reason: collision with root package name */
    private final a f2189c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        boolean a;

        /* renamed from: b, reason: collision with root package name */
        long f2190b;

        a() {
        }
    }

    a0(Context context, LocationManager locationManager) {
        this.a = context;
        this.f2188b = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a0 a(Context context) {
        if (f2187d == null) {
            Context applicationContext = context.getApplicationContext();
            f2187d = new a0(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f2187d;
    }

    private Location b() {
        Location c2 = androidx.core.content.d.b(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location c4 = androidx.core.content.d.b(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (c4 == null || c2 == null) ? c4 != null ? c4 : c2 : c4.getTime() > c2.getTime() ? c4 : c2;
    }

    private Location c(String str) {
        try {
            if (this.f2188b.isProviderEnabled(str)) {
                return this.f2188b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e4) {
            Log.d("TwilightManager", "Failed to get last known location", e4);
            return null;
        }
    }

    private boolean e() {
        return this.f2189c.f2190b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j2;
        a aVar = this.f2189c;
        long currentTimeMillis = System.currentTimeMillis();
        z b2 = z.b();
        b2.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        b2.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z4 = b2.f2260c == 1;
        long j4 = b2.f2259b;
        long j5 = b2.a;
        b2.a(currentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j6 = b2.f2259b;
        if (j4 == -1 || j5 == -1) {
            j2 = currentTimeMillis + 43200000;
        } else {
            if (currentTimeMillis <= j5) {
                j6 = currentTimeMillis > j4 ? j5 : j4;
            }
            j2 = j6 + 60000;
        }
        aVar.a = z4;
        aVar.f2190b = j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        a aVar = this.f2189c;
        if (e()) {
            return aVar.a;
        }
        Location b2 = b();
        if (b2 != null) {
            f(b2);
            return aVar.a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i4 = Calendar.getInstance().get(11);
        return i4 < 6 || i4 >= 22;
    }
}
