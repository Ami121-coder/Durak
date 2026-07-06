package androidx.media3.exoplayer;

import android.os.Looper;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class n2 {
    private final b a;

    /* renamed from: b, reason: collision with root package name */
    private final a f6695b;

    /* renamed from: c, reason: collision with root package name */
    private final y0.d f6696c;

    /* renamed from: d, reason: collision with root package name */
    private final v0.b0 f6697d;

    /* renamed from: e, reason: collision with root package name */
    private int f6698e;

    /* renamed from: f, reason: collision with root package name */
    private Object f6699f;

    /* renamed from: g, reason: collision with root package name */
    private Looper f6700g;

    /* renamed from: h, reason: collision with root package name */
    private int f6701h;

    /* renamed from: i, reason: collision with root package name */
    private long f6702i = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6703j = true;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6704k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6705l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6706m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6707n;

    /* loaded from: classes.dex */
    public interface a {
        void f(n2 n2Var);
    }

    /* loaded from: classes.dex */
    public interface b {
        void handleMessage(int i4, Object obj);
    }

    public n2(a aVar, b bVar, v0.b0 b0Var, int i4, y0.d dVar, Looper looper) {
        this.f6695b = aVar;
        this.a = bVar;
        this.f6697d = b0Var;
        this.f6700g = looper;
        this.f6696c = dVar;
        this.f6701h = i4;
    }

    public synchronized boolean a(long j2) {
        boolean z4;
        try {
            y0.a.g(this.f6704k);
            y0.a.g(this.f6700g.getThread() != Thread.currentThread());
            long elapsedRealtime = this.f6696c.elapsedRealtime() + j2;
            while (true) {
                z4 = this.f6706m;
                if (z4 || j2 <= 0) {
                    break;
                }
                this.f6696c.b();
                wait(j2);
                j2 = elapsedRealtime - this.f6696c.elapsedRealtime();
            }
            if (!z4) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f6705l;
    }

    public boolean b() {
        return this.f6703j;
    }

    public Looper c() {
        return this.f6700g;
    }

    public int d() {
        return this.f6701h;
    }

    public Object e() {
        return this.f6699f;
    }

    public long f() {
        return this.f6702i;
    }

    public b g() {
        return this.a;
    }

    public v0.b0 h() {
        return this.f6697d;
    }

    public int i() {
        return this.f6698e;
    }

    public synchronized boolean j() {
        return this.f6707n;
    }

    public synchronized void k(boolean z4) {
        this.f6705l = z4 | this.f6705l;
        this.f6706m = true;
        notifyAll();
    }

    public n2 l() {
        y0.a.g(!this.f6704k);
        if (this.f6702i == -9223372036854775807L) {
            y0.a.a(this.f6703j);
        }
        this.f6704k = true;
        this.f6695b.f(this);
        return this;
    }

    public n2 m(Object obj) {
        y0.a.g(!this.f6704k);
        this.f6699f = obj;
        return this;
    }

    public n2 n(int i4) {
        y0.a.g(!this.f6704k);
        this.f6698e = i4;
        return this;
    }
}
