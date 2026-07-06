package androidx.recyclerview.widget;

import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class c {
    private final Executor a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f7814b;

    /* renamed from: c, reason: collision with root package name */
    private final h.f f7815c;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d, reason: collision with root package name */
        private static final Object f7816d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private static Executor f7817e;
        private Executor a;

        /* renamed from: b, reason: collision with root package name */
        private Executor f7818b;

        /* renamed from: c, reason: collision with root package name */
        private final h.f f7819c;

        public a(h.f fVar) {
            this.f7819c = fVar;
        }

        public c a() {
            if (this.f7818b == null) {
                synchronized (f7816d) {
                    try {
                        if (f7817e == null) {
                            f7817e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f7818b = f7817e;
            }
            return new c(this.a, this.f7818b, this.f7819c);
        }
    }

    c(Executor executor, Executor executor2, h.f fVar) {
        this.a = executor;
        this.f7814b = executor2;
        this.f7815c = fVar;
    }

    public Executor a() {
        return this.f7814b;
    }

    public h.f b() {
        return this.f7815c;
    }

    public Executor c() {
        return this.a;
    }
}
