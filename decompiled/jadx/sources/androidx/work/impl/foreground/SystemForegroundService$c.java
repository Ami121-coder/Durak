package androidx.work.impl.foreground;

/* loaded from: classes.dex */
class SystemForegroundService$c implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f8606b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ SystemForegroundService f8607c;

    SystemForegroundService$c(SystemForegroundService systemForegroundService, int i4) {
        this.f8607c = systemForegroundService;
        this.f8606b = i4;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8607c.f.cancel(this.f8606b);
    }
}
