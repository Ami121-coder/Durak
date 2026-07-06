package e1;

import android.os.Looper;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.o;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.source.s;
import java.util.List;
import r1.e;
import v0.w;

/* loaded from: classes.dex */
public interface a extends w.d, s, e.a, androidx.media3.exoplayer.drm.h {
    void S(c cVar);

    void U(w wVar, Looper looper);

    void a(AudioSink.a aVar);

    void b(AudioSink.a aVar);

    void c(Exception exc);

    void d(String str);

    void e(String str, long j2, long j4);

    void f(String str);

    void g(String str, long j2, long j4);

    void h(o oVar);

    void i(o oVar);

    void k(long j2);

    void l(androidx.media3.common.a aVar, p pVar);

    void m(Exception exc);

    void n(o oVar);

    void o(int i4, long j2);

    void p(Object obj, long j2);

    void r(androidx.media3.common.a aVar, p pVar);

    void release();

    void s(o oVar);

    void t(Exception exc);

    void v(int i4, long j2, long j4);

    void w(long j2, int i4);

    void z(List list, r.b bVar);
}
