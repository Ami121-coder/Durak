package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import b.d;

/* loaded from: classes.dex */
public class PostMessageService extends Service {

    /* renamed from: b, reason: collision with root package name */
    private d.a f3048b = new a();

    /* loaded from: classes.dex */
    class a extends d.a {
        a() {
        }

        @Override // b.d
        public void H(b.a aVar, String str, Bundle bundle) {
            aVar.J(str, bundle);
        }

        @Override // b.d
        public void j(b.a aVar, Bundle bundle) {
            aVar.K(bundle);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3048b;
    }
}
