package y0;

/* loaded from: classes.dex */
public class g {
    private final d a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14587b;

    public g() {
        this(d.a);
    }

    public g(d dVar) {
        this.a = dVar;
    }

    public synchronized void a() {
        while (!this.f14587b) {
            wait();
        }
    }

    public synchronized void b() {
        boolean z4 = false;
        while (!this.f14587b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z4 = true;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean c() {
        boolean z4;
        z4 = this.f14587b;
        this.f14587b = false;
        return z4;
    }

    public synchronized boolean d() {
        return this.f14587b;
    }

    public synchronized boolean e() {
        if (this.f14587b) {
            return false;
        }
        this.f14587b = true;
        notifyAll();
        return true;
    }
}
