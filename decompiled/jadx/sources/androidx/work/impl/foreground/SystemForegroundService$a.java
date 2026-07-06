package androidx.work.impl.foreground;

import android.app.Notification;
import android.os.Build;
import y3.b;

/* loaded from: classes.dex */
class SystemForegroundService$a implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f8599b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Notification f8600c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f8601d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ SystemForegroundService f8602e;

    SystemForegroundService$a(SystemForegroundService systemForegroundService, int i4, Notification notification, int i5) {
        this.f8602e = systemForegroundService;
        this.f8599b = i4;
        this.f8600c = notification;
        this.f8601d = i5;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Build.VERSION.SDK_INT >= 29) {
            b.a(this.f8602e, this.f8599b, this.f8600c, this.f8601d);
        } else {
            this.f8602e.startForeground(this.f8599b, this.f8600c);
        }
    }
}
