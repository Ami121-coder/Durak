package androidx.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.d;
import androidx.media3.exoplayer.dash.f;
import androidx.media3.exoplayer.drm.i;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.source.s;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.upstream.c;
import b1.n;
import com.google.common.base.Charsets;
import com.google.common.math.LongMath;
import h1.j;
import i1.o;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.s;
import r1.l;
import s1.a;
import v0.b0;
import v0.r;
import y0.n0;

/* loaded from: classes.dex */
public final class DashMediaSource extends androidx.media3.exoplayer.source.a {
    private Loader A;
    private n B;
    private IOException C;
    private Handler D;
    private r.g E;
    private Uri F;
    private Uri G;
    private h1.c H;
    private boolean I;
    private long J;
    private long K;
    private long L;
    private int M;
    private long N;
    private int O;
    private r P;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f6253h;

    /* renamed from: i, reason: collision with root package name */
    private final a.InterfaceC0050a f6254i;

    /* renamed from: j, reason: collision with root package name */
    private final a.InterfaceC0056a f6255j;

    /* renamed from: k, reason: collision with root package name */
    private final n1.e f6256k;

    /* renamed from: l, reason: collision with root package name */
    private final i f6257l;

    /* renamed from: m, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6258m;

    /* renamed from: n, reason: collision with root package name */
    private final g1.b f6259n;

    /* renamed from: o, reason: collision with root package name */
    private final long f6260o;

    /* renamed from: p, reason: collision with root package name */
    private final long f6261p;

    /* renamed from: q, reason: collision with root package name */
    private final s.a f6262q;

    /* renamed from: r, reason: collision with root package name */
    private final c.a f6263r;

    /* renamed from: s, reason: collision with root package name */
    private final e f6264s;

    /* renamed from: t, reason: collision with root package name */
    private final Object f6265t;

    /* renamed from: u, reason: collision with root package name */
    private final SparseArray f6266u;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f6267v;

    /* renamed from: w, reason: collision with root package name */
    private final Runnable f6268w;

    /* renamed from: x, reason: collision with root package name */
    private final f.b f6269x;

    /* renamed from: y, reason: collision with root package name */
    private final l f6270y;

    /* renamed from: z, reason: collision with root package name */
    private androidx.media3.datasource.a f6271z;

    /* loaded from: classes.dex */
    public static final class Factory implements r.a {
        private final a.InterfaceC0056a a;

        /* renamed from: b, reason: collision with root package name */
        private final a.InterfaceC0050a f6272b;

        /* renamed from: c, reason: collision with root package name */
        private o f6273c;

        /* renamed from: d, reason: collision with root package name */
        private n1.e f6274d;

        /* renamed from: e, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f6275e;

        /* renamed from: f, reason: collision with root package name */
        private long f6276f;

        /* renamed from: g, reason: collision with root package name */
        private long f6277g;

        /* renamed from: h, reason: collision with root package name */
        private c.a f6278h;

        public Factory(a.InterfaceC0050a interfaceC0050a) {
            this(new d.a(interfaceC0050a), interfaceC0050a);
        }

