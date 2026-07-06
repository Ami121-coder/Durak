package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.exoplayer.source.r;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import y0.n0;

/* loaded from: classes.dex */
public interface s {

    /* loaded from: classes.dex */
    public static class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final r.b f7062b;

        /* renamed from: c, reason: collision with root package name */
        private final CopyOnWriteArrayList f7063c;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: androidx.media3.exoplayer.source.s$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0059a {
            public Handler a;

            /* renamed from: b, reason: collision with root package name */
            public s f7064b;

            public C0059a(Handler handler, s sVar) {
                this.a = handler;
                this.f7064b = sVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i4, r.b bVar) {
            this.f7063c = copyOnWriteArrayList;
            this.a = i4;
            this.f7062b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(s sVar, n1.j jVar) {
            sVar.L(this.a, this.f7062b, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(s sVar, n1.i iVar, n1.j jVar) {
            sVar.B(this.a, this.f7062b, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(s sVar, n1.i iVar, n1.j jVar) {
            sVar.y(this.a, this.f7062b, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void m(s sVar, n1.i iVar, n1.j jVar, IOException iOException, boolean z4) {
            sVar.A(this.a, this.f7062b, iVar, jVar, iOException, z4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(s sVar, n1.i iVar, n1.j jVar) {
            sVar.M(this.a, this.f7062b, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(s sVar, r.b bVar, n1.j jVar) {
            sVar.R(this.a, bVar, jVar);
        }

        public void A(n1.i iVar, n1.j jVar) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.n(this, c0059a.f7064b, iVar, jVar));
            }
        }

        public void B(s sVar) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                if (c0059a.f7064b == sVar) {
                    this.f7063c.remove(c0059a);
                }
            }
        }

        public void C(int i4, long j2, long j4) {
            D(new n1.j(1, i4, null, 3, null, n0.j1(j2), n0.j1(j4)));
        }

        public void D(n1.j jVar) {
            r.b bVar = (r.b) y0.a.e(this.f7062b);
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.r(this, c0059a.f7064b, bVar, jVar));
            }
        }

        public a E(int i4, r.b bVar) {
            return new a(this.f7063c, i4, bVar);
        }

        public void g(Handler handler, s sVar) {
            y0.a.e(handler);
            y0.a.e(sVar);
            this.f7063c.add(new C0059a(handler, sVar));
        }

        public void h(int i4, androidx.media3.common.a aVar, int i5, Object obj, long j2) {
            i(new n1.j(1, i4, aVar, i5, obj, n0.j1(j2), -9223372036854775807L));
        }

        public void i(n1.j jVar) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.m(this, c0059a.f7064b, jVar));
            }
        }

        public void p(n1.i iVar, int i4) {
            q(iVar, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void q(n1.i iVar, int i4, int i5, androidx.media3.common.a aVar, int i6, Object obj, long j2, long j4) {
            r(iVar, new n1.j(i4, i5, aVar, i6, obj, n0.j1(j2), n0.j1(j4)));
        }

        public void r(n1.i iVar, n1.j jVar) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.q(this, c0059a.f7064b, iVar, jVar));
            }
        }

        public void s(n1.i iVar, int i4) {
            t(iVar, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void t(n1.i iVar, int i4, int i5, androidx.media3.common.a aVar, int i6, Object obj, long j2, long j4) {
            u(iVar, new n1.j(i4, i5, aVar, i6, obj, n0.j1(j2), n0.j1(j4)));
        }

        public void u(n1.i iVar, n1.j jVar) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.o(this, c0059a.f7064b, iVar, jVar));
            }
        }

        public void v(n1.i iVar, int i4, int i5, androidx.media3.common.a aVar, int i6, Object obj, long j2, long j4, IOException iOException, boolean z4) {
            x(iVar, new n1.j(i4, i5, aVar, i6, obj, n0.j1(j2), n0.j1(j4)), iOException, z4);
        }

        public void w(n1.i iVar, int i4, IOException iOException, boolean z4) {
            v(iVar, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z4);
        }

        public void x(n1.i iVar, n1.j jVar, IOException iOException, boolean z4) {
            Iterator it = this.f7063c.iterator();
            while (it.hasNext()) {
                C0059a c0059a = (C0059a) it.next();
                n0.O0(c0059a.a, new n1.p(this, c0059a.f7064b, iVar, jVar, iOException, z4));
            }
        }

        public void y(n1.i iVar, int i4) {
            z(iVar, i4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
        }

        public void z(n1.i iVar, int i4, int i5, androidx.media3.common.a aVar, int i6, Object obj, long j2, long j4) {
            A(iVar, new n1.j(i4, i5, aVar, i6, obj, n0.j1(j2), n0.j1(j4)));
        }
    }

    void A(int i4, r.b bVar, n1.i iVar, n1.j jVar, IOException iOException, boolean z4);

    void B(int i4, r.b bVar, n1.i iVar, n1.j jVar);

    void L(int i4, r.b bVar, n1.j jVar);

    void M(int i4, r.b bVar, n1.i iVar, n1.j jVar);

    void R(int i4, r.b bVar, n1.j jVar);

    void y(int i4, r.b bVar, n1.i iVar, n1.j jVar);
}
