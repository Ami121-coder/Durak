package androidx.media3.exoplayer.audio;

import android.os.Handler;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.o;
import androidx.media3.exoplayer.p;
import f1.q;
import f1.r;
import f1.s;
import y0.n0;

/* loaded from: classes.dex */
public interface e {

    /* loaded from: classes.dex */
    public static final class a {
        private final Handler a;

        /* renamed from: b, reason: collision with root package name */
        private final e f6173b;

        public a(Handler handler, e eVar) {
            this.a = eVar != null ? (Handler) y0.a.e(handler) : null;
            this.f6173b = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(String str) {
            ((e) n0.h(this.f6173b)).f(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B(o oVar) {
            oVar.c();
            ((e) n0.h(this.f6173b)).n(oVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void C(o oVar) {
            ((e) n0.h(this.f6173b)).h(oVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void D(androidx.media3.common.a aVar, p pVar) {
            ((e) n0.h(this.f6173b)).l(aVar, pVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void E(long j2) {
            ((e) n0.h(this.f6173b)).k(j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void F(boolean z4) {
            ((e) n0.h(this.f6173b)).onSkipSilenceEnabledChanged(z4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void G(int i4, long j2, long j4) {
            ((e) n0.h(this.f6173b)).v(i4, j2, j4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(Exception exc) {
            ((e) n0.h(this.f6173b)).t(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w(Exception exc) {
            ((e) n0.h(this.f6173b)).c(exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x(AudioSink.a aVar) {
            ((e) n0.h(this.f6173b)).a(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(AudioSink.a aVar) {
            ((e) n0.h(this.f6173b)).b(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(String str, long j2, long j4) {
            ((e) n0.h(this.f6173b)).g(str, j2, j4);
        }

        public void H(long j2) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new q(this, j2));
            }
        }

        public void I(boolean z4) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new s(this, z4));
            }
        }

        public void J(int i4, long j2, long j4) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new r(this, i4, j2, j4));
            }
        }

        public void m(Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.k(this, exc));
            }
        }

        public void n(Exception exc) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.l(this, exc));
            }
        }

        public void o(AudioSink.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.i(this, aVar));
            }
        }

        public void p(AudioSink.a aVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.j(this, aVar));
            }
        }

        public void q(String str, long j2, long j4) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.n(this, str, j2, j4));
            }
        }

        public void r(String str) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.o(this, str));
            }
        }

        public void s(o oVar) {
            oVar.c();
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.p(this, oVar));
            }
        }

        public void t(o oVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.h(this, oVar));
            }
        }

        public void u(androidx.media3.common.a aVar, p pVar) {
            Handler handler = this.a;
            if (handler != null) {
                handler.post(new f1.m(this, aVar, pVar));
            }
        }
    }

    void a(AudioSink.a aVar);

    void b(AudioSink.a aVar);

    void c(Exception exc);

    void f(String str);

    void g(String str, long j2, long j4);

    void h(o oVar);

    void k(long j2);

    void l(androidx.media3.common.a aVar, p pVar);

    void n(o oVar);

    void onSkipSilenceEnabledChanged(boolean z4);

    void t(Exception exc);

    void v(int i4, long j2, long j4);
}
