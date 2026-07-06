package androidx.media3.exoplayer.video;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.o;
import androidx.media3.exoplayer.p;
import t1.l;
import t1.m;
import t1.n;
import t1.q;
import t1.r;
import t1.s;
import t1.t;
import t1.u;
import v0.h0;
import y0.n0;

/* loaded from: classes.dex */
public interface i {

    /* loaded from: classes.dex */
    public static final class a {
        private final Handler a;

        /* renamed from: b, reason: collision with root package name */
        private final i f7289b;

        public a(Handler handler, i iVar) {
            this.a = iVar != null ? (Handler) y0.a.e(handler) : null;
            this.f7289b = iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(String str, long j2, long j4) {
            ((i) n0.h(this.f7289b)).e(str, j2, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r(String str) {
            ((i) n0.h(this.f7289b)).d(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s(o oVar) {
            oVar.c();
            ((i) n0.h(this.f7289b)).s(oVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t(int i4, long j2) {
            ((i) n0.h(this.f7289b)).o(i4, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u(o oVar) {
            ((i) n0.h(this.f7289b)).i(oVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(androidx.media3.common.a aVar, p pVar) {
            ((i) n0.h(this.f7289b)).r(aVar, pVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Object obj, long j2) {
            ((i) n0.h(this.f7289b)).p(obj, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(long j2, int i4) {
            ((i) n0.h(this.f7289b)).w(j2, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(Exception exc) {
            ((i) n0.h(this.f7289b)).m(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(h0 h0Var) {
            ((i) n0.h(this.f7289b)).onVideoSizeChanged(h0Var);
        }

        public void A(Object obj) {
            if (this.a != null) {
                this.a.post(new t1.o(this, obj, SystemClock.elapsedRealtime()));
            }
        }

        public void B(long j2, int i4) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new t1.p(this, j2, i4));
            }
        }

        public void C(Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new q(this, exc));
            }
        }

        public void D(h0 h0Var) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new m(this, h0Var));
            }
        }

        public void k(String str, long j2, long j4) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new l(this, str, j2, j4));
            }
        }

        public void l(String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new u(this, str));
            }
        }

        public void m(o oVar) {
            oVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new t(this, oVar));
            }
        }

        public void n(int i4, long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new n(this, i4, j2));
            }
        }

        public void o(o oVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new r(this, oVar));
            }
        }

        public void p(androidx.media3.common.a aVar, p pVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new s(this, aVar, pVar));
            }
        }
    }

    void d(String str);

    void e(String str, long j2, long j4);

    void i(o oVar);

    void m(Exception exc);

    void o(int i4, long j2);

    void onVideoSizeChanged(h0 h0Var);

    void p(Object obj, long j2);

    void r(androidx.media3.common.a aVar, p pVar);

    void s(o oVar);

    void w(long j2, int i4);
}
