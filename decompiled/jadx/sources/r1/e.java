package r1;

import android.os.Handler;
import b1.n;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public interface e {

    /* loaded from: classes.dex */
    public interface a {

        /* renamed from: r1.e$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0126a {
            private final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: r1.e$a$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0127a {
                private final Handler a;

                /* renamed from: b, reason: collision with root package name */
                private final a f13328b;

                /* renamed from: c, reason: collision with root package name */
                private boolean f13329c;

                public C0127a(Handler handler, a aVar) {
                    this.a = handler;
                    this.f13328b = aVar;
                }

                public void d() {
                    this.f13329c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void d(C0127a c0127a, int i4, long j2, long j4) {
                c0127a.f13328b.C(i4, j2, j4);
            }

            public void b(Handler handler, a aVar) {
                y0.a.e(handler);
                y0.a.e(aVar);
                e(aVar);
                this.a.add(new C0127a(handler, aVar));
            }

            public void c(int i4, long j2, long j4) {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    C0127a c0127a = (C0127a) it.next();
                    if (!c0127a.f13329c) {
                        c0127a.a.post(new d(c0127a, i4, j2, j4));
                    }
                }
            }

            public void e(a aVar) {
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    C0127a c0127a = (C0127a) it.next();
                    if (c0127a.f13328b == aVar) {
                        c0127a.d();
                        this.a.remove(c0127a);
                    }
                }
            }
        }

        void C(int i4, long j2, long j4);
    }

    long a();

    n b();

    long c();

    void e(Handler handler, a aVar);

    void i(a aVar);
}
