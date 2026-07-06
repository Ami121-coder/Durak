package androidx.work.impl.foreground;

import android.app.Notification;

/* loaded from: classes.dex */
class SystemForegroundService$b implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f8603b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Notification f8604c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ SystemForegroundService f8605d;

    SystemForegroundService$b(SystemForegroundService systemForegroundService, int i4, Notification notification) {
        this.f8605d = systemForegroundService;
        this.f8603b = i4;
        this.f8604c = notification;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8605d.f.notify(this.f8603b, this.f8604c);
    }
}
