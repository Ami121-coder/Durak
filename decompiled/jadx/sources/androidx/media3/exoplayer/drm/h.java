package androidx.media3.exoplayer.drm;

import android.os.Handler;
import androidx.media3.exoplayer.source.r;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import y0.n0;

/* loaded from: classes.dex */
public interface h {

    /* loaded from: classes.dex */
    public static class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final r.b f6444b;

        /* renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f6445c;

        /* renamed from: androidx.media3.exoplayer.drm.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0057a {
            public Handler a;

            /* renamed from: b, reason: collision with root package name */
            public h f6446b;

            public C0057a(Handler handler, h hVar) {
                this.a = handler;
                this.f6446b = hVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i4, r.b bVar) {
            this.f6445c = copyOnWriteArrayList;
            this.a = i4;
            this.f6444b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(h hVar) {
            hVar.G(this.a, this.f6444b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(h hVar) {
            hVar.N(this.a, this.f6444b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(h hVar) {
            hVar.Q(this.a, this.f6444b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(h hVar, int i4) {
            hVar.K(this.a, this.f6444b);
            hVar.J(this.a, this.f6444b, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(h hVar, Exception exc) {
            hVar.O(this.a, this.f6444b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(h hVar) {
            hVar.W(this.a, this.f6444b);
        }

        public void g(Handler handler, h hVar) {
            y0.a.e(handler);
            y0.a.e(hVar);
            this.f6445c.add(new C0057a(handler, hVar));
        }

        public void h() {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.k(this, c0057a.f6446b));
            }
        }

        public void i() {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.i(this, c0057a.f6446b));
            }
        }

        public void j() {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.j(this, c0057a.f6446b));
            }
        }

        public void k(int i4) {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.g(this, c0057a.f6446b, i4));
            }
        }

        public void l(Exception exc) {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.f(this, c0057a.f6446b, exc));
            }
        }

        public void m() {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                n0.O0(c0057a.a, new i1.h(this, c0057a.f6446b));
            }
        }

        public void t(h hVar) {
            Iterator it = this.f6445c.iterator();
            while (it.hasNext()) {
                C0057a c0057a = (C0057a) it.next();
                if (c0057a.f6446b == hVar) {
                    this.f6445c.remove(c0057a);
                }
            }
        }

        public a u(int i4, r.b bVar) {
            return new a(this.f6445c, i4, bVar);
        }
    }

    void G(int i4, r.b bVar);

    void J(int i4, r.b bVar, int i5);

    void K(int i4, r.b bVar);

    void N(int i4, r.b bVar);

    void O(int i4, r.b bVar, Exception exc);

    void Q(int i4, r.b bVar);

    void W(int i4, r.b bVar);
}
