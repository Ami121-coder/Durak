package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public class LifecycleService extends Service implements n {

    /* renamed from: b, reason: collision with root package name */
    private final e0 f5540b = new e0(this);

    @Override // androidx.lifecycle.n
    public Lifecycle getLifecycle() {
        return this.f5540b.a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.p.i(intent, "intent");
        this.f5540b.b();
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f5540b.c();
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f5540b.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i4) {
        this.f5540b.e();
        super.onStart(intent, i4);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i4, int i5) {
        return super.onStartCommand(intent, i4, i5);
    }
}
