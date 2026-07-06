package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.browser.trusted.d;
import androidx.core.app.s;
import c.b;
import java.util.Locale;
import q.g;

/* loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {

    /* renamed from: b, reason: collision with root package name */
    private NotificationManager f3112b;

    /* renamed from: c, reason: collision with root package name */
    int f3113c = -1;

    /* renamed from: d, reason: collision with root package name */
    private final b.a f3114d = new a();

    /* loaded from: classes.dex */
    class a extends b.a {
        a() {
        }

        private void N() {
            TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
            int i4 = trustedWebActivityService.f3113c;
            if (i4 != -1) {
                if (i4 != Binder.getCallingUid()) {
                    throw new SecurityException("Caller is not verified as Trusted Web Activity provider.");
                }
            } else {
                trustedWebActivityService.getPackageManager().getPackagesForUid(Binder.getCallingUid());
                TrustedWebActivityService.this.c();
                throw null;
            }
        }

        @Override // c.b
        public int C() {
            N();
            return TrustedWebActivityService.this.i();
        }

        @Override // c.b
        public Bundle D(Bundle bundle) {
            N();
            return new d.e(TrustedWebActivityService.this.d(d.c.a(bundle).a)).a();
        }

        @Override // c.b
        public void G(Bundle bundle) {
            N();
            d.b a = d.b.a(bundle);
            TrustedWebActivityService.this.e(a.a, a.f3116b);
        }

        @Override // c.b
        public Bundle h(String str, Bundle bundle, IBinder iBinder) {
            N();
            return TrustedWebActivityService.this.f(str, bundle, c.a(iBinder));
        }

        @Override // c.b
        public Bundle k() {
            N();
            return TrustedWebActivityService.this.h();
        }

        @Override // c.b
        public Bundle o(Bundle bundle) {
            N();
            d.C0010d a = d.C0010d.a(bundle);
            return new d.e(TrustedWebActivityService.this.j(a.a, a.f3117b, a.f3118c, a.f3119d)).a();
        }

        @Override // c.b
        public Bundle t() {
            N();
            return new d.a(TrustedWebActivityService.this.g()).a();
        }
    }

    private static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    private void b() {
        if (this.f3112b == null) {
            throw new IllegalStateException("TrustedWebActivityService has not been properly initialized. Did onCreate() call super.onCreate()?");
        }
    }

    public abstract g c();

    public boolean d(String str) {
        b();
        if (!s.b(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        return b.b(this.f3112b, a(str));
    }

    public void e(String str, int i4) {
        b();
        this.f3112b.cancel(str, i4);
    }

    public Bundle f(String str, Bundle bundle, c cVar) {
        return null;
    }

    public Parcelable[] g() {
        b();
        return androidx.browser.trusted.a.a(this.f3112b);
    }

    public Bundle h() {
        int i4 = i();
        Bundle bundle = new Bundle();
        if (i4 == -1) {
            return bundle;
        }
        bundle.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(getResources(), i4));
        return bundle;
    }

    public int i() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public boolean j(String str, int i4, Notification notification, String str2) {
        b();
        if (!s.b(this).a()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            String a3 = a(str2);
            notification = b.a(this, this.f3112b, notification, a3, str2);
            if (!b.b(this.f3112b, a3)) {
                return false;
            }
        }
        this.f3112b.notify(str, i4, notification);
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f3114d;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f3112b = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f3113c = -1;
        return super.onUnbind(intent);
    }
}