        public Factory(a.InterfaceC0056a interfaceC0056a, a.InterfaceC0050a interfaceC0050a) {
            this.a = (a.InterfaceC0056a) y0.a.e(interfaceC0056a);
            this.f6272b = interfaceC0050a;
            this.f6273c = new androidx.media3.exoplayer.drm.g();
            this.f6275e = new androidx.media3.exoplayer.upstream.a();
            this.f6276f = 30000L;
            this.f6277g = 5000000L;
            this.f6274d = new n1.f();
            b(true);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public DashMediaSource d(v0.r rVar) {
            y0.a.e(rVar.f13986b);
            c.a aVar = this.f6278h;
            if (aVar == null) {
                aVar = new h1.d();
            }
            List list = rVar.f13986b.f14073d;
            return new DashMediaSource(rVar, null, this.f6272b, !list.isEmpty() ? new m1.c(aVar, list) : aVar, this.a, this.f6274d, null, this.f6273c.a(rVar), this.f6275e, this.f6276f, this.f6277g, null);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z4) {
            this.a.b(z4);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory e(o oVar) {
            this.f6273c = (o) y0.a.f(oVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory c(androidx.media3.exoplayer.upstream.b bVar) {
            this.f6275e = (androidx.media3.exoplayer.upstream.b) y0.a.f(bVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory a(s.a aVar) {
            this.a.a((s.a) y0.a.e(aVar));
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements a.b {
        a() {
        }

        @Override // s1.a.b
        public void a(IOException iOException) {
            DashMediaSource.this.W(iOException);
        }

        @Override // s1.a.b
        public void b() {
            DashMediaSource.this.X(s1.a.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends b0 {

        /* renamed from: e, reason: collision with root package name */
        private final long f6279e;

        /* renamed from: f, reason: collision with root package name */
        private final long f6280f;

        /* renamed from: g, reason: collision with root package name */
        private final long f6281g;

        /* renamed from: h, reason: collision with root package name */
        private final int f6282h;

        /* renamed from: i, reason: collision with root package name */
        private final long f6283i;

        /* renamed from: j, reason: collision with root package name */
        private final long f6284j;

        /* renamed from: k, reason: collision with root package name */
        private final long f6285k;

        /* renamed from: l, reason: collision with root package name */
        private final h1.c f6286l;

        /* renamed from: m, reason: collision with root package name */
        private final v0.r f6287m;

        /* renamed from: n, reason: collision with root package name */
        private final r.g f6288n;

        public b(long j2, long j4, long j5, int i4, long j6, long j7, long j8, h1.c cVar, v0.r rVar, r.g gVar) {
            y0.a.g(cVar.f9316d == (gVar != null));
            this.f6279e = j2;
            this.f6280f = j4;
            this.f6281g = j5;
            this.f6282h = i4;
            this.f6283i = j6;
            this.f6284j = j7;
            this.f6285k = j8;
            this.f6286l = cVar;
            this.f6287m = rVar;
            this.f6288n = gVar;
        }

        private long s(long j2) {
            g1.e l4;
            long j4 = this.f6285k;
            if (!t(this.f6286l)) {
                return j4;
            }
            if (j2 > 0) {
                j4 += j2;
                if (j4 > this.f6284j) {
                    return -9223372036854775807L;
                }
            }
            long j5 = this.f6283i + j4;
            long g4 = this.f6286l.g(0);
            int i4 = 0;
            while (i4 < this.f6286l.e() - 1 && j5 >= g4) {
                j5 -= g4;
                i4++;
                g4 = this.f6286l.g(i4);
            }
            h1.g d3 = this.f6286l.d(i4);
            int a = d3.a(2);
            return (a == -1 || (l4 = ((j) ((h1.a) d3.f9345c.get(a)).f9307c.get(0)).l()) == null || l4.g(g4) == 0) ? j4 : (j4 + l4.a(l4.f(j5, g4))) - j5;
        }

        private static boolean t(h1.c cVar) {
            return cVar.f9316d && cVar.f9317e != -9223372036854775807L && cVar.f9314b == -9223372036854775807L;
        }

        @Override // v0.b0
        public int b(Object obj) {
            int intValue;
            if ((obj instanceof Integer) && (intValue = ((Integer) obj).intValue() - this.f6282h) >= 0 && intValue < i()) {
                return intValue;
            }
            return -1;
        }

        @Override // v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            y0.a.c(i4, 0, i());
            return bVar.s(z4 ? this.f6286l.d(i4).a : null, z4 ? Integer.valueOf(this.f6282h + i4) : null, 0, this.f6286l.g(i4), n0.G0(this.f6286l.d(i4).f9344b - this.f6286l.d(0).f9344b) - this.f6283i);
        }

        @Override // v0.b0
        public int i() {
            return this.f6286l.e();
        }

        @Override // v0.b0
        public Object m(int i4) {
            y0.a.c(i4, 0, i());
            return Integer.valueOf(this.f6282h + i4);
        }

        @Override // v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            y0.a.c(i4, 0, 1);
            long s4 = s(j2);
            Object obj = b0.c.f13816q;
            v0.r rVar = this.f6287m;
            h1.c cVar2 = this.f6286l;
            return cVar.g(obj, rVar, cVar2, this.f6279e, this.f6280f, this.f6281g, true, t(cVar2), this.f6288n, s4, this.f6284j, 0, i() - 1, this.f6283i);
        }

        @Override // v0.b0
        public int p() {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    private final class c implements f.b {
        private c() {
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void a(long j2) {
            DashMediaSource.this.P(j2);
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void b() {
            DashMediaSource.this.Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d implements c.a {
        private static final Pattern a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // androidx.media3.exoplayer.upstream.c.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            String readLine = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8)).readLine();
            try {
                Matcher matcher = a.matcher(readLine);
                if (!matcher.matches()) {
                    throw ParserException.c("Couldn't parse timestamp: " + readLine, null);
                }
                String group = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(group).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j2 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long parseLong = Long.parseLong(matcher.group(5));
                    String group2 = matcher.group(7);
                    time -= j2 * (((parseLong * 60) + (TextUtils.isEmpty(group2) ? 0L : Long.parseLong(group2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e4) {
                throw ParserException.c(null, e4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class e implements Loader.b {
        private e() {
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void l(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, boolean z4) {
            DashMediaSource.this.R(cVar, j2, j4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4) {
            DashMediaSource.this.S(cVar, j2, j4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.c f(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, IOException iOException, int i4) {
            return DashMediaSource.this.T(cVar, j2, j4, iOException, i4);
        }
    }

    /* loaded from: classes.dex */
    final class f implements l {
        f() {
        }

        private void b() {
            if (DashMediaSource.this.C != null) {
                throw DashMediaSource.this.C;
            }
        }

        @Override // r1.l
        public void a() {
            DashMediaSource.this.A.a();
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class g implements Loader.b {
        private g() {
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void l(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, boolean z4) {
            DashMediaSource.this.R(cVar, j2, j4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4) {
            DashMediaSource.this.U(cVar, j2, j4);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.c f(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, IOException iOException, int i4) {
            return DashMediaSource.this.V(cVar, j2, j4, iOException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class h implements c.a {
        private h() {
        }

        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.c.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            return Long.valueOf(n0.M0(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }
    }

    static {
        v0.s.a("media3.exoplayer.dash");
    }

    private DashMediaSource(v0.r rVar, h1.c cVar, a.InterfaceC0050a interfaceC0050a, c.a aVar, a.InterfaceC0056a interfaceC0056a, n1.e eVar, r1.f fVar, i iVar, androidx.media3.exoplayer.upstream.b bVar, long j2, long j4) {
        this.P = rVar;
        this.E = rVar.f13988d;
        this.F = ((r.h) y0.a.e(rVar.f13986b)).a;
        this.G = rVar.f13986b.a;
        this.H = cVar;
        this.f6254i = interfaceC0050a;
        this.f6263r = aVar;
        this.f6255j = interfaceC0056a;
        this.f6257l = iVar;
        this.f6258m = bVar;
        this.f6260o = j2;
        this.f6261p = j4;
        this.f6256k = eVar;
        this.f6259n = new g1.b();
        boolean z4 = cVar != null;
        this.f6253h = z4;
        a aVar2 = null;
        this.f6262q = t(null);
        this.f6265t = new Object();
        this.f6266u = new SparseArray();
        this.f6269x = new c(this, aVar2);
        this.N = -9223372036854775807L;
        this.L = -9223372036854775807L;
        if (!z4) {
            this.f6264s = new e(this, aVar2);
            this.f6270y = new f();
            this.f6267v = new g1.c(this);
            this.f6268w = new g1.d(this);
            return;
        }
        y0.a.g(true ^ cVar.f9316d);
        this.f6264s = null;
        this.f6267v = null;
        this.f6268w = null;
        this.f6270y = new l.a();
    }

    /* synthetic */ DashMediaSource(v0.r rVar, h1.c cVar, a.InterfaceC0050a interfaceC0050a, c.a aVar, a.InterfaceC0056a interfaceC0056a, n1.e eVar, r1.f fVar, i iVar, androidx.media3.exoplayer.upstream.b bVar, long j2, long j4, a aVar2) {
        this(rVar, cVar, interfaceC0050a, aVar, interfaceC0056a, eVar, fVar, iVar, bVar, j2, j4);
    }

    private static long H(h1.g gVar, long j2, long j4) {
        long G0 = n0.G0(gVar.f9344b);
        boolean L = L(gVar);
        long j5 = Long.MAX_VALUE;
        for (int i4 = 0; i4 < gVar.f9345c.size(); i4++) {
            h1.a aVar = (h1.a) gVar.f9345c.get(i4);
            List list = aVar.f9307c;
            int i5 = aVar.f9306b;
            boolean z4 = (i5 == 1 || i5 == 2) ? false : true;
            if ((!L || !z4) && !list.isEmpty()) {
                g1.e l4 = ((j) list.get(0)).l();
                if (l4 == null) {
                    return G0 + j2;
                }
                long j6 = l4.j(j2, j4);
                if (j6 == 0) {
                    return G0;
                }
                long c2 = (l4.c(j2, j4) + j6) - 1;
                j5 = Math.min(j5, l4.b(c2, j2) + l4.a(c2) + G0);
            }
        }
        return j5;
    }

    private static long I(h1.g gVar, long j2, long j4) {
        long G0 = n0.G0(gVar.f9344b);
        boolean L = L(gVar);
        long j5 = G0;
        for (int i4 = 0; i4 < gVar.f9345c.size(); i4++) {
            h1.a aVar = (h1.a) gVar.f9345c.get(i4);
            List list = aVar.f9307c;
            int i5 = aVar.f9306b;
            boolean z4 = (i5 == 1 || i5 == 2) ? false : true;
            if ((!L || !z4) && !list.isEmpty()) {
                g1.e l4 = ((j) list.get(0)).l();
                if (l4 == null || l4.j(j2, j4) == 0) {
                    return G0;
                }
                j5 = Math.max(j5, l4.a(l4.c(j2, j4)) + G0);
            }
        }
        return j5;
    }

    private static long J(h1.c cVar, long j2) {
        g1.e l4;
        int e4 = cVar.e() - 1;
        h1.g d3 = cVar.d(e4);
        long G0 = n0.G0(d3.f9344b);
        long g4 = cVar.g(e4);
        long G02 = n0.G0(j2);
        long G03 = n0.G0(cVar.a);
        long G04 = n0.G0(5000L);
        for (int i4 = 0; i4 < d3.f9345c.size(); i4++) {
            List list = ((h1.a) d3.f9345c.get(i4)).f9307c;
            if (!list.isEmpty() && (l4 = ((j) list.get(0)).l()) != null) {
                long d4 = ((G03 + G0) + l4.d(g4, G02)) - G02;
                if (d4 < G04 - 100000 || (d4 > G04 && d4 < G04 + 100000)) {
                    G04 = d4;
                }
            }
        }
        return LongMath.divide(G04, 1000L, RoundingMode.CEILING);
    }

    private long K() {
        return Math.min((this.M - 1) * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, 5000);
    }

    private static boolean L(h1.g gVar) {
        for (int i4 = 0; i4 < gVar.f9345c.size(); i4++) {
            int i5 = ((h1.a) gVar.f9345c.get(i4)).f9306b;
            if (i5 == 1 || i5 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean M(h1.g gVar) {
        for (int i4 = 0; i4 < gVar.f9345c.size(); i4++) {
            g1.e l4 = ((j) ((h1.a) gVar.f9345c.get(i4)).f9307c.get(0)).l();
            if (l4 == null || l4.h()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        Y(false);
    }

    private void O() {
        s1.a.j(this.A, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(IOException iOException) {
        y0.n.d("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.L = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        Y(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(long j2) {
        this.L = j2;
        Y(true);
    }

    private void Y(boolean z4) {
        h1.g gVar;
        long j2;
        long j4;
        for (int i4 = 0; i4 < this.f6266u.size(); i4++) {
            int keyAt = this.f6266u.keyAt(i4);
            if (keyAt >= this.O) {
                ((androidx.media3.exoplayer.dash.c) this.f6266u.valueAt(i4)).E(this.H, keyAt - this.O);
            }
        }
        h1.g d3 = this.H.d(0);
        int e4 = this.H.e() - 1;
        h1.g d4 = this.H.d(e4);
        long g4 = this.H.g(e4);
        long G0 = n0.G0(n0.b0(this.L));
        long I = I(d3, this.H.g(0), G0);
        long H = H(d4, g4, G0);
        boolean z5 = this.H.f9316d && !M(d4);
        if (z5) {
            long j5 = this.H.f9318f;
            if (j5 != -9223372036854775807L) {
                I = Math.max(I, H - n0.G0(j5));
            }
        }
        long j6 = H - I;
        h1.c cVar = this.H;
        if (cVar.f9316d) {
            y0.a.g(cVar.a != -9223372036854775807L);
            long G02 = (G0 - n0.G0(this.H.a)) - I;
            f0(G02, j6);
            long j12 = this.H.a + n0.j1(I);
            long G03 = G02 - n0.G0(this.E.a);
            long min = Math.min(this.f6261p, j6 / 2);
            j2 = j12;
            j4 = G03 < min ? min : G03;
            gVar = d3;
        } else {
            gVar = d3;
            j2 = -9223372036854775807L;
            j4 = 0;
        }
        long G04 = I - n0.G0(gVar.f9344b);
        h1.c cVar2 = this.H;
        z(new b(cVar2.a, j2, this.L, this.O, G04, j6, j4, cVar2, e(), this.H.f9316d ? this.E : null));
        if (this.f6253h) {
            return;
        }
        this.D.removeCallbacks(this.f6268w);
        if (z5) {
            this.D.postDelayed(this.f6268w, J(this.H, n0.b0(this.L)));
        }
        if (this.I) {
            e0();
            return;
        }
        if (z4) {
            h1.c cVar3 = this.H;
            if (cVar3.f9316d) {
                long j7 = cVar3.f9317e;
                if (j7 != -9223372036854775807L) {
                    if (j7 == 0) {
                        j7 = 5000;
                    }
                    c0(Math.max(0L, (this.J + j7) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void Z(h1.o oVar) {
        String str = oVar.a;
        if (n0.c(str, "urn:mpeg:dash:utc:direct:2014") || n0.c(str, "urn:mpeg:dash:utc:direct:2012")) {
            a0(oVar);
            return;
        }
        if (n0.c(str, "urn:mpeg:dash:utc:http-iso:2014") || n0.c(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            b0(oVar, new d());
            return;
        }
        if (n0.c(str, "urn:mpeg:dash:utc:http-xsdate:2014") || n0.c(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            b0(oVar, new h(null));
        } else if (n0.c(str, "urn:mpeg:dash:utc:ntp:2014") || n0.c(str, "urn:mpeg:dash:utc:ntp:2012")) {
            O();
        } else {
            W(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void a0(h1.o oVar) {
        try {
            X(n0.M0(oVar.f9389b) - this.K);
        } catch (ParserException e4) {
            W(e4);
        }
    }

    private void b0(h1.o oVar, c.a aVar) {
        d0(new androidx.media3.exoplayer.upstream.c(this.f6271z, Uri.parse(oVar.f9389b), 5, aVar), new g(this, null), 1);
    }

    private void c0(long j2) {
        this.D.postDelayed(this.f6267v, j2);
    }

    private void d0(androidx.media3.exoplayer.upstream.c cVar, Loader.b bVar, int i4) {
        this.f6262q.y(new n1.i(cVar.a, cVar.f7139b, this.A.n(cVar, bVar, i4)), cVar.f7140c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        Uri uri;
        this.D.removeCallbacks(this.f6267v);
        if (this.A.i()) {
            return;
        }
        if (this.A.j()) {
            this.I = true;
            return;
        }
        synchronized (this.f6265t) {
            uri = this.F;
        }
        this.I = false;
        d0(new androidx.media3.exoplayer.upstream.c(this.f6271z, uri, 4, this.f6263r), this.f6264s, this.f6258m.b(4));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f0(long r19, long r21) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.dash.DashMediaSource.f0(long, long):void");
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void A() {
        this.I = false;
        this.f6271z = null;
        Loader loader = this.A;
        if (loader != null) {
            loader.l();
            this.A = null;
        }
        this.J = 0L;
        this.K = 0L;
        this.F = this.G;
        this.C = null;
        Handler handler = this.D;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D = null;
        }
        this.L = -9223372036854775807L;
        this.M = 0;
        this.N = -9223372036854775807L;
        this.f6266u.clear();
        this.f6259n.i();
        this.f6257l.release();
    }

    void P(long j2) {
        long j4 = this.N;
        if (j4 == -9223372036854775807L || j4 < j2) {
            this.N = j2;
        }
    }

    void Q() {
        this.D.removeCallbacks(this.f6268w);
        e0();
    }

    void R(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4) {
        n1.i iVar = new n1.i(cVar.a, cVar.f7139b, cVar.e(), cVar.c(), j2, j4, cVar.a());
        this.f6258m.c(cVar.a);
        this.f6262q.p(iVar, cVar.f7140c);
    }

    void S(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4) {
        n1.i iVar = new n1.i(cVar.a, cVar.f7139b, cVar.e(), cVar.c(), j2, j4, cVar.a());
        this.f6258m.c(cVar.a);
        this.f6262q.s(iVar, cVar.f7140c);
        h1.c cVar2 = (h1.c) cVar.d();
        h1.c cVar3 = this.H;
        int e4 = cVar3 == null ? 0 : cVar3.e();
        long j5 = cVar2.d(0).f9344b;
        int i4 = 0;
        while (i4 < e4 && this.H.d(i4).f9344b < j5) {
            i4++;
        }
        if (cVar2.f9316d) {
            if (e4 - i4 > cVar2.e()) {
                y0.n.h("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j6 = this.N;
                if (j6 == -9223372036854775807L || cVar2.f9320h * 1000 > j6) {
                    this.M = 0;
                } else {
                    y0.n.h("DashMediaSource", "Loaded stale dynamic manifest: " + cVar2.f9320h + ", " + this.N);
                }
            }
            int i5 = this.M;
            this.M = i5 + 1;
            if (i5 < this.f6258m.b(cVar.f7140c)) {
                c0(K());
                return;
            } else {
                this.C = new DashManifestStaleException();
                return;
            }
        }
        this.H = cVar2;
        this.I = cVar2.f9316d & this.I;
        this.J = j2 - j4;
        this.K = j2;
        this.O += i4;
        synchronized (this.f6265t) {
            try {
                if (cVar.f7139b.a == this.F) {
                    Uri uri = this.H.f9323k;
                    if (uri == null) {
                        uri = cVar.e();
                    }
                    this.F = uri;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h1.c cVar4 = this.H;
        if (!cVar4.f9316d || this.L != -9223372036854775807L) {
            Y(true);
            return;
        }
        h1.o oVar = cVar4.f9321i;
        if (oVar != null) {
            Z(oVar);
        } else {
            O();
        }
    }

    Loader.c T(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, IOException iOException, int i4) {
        n1.i iVar = new n1.i(cVar.a, cVar.f7139b, cVar.e(), cVar.c(), j2, j4, cVar.a());
        long a3 = this.f6258m.a(new b.c(iVar, new n1.j(cVar.f7140c), iOException, i4));
        Loader.c h4 = a3 == -9223372036854775807L ? Loader.f7117g : Loader.h(false, a3);
        boolean c2 = h4.c();
        this.f6262q.w(iVar, cVar.f7140c, iOException, !c2);
        if (!c2) {
            this.f6258m.c(cVar.a);
        }
        return h4;
    }

    void U(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4) {
        n1.i iVar = new n1.i(cVar.a, cVar.f7139b, cVar.e(), cVar.c(), j2, j4, cVar.a());
        this.f6258m.c(cVar.a);
        this.f6262q.s(iVar, cVar.f7140c);
        X(((Long) cVar.d()).longValue() - j2);
    }

    Loader.c V(androidx.media3.exoplayer.upstream.c cVar, long j2, long j4, IOException iOException) {
        this.f6262q.w(new n1.i(cVar.a, cVar.f7139b, cVar.e(), cVar.c(), j2, j4, cVar.a()), cVar.f7140c, iOException, true);
        this.f6258m.c(cVar.a);
        W(iOException);
        return Loader.f7116f;
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        int intValue = ((Integer) bVar.a).intValue() - this.O;
        s.a t4 = t(bVar);
        androidx.media3.exoplayer.dash.c cVar = new androidx.media3.exoplayer.dash.c(intValue + this.O, this.H, this.f6259n, intValue, this.f6255j, this.B, null, this.f6257l, r(bVar), this.f6258m, t4, this.L, this.f6270y, bVar2, this.f6256k, this.f6269x, w());
        this.f6266u.put(cVar.f6292b, cVar);
        return cVar;
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized v0.r e() {
        return this.P;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        androidx.media3.exoplayer.dash.c cVar = (androidx.media3.exoplayer.dash.c) qVar;
        cVar.A();
        this.f6266u.remove(cVar.f6292b);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void m() {
        this.f6270y.a();
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public synchronized void p(v0.r rVar) {
        this.P = rVar;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void y(n nVar) {
        this.B = nVar;
        this.f6257l.a(Looper.myLooper(), w());
        this.f6257l.prepare();
        if (this.f6253h) {
            Y(false);
            return;
        }
        this.f6271z = this.f6254i.createDataSource();
        this.A = new Loader("DashMediaSource");
        this.D = n0.z();
        e0();
    }
}
