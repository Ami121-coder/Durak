package a4;

import androidx.work.WorkerParameters;

/* loaded from: classes.dex */
public class l implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    private s3.j f1915b;

    /* renamed from: c, reason: collision with root package name */
    private String f1916c;

    /* renamed from: d, reason: collision with root package name */
    private WorkerParameters.a f1917d;

    public l(s3.j jVar, String str, WorkerParameters.a aVar) {
        this.f1915b = jVar;
        this.f1916c = str;
        this.f1917d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f1915b.m().k(this.f1916c, this.f1917d);
    }
}
