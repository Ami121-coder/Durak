package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsService;
import b.b;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class CustomTabsService extends Service {

    /* renamed from: b, reason: collision with root package name */
    final androidx.collection.h f3045b = new androidx.collection.h();

    /* renamed from: c, reason: collision with root package name */
    private b.a f3046c = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends b.a {
        a() {
        }

        private PendingIntent P(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
            bundle.remove("android.support.customtabs.extra.SESSION_ID");
            return pendingIntent;
        }

        private Uri Q(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            return Build.VERSION.SDK_INT >= 33 ? (Uri) androidx.browser.customtabs.a.a(bundle, "target_origin", Uri.class) : (Uri) bundle.getParcelable("target_origin");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void R(i iVar) {
            CustomTabsService.this.a(iVar);
        }

        private boolean S(b.a aVar, PendingIntent pendingIntent) {
            final i iVar = new i(aVar, pendingIntent);
            try {
                IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: androidx.browser.customtabs.f
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        CustomTabsService.a.this.R(iVar);
                    }
                };
                synchronized (CustomTabsService.this.f3045b) {
                    aVar.asBinder().linkToDeath(deathRecipient, 0);
                    CustomTabsService.this.f3045b.put(aVar.asBinder(), deathRecipient);
                }
                return CustomTabsService.this.e(iVar);
            } catch (RemoteException unused) {
                return false;
            }
        }

        @Override // b.b
        public boolean A(b.a aVar, Uri uri) {
            return CustomTabsService.this.i(new i(aVar, null), uri, null, new Bundle());
        }

        @Override // b.b
        public boolean E(b.a aVar, Bundle bundle) {
            return CustomTabsService.this.c(new i(aVar, P(bundle)), bundle);
        }

        @Override // b.b
        public boolean F(b.a aVar, int i4, Uri uri, Bundle bundle) {
            return CustomTabsService.this.l(new i(aVar, P(bundle)), i4, uri, bundle);
        }

        @Override // b.b
        public boolean a(b.a aVar, Uri uri, Bundle bundle) {
            return CustomTabsService.this.i(new i(aVar, P(bundle)), uri, Q(bundle), bundle);
        }

        @Override // b.b
        public int b(b.a aVar, String str, Bundle bundle) {
            return CustomTabsService.this.f(new i(aVar, P(bundle)), str, bundle);
        }

        @Override // b.b
        public Bundle f(String str, Bundle bundle) {
            return CustomTabsService.this.b(str, bundle);
        }

        @Override // b.b
        public boolean g(b.a aVar, Uri uri, int i4, Bundle bundle) {
            return CustomTabsService.this.g(new i(aVar, P(bundle)), uri, i4, bundle);
        }

        @Override // b.b
        public boolean i(b.a aVar, IBinder iBinder, Bundle bundle) {
            return CustomTabsService.this.j(new i(aVar, P(bundle)), k.a(iBinder), bundle);
        }

        @Override // b.b
        public boolean n(b.a aVar, Bundle bundle) {
            return CustomTabsService.this.k(new i(aVar, P(bundle)), bundle);
        }

        @Override // b.b
        public boolean p(b.a aVar, Bundle bundle) {
            return S(aVar, P(bundle));
        }

        @Override // b.b
        public boolean v(b.a aVar, Uri uri, Bundle bundle, List list) {
            return CustomTabsService.this.d(new i(aVar, P(bundle)), uri, bundle, list);
        }

        @Override // b.b
        public boolean w(long j2) {
            return CustomTabsService.this.m(j2);
        }

        @Override // b.b
        public boolean y(b.a aVar) {
            return S(aVar, null);
        }
    }

    protected boolean a(i iVar) {
        try {
            synchronized (this.f3045b) {
                try {
                    IBinder a3 = iVar.a();
                    if (a3 == null) {
                        return false;
                    }
                    a3.unlinkToDeath((IBinder.DeathRecipient) this.f3045b.get(a3), 0);
                    this.f3045b.remove(a3);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    protected abstract Bundle b(String str, Bundle bundle);

    protected boolean c(i iVar, Bundle bundle) {
        return false;
    }

    protected abstract boolean d(i iVar, Uri uri, Bundle bundle, List list);

    protected abstract boolean e(i iVar);

    protected abstract int f(i iVar, String str, Bundle bundle);

    protected abstract boolean g(i iVar, Uri uri, int i4, Bundle bundle);

    protected abstract boolean h(i iVar, Uri uri);

    protected boolean i(i iVar, Uri uri, Uri uri2, Bundle bundle) {
        return h(iVar, uri);
    }

    protected boolean j(i iVar, j jVar, Bundle bundle) {
        return false;
    }

    protected abstract boolean k(i iVar, Bundle bundle);

    protected abstract boolean l(i iVar, int i4, Uri uri, Bundle bundle);

    protected abstract boolean m(long j2);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3046c;
    }
}
