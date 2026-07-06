package c0;

import android.graphics.Typeface;
import android.os.Handler;
import c0.g;
import c0.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {
    private final h.c a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f8716b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0093a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h.c f8717b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Typeface f8718c;

        RunnableC0093a(h.c cVar, Typeface typeface) {
            this.f8717b = cVar;
            this.f8718c = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8717b.b(this.f8718c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ h.c f8720b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8721c;

        b(h.c cVar, int i4) {
            this.f8720b = cVar;
            this.f8721c = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8720b.a(this.f8721c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(h.c cVar, Handler handler) {
        this.a = cVar;
        this.f8716b = handler;
    }

    private void a(int i4) {
        this.f8716b.post(new b(this.a, i4));
    }

    private void c(Typeface typeface) {
        this.f8716b.post(new RunnableC0093a(this.a, typeface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(g.e eVar) {
        if (eVar.a()) {
            c(eVar.a);
        } else {
            a(eVar.f8737b);
        }
    }
}
