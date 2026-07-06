package androidx.media3.exoplayer.dash;

import android.os.Handler;
import android.os.Message;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.source.e0;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import v0.i;
import v1.r0;
import v1.s0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class f implements Handler.Callback {

    /* renamed from: b, reason: collision with root package name */
    private final r1.b f6354b;

    /* renamed from: c, reason: collision with root package name */
    private final b f6355c;

    /* renamed from: g, reason: collision with root package name */
    private h1.c f6359g;

    /* renamed from: h, reason: collision with root package name */
    private long f6360h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6361i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6362j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6363k;

    /* renamed from: f, reason: collision with root package name */
    private final TreeMap f6358f = new TreeMap();

    /* renamed from: e, reason: collision with root package name */
    private final Handler f6357e = n0.A(this);

    /* renamed from: d, reason: collision with root package name */
    private final g2.a f6356d = new g2.a();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6364b;

        public a(long j2, long j4) {
            this.a = j2;
            this.f6364b = j4;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(long j2);

        void b();
    }

    /* loaded from: classes.dex */
    public final class c implements s0 {
        private final e0 a;

        /* renamed from: b, reason: collision with root package name */
        private final n1 f6365b = new n1();

        /* renamed from: c, reason: collision with root package name */
        private final e2.b f6366c = new e2.b();

        /* renamed from: d, reason: collision with root package name */
        private long f6367d = -9223372036854775807L;

        c(r1.b bVar) {
            this.a = e0.l(bVar);
        }

        private e2.b g() {
            this.f6366c.g();
            if (this.a.S(this.f6365b, this.f6366c, 0, false) != -4) {
                return null;
            }
            this.f6366c.q();
            return this.f6366c;
        }

        private void k(long j2, long j4) {
            f.this.f6357e.sendMessage(f.this.f6357e.obtainMessage(1, new a(j2, j4)));
        }

        private void l() {
            while (this.a.L(false)) {
                e2.b g4 = g();
                if (g4 != null) {
                    long j2 = g4.f6055g;
                    Metadata a = f.this.f6356d.a(g4);
                    if (a != null) {
                        EventMessage eventMessage = (EventMessage) a.d(0);
                        if (f.h(eventMessage.f7489b, eventMessage.f7490c)) {
                            m(j2, eventMessage);
                        }
                    }
                }
            }
            this.a.s();
        }

        private void m(long j2, EventMessage eventMessage) {
            long f4 = f.f(eventMessage);
            if (f4 == -9223372036854775807L) {
                return;
            }
            k(j2, f4);
        }

        @Override // v1.s0
        public void a(long j2, int i4, int i5, int i6, s0.a aVar) {
            this.a.a(j2, i4, i5, i6, aVar);
            l();
        }

        @Override // v1.s0
        public void b(androidx.media3.common.a aVar) {
            this.a.b(aVar);
        }

        @Override // v1.s0
        public void c(b0 b0Var, int i4, int i5) {
            this.a.e(b0Var, i4);
        }

        @Override // v1.s0
        public /* synthetic */ int d(i iVar, int i4, boolean z4) {
            return r0.a(this, iVar, i4, z4);
        }

        @Override // v1.s0
        public /* synthetic */ void e(b0 b0Var, int i4) {
            r0.b(this, b0Var, i4);
        }

        @Override // v1.s0
        public int f(i iVar, int i4, boolean z4, int i5) {
            return this.a.d(iVar, i4, z4);
        }

        public boolean h(long j2) {
            return f.this.j(j2);
        }

        public void i(o1.e eVar) {
            long j2 = this.f6367d;
            if (j2 == -9223372036854775807L || eVar.f12966h > j2) {
                this.f6367d = eVar.f12966h;
            }
            f.this.m(eVar);
        }

        public boolean j(o1.e eVar) {
            long j2 = this.f6367d;
            return f.this.n(j2 != -9223372036854775807L && j2 < eVar.f12965g);
        }

        public void n() {
            this.a.T();
        }
    }

    public f(h1.c cVar, b bVar, r1.b bVar2) {
        this.f6359g = cVar;
        this.f6355c = bVar;
        this.f6354b = bVar2;
    }

    private Map.Entry e(long j2) {
        return this.f6358f.ceilingEntry(Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long f(EventMessage eventMessage) {
        try {
            return n0.M0(n0.G(eventMessage.f7493f));
        } catch (ParserException unused) {
            return -9223372036854775807L;
        }
    }

    private void g(long j2, long j4) {
        Long l4 = (Long) this.f6358f.get(Long.valueOf(j4));
        if (l4 == null) {
            this.f6358f.put(Long.valueOf(j4), Long.valueOf(j2));
        } else if (l4.longValue() > j2) {
            this.f6358f.put(Long.valueOf(j4), Long.valueOf(j2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str, String str2) {
        return "urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2));
    }

    private void i() {
        if (this.f6361i) {
            this.f6362j = true;
            this.f6361i = false;
            this.f6355c.b();
        }
    }

    private void l() {
        this.f6355c.a(this.f6360h);
    }

    private void p() {
        Iterator it = this.f6358f.entrySet().iterator();
        while (it.hasNext()) {
            if (((Long) ((Map.Entry) it.next()).getKey()).longValue() < this.f6359g.f9320h) {
                it.remove();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f6363k) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        g(aVar.a, aVar.f6364b);
        return true;
    }

    boolean j(long j2) {
        h1.c cVar = this.f6359g;
        boolean z4 = false;
        if (!cVar.f9316d) {
            return false;
        }
        if (this.f6362j) {
            return true;
        }
        Map.Entry e4 = e(cVar.f9320h);
        if (e4 != null && ((Long) e4.getValue()).longValue() < j2) {
            this.f6360h = ((Long) e4.getKey()).longValue();
            l();
            z4 = true;
        }
        if (z4) {
            i();
        }
        return z4;
    }

    public c k() {
        return new c(this.f6354b);
    }

    void m(o1.e eVar) {
        this.f6361i = true;
    }

    boolean n(boolean z4) {
        if (!this.f6359g.f9316d) {
            return false;
        }
        if (this.f6362j) {
            return true;
        }
        if (!z4) {
            return false;
        }
        i();
        return true;
    }

    public void o() {
        this.f6363k = true;
        this.f6357e.removeCallbacksAndMessages(null);
    }

    public void q(h1.c cVar) {
        this.f6362j = false;
        this.f6360h = -9223372036854775807L;
        this.f6359g = cVar;
        p();
    }
}
