package androidx.core.os;

import android.os.CancellationSignal;

/* loaded from: classes.dex */
public final class e {
    private boolean a;

    /* renamed from: b, reason: collision with root package name */
    private a f4611b;

    /* renamed from: c, reason: collision with root package name */
    private Object f4612c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4613d;

    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    private void c() {
        while (this.f4613d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                this.f4613d = true;
                a aVar = this.f4611b;
                Object obj = this.f4612c;
                if (aVar != null) {
                    try {
                        aVar.a();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f4613d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f4613d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f4611b == aVar) {
                    return;
                }
                this.f4611b = aVar;
                if (this.a && aVar != null) {
                    aVar.a();
                }
            } finally {
            }
        }
    }
}
