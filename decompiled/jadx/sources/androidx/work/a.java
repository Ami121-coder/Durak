package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class a {
    final Executor a;

    /* renamed from: b, reason: collision with root package name */
    final Executor f8503b;

    /* renamed from: c, reason: collision with root package name */
    final t f8504c;

    /* renamed from: d, reason: collision with root package name */
    final i f8505d;

    /* renamed from: e, reason: collision with root package name */
    final p f8506e;

    /* renamed from: f, reason: collision with root package name */
    final String f8507f;

    /* renamed from: g, reason: collision with root package name */
    final int f8508g;

    /* renamed from: h, reason: collision with root package name */
    final int f8509h;

    /* renamed from: i, reason: collision with root package name */
    final int f8510i;

    /* renamed from: j, reason: collision with root package name */
    final int f8511j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f8512k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class ThreadFactoryC0080a implements ThreadFactory {
        private final AtomicInteger a = new AtomicInteger(0);

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f8513b;

        ThreadFactoryC0080a(boolean z4) {
            this.f8513b = z4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f8513b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        Executor a;

        /* renamed from: b, reason: collision with root package name */
        t f8515b;

        /* renamed from: c, reason: collision with root package name */
        i f8516c;

        /* renamed from: d, reason: collision with root package name */
        Executor f8517d;

        /* renamed from: e, reason: collision with root package name */
        p f8518e;

        /* renamed from: f, reason: collision with root package name */
        String f8519f;

        /* renamed from: g, reason: collision with root package name */
        int f8520g = 4;

        /* renamed from: h, reason: collision with root package name */
        int f8521h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f8522i = Integer.MAX_VALUE;

        /* renamed from: j, reason: collision with root package name */
        int f8523j = 20;

        public a a() {
            return new a(this);
        }
    }

    a(b bVar) {
        Executor executor = bVar.a;
        if (executor == null) {
            this.a = a(false);
        } else {
            this.a = executor;
        }
        Executor executor2 = bVar.f8517d;
        if (executor2 == null) {
            this.f8512k = true;
            this.f8503b = a(true);
        } else {
            this.f8512k = false;
            this.f8503b = executor2;
        }
        t tVar = bVar.f8515b;
        if (tVar == null) {
            this.f8504c = t.c();
        } else {
            this.f8504c = tVar;
        }
        i iVar = bVar.f8516c;
        if (iVar == null) {
            this.f8505d = i.c();
        } else {
            this.f8505d = iVar;
        }
        p pVar = bVar.f8518e;
        if (pVar == null) {
            this.f8506e = new s3.a();
        } else {
            this.f8506e = pVar;
        }
        this.f8508g = bVar.f8520g;
        this.f8509h = bVar.f8521h;
        this.f8510i = bVar.f8522i;
        this.f8511j = bVar.f8523j;
        this.f8507f = bVar.f8519f;
    }

    private Executor a(boolean z4) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z4));
    }

    private ThreadFactory b(boolean z4) {
        return new ThreadFactoryC0080a(z4);
    }

    public String c() {
        return this.f8507f;
    }

    public g d() {
        return null;
    }

    public Executor e() {
        return this.a;
    }

    public i f() {
        return this.f8505d;
    }

    public int g() {
        return this.f8510i;
    }

    public int h() {
        return Build.VERSION.SDK_INT == 23 ? this.f8511j / 2 : this.f8511j;
    }

    public int i() {
        return this.f8509h;
    }

    public int j() {
        return this.f8508g;
    }

    public p k() {
        return this.f8506e;
    }

    public Executor l() {
        return this.f8503b;
    }

    public t m() {
        return this.f8504c;
    }
}
