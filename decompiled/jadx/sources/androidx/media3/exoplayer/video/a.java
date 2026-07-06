package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.appcompat.app.b0;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.video.VideoSink;
import androidx.media3.exoplayer.video.a;
import androidx.media3.exoplayer.video.h;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import t1.v;
import v0.f0;
import v0.g0;
import v0.h0;
import v0.k;
import v0.m;
import v0.p;
import v0.y;
import y0.c0;
import y0.j;
import y0.n0;

/* loaded from: classes.dex */
public final class a implements v, g0 {

    /* renamed from: n, reason: collision with root package name */
    private static final Executor f7204n = new t1.b();
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final h f7205b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.g f7206c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.video.h f7207d;

    /* renamed from: e, reason: collision with root package name */
    private final y.a f7208e;

    /* renamed from: f, reason: collision with root package name */
    private final y0.d f7209f;

    /* renamed from: g, reason: collision with root package name */
    private final CopyOnWriteArraySet f7210g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.media3.common.a f7211h;

    /* renamed from: i, reason: collision with root package name */
    private t1.i f7212i;

    /* renamed from: j, reason: collision with root package name */
    private j f7213j;

    /* renamed from: k, reason: collision with root package name */
    private Pair f7214k;

    /* renamed from: l, reason: collision with root package name */
    private int f7215l;

    /* renamed from: m, reason: collision with root package name */
    private int f7216m;

    /* loaded from: classes.dex */
    public static final class b {
        private final Context a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.media3.exoplayer.video.g f7217b;

        /* renamed from: c, reason: collision with root package name */
        private f0.a f7218c;

        /* renamed from: d, reason: collision with root package name */
        private y.a f7219d;

        /* renamed from: e, reason: collision with root package name */
        private y0.d f7220e = y0.d.a;

        /* renamed from: f, reason: collision with root package name */
        private boolean f7221f;

        public b(Context context, androidx.media3.exoplayer.video.g gVar) {
            this.a = context.getApplicationContext();
            this.f7217b = gVar;
        }

        public a e() {
            y0.a.g(!this.f7221f);
            if (this.f7219d == null) {
                if (this.f7218c == null) {
                    this.f7218c = new e();
                }
                this.f7219d = new f(this.f7218c);
            }
            a aVar = new a(this);
            this.f7221f = true;
            return aVar;
        }

        public b f(y0.d dVar) {
            this.f7220e = dVar;
            return this;
        }
    }

