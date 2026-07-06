package androidx.core.content;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import y.b;

/* loaded from: classes.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    /* renamed from: b, reason: collision with root package name */
    private b.a f4529b = new a();

    /* loaded from: classes.dex */
    class a extends b.a {
        a() {
        }

        @Override // y.b
        public void l(y.a aVar) {
            if (aVar == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.a(new e(aVar));
        }
    }

    protected abstract void a(e eVar);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4529b;
    }
}
