package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class h {
    private final Object a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final b.b f3106b;

    /* renamed from: c, reason: collision with root package name */
    private final b.a f3107c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f3108d;

    /* renamed from: e, reason: collision with root package name */
    private final PendingIntent f3109e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(b.b bVar, b.a aVar, ComponentName componentName, PendingIntent pendingIntent) {
        this.f3106b = bVar;
        this.f3107c = aVar;
        this.f3108d = componentName;
        this.f3109e = pendingIntent;
    }

    private void a(Bundle bundle) {
        PendingIntent pendingIntent = this.f3109e;
        if (pendingIntent != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
        }
    }

    private Bundle b(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        a(bundle2);
        return bundle2;
    }

    private Bundle c(Uri uri) {
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable("target_origin", uri);
        }
        if (this.f3109e != null) {
            a(bundle);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IBinder d() {
        return this.f3107c.asBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentName e() {
        return this.f3108d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PendingIntent f() {
        return this.f3109e;
    }

    public int g(String str, Bundle bundle) {
        int b2;
        Bundle b5 = b(bundle);
        synchronized (this.a) {
            try {
                try {
                    b2 = this.f3106b.b(this.f3107c, str, b5);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2;
    }

    public boolean h(Uri uri) {
        return i(uri, null, new Bundle());
    }

    public boolean i(Uri uri, Uri uri2, Bundle bundle) {
        try {
            Bundle c2 = c(uri2);
            if (c2 == null) {
                return this.f3106b.A(this.f3107c, uri);
            }
            bundle.putAll(c2);
            return this.f3106b.a(this.f3107c, uri, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