    /* loaded from: classes.dex */
    private final class c implements h.a {
        private c() {
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void a() {
            Iterator it = a.this.f7210g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).n(a.this);
            }
            a.q(a.this);
            b0.a(y0.a.i(null));
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void b(long j2, long j4, long j5, boolean z4) {
            if (z4 && a.this.f7214k != null) {
                Iterator it = a.this.f7210g.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).s(a.this);
                }
            }
            if (a.this.f7212i != null) {
                a.this.f7212i.a(j4, a.this.f7209f.nanoTime(), a.this.f7211h == null ? new a.b().K() : a.this.f7211h, null);
            }
            a.q(a.this);
            b0.a(y0.a.i(null));
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.h.a
        public void onVideoSizeChanged(h0 h0Var) {
            a.this.f7211h = new a.b().v0(h0Var.a).Y(h0Var.f13953b).o0("video/raw").K();
            Iterator it = a.this.f7210g.iterator();
            while (it.hasNext()) {
                ((d) it.next()).u(a.this, h0Var);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void n(a aVar);

        void s(a aVar);

        void u(a aVar, h0 h0Var);
    }

    /* loaded from: classes.dex */
    private static final class e implements f0.a {
        private static final Supplier a = Suppliers.memoize(new Supplier() { // from class: androidx.media3.exoplayer.video.b
            public final Object get() {
                f0.a b2;
                b2 = a.e.b();
                return b2;
            }
        });

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ f0.a b() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (f0.a) y0.a.e(cls.getMethod("build", new Class[0]).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), new Object[0]));
            } catch (Exception e4) {
                throw new IllegalStateException(e4);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class f implements y.a {
        private final f0.a a;

        public f(f0.a aVar) {
            this.a = aVar;
        }

        @Override // v0.y.a
        public y a(Context context, v0.h hVar, k kVar, g0 g0Var, Executor executor, List list, long j2) {
            try {
            } catch (Exception e4) {
                e = e4;
            }
            try {
                ((y.a) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(f0.a.class).newInstance(this.a)).a(context, hVar, kVar, g0Var, executor, list, j2);
                return null;
            } catch (Exception e5) {
                e = e5;
                throw VideoFrameProcessingException.a(e);
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class g {
        private static Constructor a;

        /* renamed from: b, reason: collision with root package name */
        private static Method f7222b;

        /* renamed from: c, reason: collision with root package name */
        private static Method f7223c;

        public static m a(float f4) {
            try {
                b();
                Object newInstance = a.newInstance(new Object[0]);
                f7222b.invoke(newInstance, Float.valueOf(f4));
                b0.a(y0.a.e(f7223c.invoke(newInstance, new Object[0])));
                return null;
            } catch (Exception e4) {
                throw new IllegalStateException(e4);
            }
        }

        private static void b() {
            if (a == null || f7222b == null || f7223c == null) {
                Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                a = cls.getConstructor(new Class[0]);
                f7222b = cls.getMethod("setRotationDegrees", Float.TYPE);
                f7223c = cls.getMethod("build", new Class[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class h implements VideoSink, d {
        private final Context a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7224b;

        /* renamed from: d, reason: collision with root package name */
        private androidx.media3.common.a f7226d;

        /* renamed from: e, reason: collision with root package name */
        private int f7227e;

        /* renamed from: f, reason: collision with root package name */
        private long f7228f;

        /* renamed from: g, reason: collision with root package name */
        private long f7229g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7230h;

        /* renamed from: k, reason: collision with root package name */
        private boolean f7233k;

        /* renamed from: l, reason: collision with root package name */
        private long f7234l;

        /* renamed from: c, reason: collision with root package name */
        private final ArrayList f7225c = new ArrayList();

        /* renamed from: i, reason: collision with root package name */
        private long f7231i = -9223372036854775807L;

        /* renamed from: j, reason: collision with root package name */
        private long f7232j = -9223372036854775807L;

        /* renamed from: m, reason: collision with root package name */
        private VideoSink.a f7235m = VideoSink.a.a;

        /* renamed from: n, reason: collision with root package name */
        private Executor f7236n = a.f7204n;

        public h(Context context) {
            this.a = context;
            this.f7224b = n0.Z(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A(VideoSink.a aVar) {
            aVar.c((VideoSink) y0.a.i(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B(VideoSink.a aVar, h0 h0Var) {
            aVar.b(this, h0Var);
        }

        private void C() {
            if (this.f7226d == null) {
                return;
            }
            new ArrayList().addAll(this.f7225c);
            androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.f7226d);
            b0.a(y0.a.i(null));
            new p.b(a.y(aVar.A), aVar.f5732t, aVar.f5733u).b(aVar.f5736x).a();
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(VideoSink.a aVar) {
            aVar.a(this);
        }

        public void D(List list) {
            this.f7225c.clear();
            this.f7225c.addAll(list);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void a(Surface surface, c0 c0Var) {
            a.this.H(surface, c0Var);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void b() {
            a.this.f7206c.a();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public long c(long j2, boolean z4) {
            y0.a.g(isInitialized());
            y0.a.g(this.f7224b != -1);
            long j4 = this.f7234l;
            if (j4 != -9223372036854775807L) {
                if (!a.this.z(j4)) {
                    return -9223372036854775807L;
                }
                C();
                this.f7234l = -9223372036854775807L;
            }
            b0.a(y0.a.i(null));
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void d() {
            a.this.f7206c.l();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void e(long j2, long j4) {
            try {
                a.this.G(j2, j4);
            } catch (ExoPlaybackException e4) {
                androidx.media3.common.a aVar = this.f7226d;
                if (aVar == null) {
                    aVar = new a.b().K();
                }
                throw new VideoSink.VideoSinkException(e4, aVar);
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void f(List list) {
            if (this.f7225c.equals(list)) {
                return;
            }
            D(list);
            C();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void g(int i4, androidx.media3.common.a aVar) {
            int i5;
            y0.a.g(isInitialized());
            if (i4 != 1 && i4 != 2) {
                throw new UnsupportedOperationException("Unsupported input type " + i4);
            }
            a.this.f7206c.p(aVar.f5734v);
            if (i4 == 1 && n0.a < 21 && (i5 = aVar.f5735w) != -1 && i5 != 0) {
                g.a(i5);
            }
            this.f7227e = i4;
            this.f7226d = aVar;
            if (this.f7233k) {
                y0.a.g(this.f7232j != -9223372036854775807L);
                this.f7234l = this.f7232j;
            } else {
                C();
                this.f7233k = true;
                this.f7234l = -9223372036854775807L;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void h(long j2, long j4) {
            this.f7230h |= (this.f7228f == j2 && this.f7229g == j4) ? false : true;
            this.f7228f = j2;
            this.f7229g = j4;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean i() {
            return n0.y0(this.a);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isEnded() {
            if (isInitialized()) {
                long j2 = this.f7231i;
                if (j2 != -9223372036854775807L && a.this.z(j2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isInitialized() {
            return false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isReady() {
            return isInitialized() && a.this.C();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void j(androidx.media3.common.a aVar) {
            y0.a.g(!isInitialized());
            a.t(a.this, aVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void k(boolean z4) {
            a.this.f7206c.h(z4);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public Surface l() {
            y0.a.g(isInitialized());
            b0.a(y0.a.i(null));
            throw null;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void m() {
            a.this.f7206c.k();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void n(a aVar) {
            final VideoSink.a aVar2 = this.f7235m;
            this.f7236n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.d
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.this.A(aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void o() {
            a.this.f7206c.g();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void p(t1.i iVar) {
            a.this.J(iVar);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void q(float f4) {
            a.this.I(f4);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void r() {
            a.this.v();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void release() {
            a.this.F();
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void s(a aVar) {
            final VideoSink.a aVar2 = this.f7235m;
            this.f7236n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.e
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.this.z(aVar2);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void t(boolean z4) {
            if (isInitialized()) {
                throw null;
            }
            this.f7233k = false;
            this.f7231i = -9223372036854775807L;
            this.f7232j = -9223372036854775807L;
            a.this.w();
            if (z4) {
                a.this.f7206c.m();
            }
        }

        @Override // androidx.media3.exoplayer.video.a.d
        public void u(a aVar, final h0 h0Var) {
            final VideoSink.a aVar2 = this.f7235m;
            this.f7236n.execute(new Runnable() { // from class: androidx.media3.exoplayer.video.c
                @Override // java.lang.Runnable
                public final void run() {
                    a.h.this.B(aVar2, h0Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void v(VideoSink.a aVar, Executor executor) {
            this.f7235m = aVar;
            this.f7236n = executor;
        }
    }

    private a(b bVar) {
        Context context = bVar.a;
        this.a = context;
        h hVar = new h(context);
        this.f7205b = hVar;
        y0.d dVar = bVar.f7220e;
        this.f7209f = dVar;
        androidx.media3.exoplayer.video.g gVar = bVar.f7217b;
        this.f7206c = gVar;
        gVar.o(dVar);
        this.f7207d = new androidx.media3.exoplayer.video.h(new c(), gVar);
        this.f7208e = (y.a) y0.a.i(bVar.f7219d);
        this.f7210g = new CopyOnWriteArraySet();
        this.f7216m = 0;
        u(hVar);
    }

    private f0 A(androidx.media3.common.a aVar) {
        y0.a.g(this.f7216m == 0);
        v0.h y4 = y(aVar.A);
        if (y4.f13938c == 7 && n0.a < 34) {
            y4 = y4.a().e(6).a();
        }
        v0.h hVar = y4;
        j a = this.f7209f.a((Looper) y0.a.i(Looper.myLooper()), null);
        this.f7213j = a;
        try {
            y.a aVar2 = this.f7208e;
            Context context = this.a;
            k kVar = k.a;
            Objects.requireNonNull(a);
            aVar2.a(context, hVar, kVar, this, new t1.a(a), ImmutableList.of(), 0L);
            Pair pair = this.f7214k;
            if (pair == null) {
                throw null;
            }
            Surface surface = (Surface) pair.first;
            c0 c0Var = (c0) pair.second;
            E(surface, c0Var.b(), c0Var.a());
            throw null;
        } catch (VideoFrameProcessingException e4) {
            throw new VideoSink.VideoSinkException(e4, aVar);
        }
    }

    private boolean B() {
        return this.f7216m == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C() {
        return this.f7215l == 0 && this.f7207d.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(Runnable runnable) {
    }

    private void E(Surface surface, int i4, int i5) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(float f4) {
        this.f7207d.j(f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(t1.i iVar) {
        this.f7212i = iVar;
    }

    static /* synthetic */ y q(a aVar) {
        aVar.getClass();
        return null;
    }

    static /* synthetic */ f0 t(a aVar, androidx.media3.common.a aVar2) {
        aVar.A(aVar2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        if (B()) {
            this.f7215l++;
            this.f7207d.b();
            ((j) y0.a.i(this.f7213j)).f(new t1.c(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        int i4 = this.f7215l - 1;
        this.f7215l = i4;
        if (i4 > 0) {
            return;
        }
        if (i4 < 0) {
            throw new IllegalStateException(String.valueOf(this.f7215l));
        }
        this.f7207d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static v0.h y(v0.h hVar) {
        return (hVar == null || !hVar.g()) ? v0.h.f13929h : hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z(long j2) {
        return this.f7215l == 0 && this.f7207d.d(j2);
    }

    public void F() {
        if (this.f7216m == 2) {
            return;
        }
        j jVar = this.f7213j;
        if (jVar != null) {
            jVar.d(null);
        }
        this.f7214k = null;
        this.f7216m = 2;
    }

    public void G(long j2, long j4) {
        if (this.f7215l == 0) {
            this.f7207d.h(j2, j4);
        }
    }

    public void H(Surface surface, c0 c0Var) {
        Pair pair = this.f7214k;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((c0) this.f7214k.second).equals(c0Var)) {
            return;
        }
        this.f7214k = Pair.create(surface, c0Var);
        E(surface, c0Var.b(), c0Var.a());
    }

    @Override // t1.v
    public androidx.media3.exoplayer.video.g a() {
        return this.f7206c;
    }

    @Override // t1.v
    public VideoSink b() {
        return this.f7205b;
    }

    public void u(d dVar) {
        this.f7210g.add(dVar);
    }

    public void v() {
        c0 c0Var = c0.f14575c;
        E(null, c0Var.b(), c0Var.a());
        this.f7214k = null;
    }
}
