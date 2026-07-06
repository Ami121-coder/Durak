package v0;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import y0.n0;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: i, reason: collision with root package name */
    public static final r f13979i = new c().a();

    /* renamed from: j, reason: collision with root package name */
    private static final String f13980j = n0.t0(0);

    /* renamed from: k, reason: collision with root package name */
    private static final String f13981k = n0.t0(1);

    /* renamed from: l, reason: collision with root package name */
    private static final String f13982l = n0.t0(2);

    /* renamed from: m, reason: collision with root package name */
    private static final String f13983m = n0.t0(3);

    /* renamed from: n, reason: collision with root package name */
    private static final String f13984n = n0.t0(4);

    /* renamed from: o, reason: collision with root package name */
    private static final String f13985o = n0.t0(5);
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final h f13986b;

    /* renamed from: c, reason: collision with root package name */
    public final h f13987c;

    /* renamed from: d, reason: collision with root package name */
    public final g f13988d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.media3.common.b f13989e;

    /* renamed from: f, reason: collision with root package name */
    public final d f13990f;

    /* renamed from: g, reason: collision with root package name */
    public final e f13991g;

    /* renamed from: h, reason: collision with root package name */
    public final i f13992h;

    /* loaded from: classes.dex */
    public static final class b {
    }

    /* loaded from: classes.dex */
    public static final class c {
        private String a;

        /* renamed from: b, reason: collision with root package name */
        private Uri f13993b;

        /* renamed from: c, reason: collision with root package name */
        private String f13994c;

        /* renamed from: d, reason: collision with root package name */
        private d.a f13995d;

        /* renamed from: e, reason: collision with root package name */
        private f.a f13996e;

        /* renamed from: f, reason: collision with root package name */
        private List f13997f;

        /* renamed from: g, reason: collision with root package name */
        private String f13998g;

        /* renamed from: h, reason: collision with root package name */
        private ImmutableList f13999h;

        /* renamed from: i, reason: collision with root package name */
        private Object f14000i;

        /* renamed from: j, reason: collision with root package name */
        private long f14001j;

        /* renamed from: k, reason: collision with root package name */
        private androidx.media3.common.b f14002k;

        /* renamed from: l, reason: collision with root package name */
        private g.a f14003l;

        /* renamed from: m, reason: collision with root package name */
        private i f14004m;

        public c() {
            this.f13995d = new d.a();
            this.f13996e = new f.a();
            this.f13997f = Collections.emptyList();
            this.f13999h = ImmutableList.of();
            this.f14003l = new g.a();
            this.f14004m = i.f14079d;
            this.f14001j = -9223372036854775807L;
        }

        private c(r rVar) {
            this();
            this.f13995d = rVar.f13990f.a();
            this.a = rVar.a;
            this.f14002k = rVar.f13989e;
            this.f14003l = rVar.f13988d.a();
            this.f14004m = rVar.f13992h;
            h hVar = rVar.f13986b;
            if (hVar != null) {
                this.f13998g = hVar.f14074e;
                this.f13994c = hVar.f14071b;
                this.f13993b = hVar.a;
                this.f13997f = hVar.f14073d;
                this.f13999h = hVar.f14075f;
                this.f14000i = hVar.f14077h;
                f fVar = hVar.f14072c;
                this.f13996e = fVar != null ? fVar.b() : new f.a();
                this.f14001j = hVar.f14078i;
            }
        }

        public r a() {
            h hVar;
            y0.a.g(this.f13996e.f14042b == null || this.f13996e.a != null);
            Uri uri = this.f13993b;
            if (uri != null) {
                hVar = new h(uri, this.f13994c, this.f13996e.a != null ? this.f13996e.i() : null, null, this.f13997f, this.f13998g, this.f13999h, this.f14000i, this.f14001j);
            } else {
                hVar = null;
            }
            String str = this.a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e g4 = this.f13995d.g();
            g f4 = this.f14003l.f();
            androidx.media3.common.b bVar = this.f14002k;
            if (bVar == null) {
                bVar = androidx.media3.common.b.H;
            }
            return new r(str2, g4, hVar, f4, bVar, this.f14004m);
        }

        public c b(g gVar) {
            this.f14003l = gVar.a();
            return this;
        }

        public c c(String str) {
            this.a = (String) y0.a.e(str);
            return this;
        }

        public c d(List list) {
            this.f13999h = ImmutableList.copyOf(list);
            return this;
        }

        public c e(Object obj) {
            this.f14000i = obj;
            return this;
        }

        public c f(Uri uri) {
            this.f13993b = uri;
            return this;
        }

        public c g(String str) {
            return f(str == null ? null : Uri.parse(str));
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: h, reason: collision with root package name */
        public static final d f14005h = new a().f();

        /* renamed from: i, reason: collision with root package name */
        private static final String f14006i = n0.t0(0);

        /* renamed from: j, reason: collision with root package name */
        private static final String f14007j = n0.t0(1);

        /* renamed from: k, reason: collision with root package name */
        private static final String f14008k = n0.t0(2);

        /* renamed from: l, reason: collision with root package name */
        private static final String f14009l = n0.t0(3);

        /* renamed from: m, reason: collision with root package name */
        private static final String f14010m = n0.t0(4);

        /* renamed from: n, reason: collision with root package name */
        static final String f14011n = n0.t0(5);

        /* renamed from: o, reason: collision with root package name */
        static final String f14012o = n0.t0(6);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f14013b;

        /* renamed from: c, reason: collision with root package name */
        public final long f14014c;

        /* renamed from: d, reason: collision with root package name */
        public final long f14015d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f14016e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f14017f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f14018g;

        /* loaded from: classes.dex */
        public static final class a {
            private long a;

            /* renamed from: b, reason: collision with root package name */
            private long f14019b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f14020c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f14021d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f14022e;

            public a() {
                this.f14019b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.a = dVar.f14013b;
                this.f14019b = dVar.f14015d;
                this.f14020c = dVar.f14016e;
                this.f14021d = dVar.f14017f;
                this.f14022e = dVar.f14018g;
            }

            public d f() {
                return new d(this);
            }

            public e g() {
                return new e(this);
            }
        }

        private d(a aVar) {
            this.a = n0.j1(aVar.a);
            this.f14014c = n0.j1(aVar.f14019b);
            this.f14013b = aVar.a;
            this.f14015d = aVar.f14019b;
            this.f14016e = aVar.f14020c;
            this.f14017f = aVar.f14021d;
            this.f14018g = aVar.f14022e;
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f14013b == dVar.f14013b && this.f14015d == dVar.f14015d && this.f14016e == dVar.f14016e && this.f14017f == dVar.f14017f && this.f14018g == dVar.f14018g;
        }

        public int hashCode() {
            long j2 = this.f14013b;
            int i4 = ((int) (j2 ^ (j2 >>> 32))) * 31;
            long j4 = this.f14015d;
            return ((((((i4 + ((int) ((j4 >>> 32) ^ j4))) * 31) + (this.f14016e ? 1 : 0)) * 31) + (this.f14017f ? 1 : 0)) * 31) + (this.f14018g ? 1 : 0);
        }
    }

    /* loaded from: classes.dex */
    public static final class e extends d {

        /* renamed from: p, reason: collision with root package name */
        public static final e f14023p = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: l, reason: collision with root package name */
        private static final String f14024l = n0.t0(0);

        /* renamed from: m, reason: collision with root package name */
        private static final String f14025m = n0.t0(1);

        /* renamed from: n, reason: collision with root package name */
        private static final String f14026n = n0.t0(2);

        /* renamed from: o, reason: collision with root package name */
        private static final String f14027o = n0.t0(3);

        /* renamed from: p, reason: collision with root package name */
        static final String f14028p = n0.t0(4);

        /* renamed from: q, reason: collision with root package name */
        private static final String f14029q = n0.t0(5);

        /* renamed from: r, reason: collision with root package name */
        private static final String f14030r = n0.t0(6);

        /* renamed from: s, reason: collision with root package name */
        private static final String f14031s = n0.t0(7);
        public final UUID a;

        /* renamed from: b, reason: collision with root package name */
        public final UUID f14032b;

        /* renamed from: c, reason: collision with root package name */
        public final Uri f14033c;

        /* renamed from: d, reason: collision with root package name */
        public final ImmutableMap f14034d;

        /* renamed from: e, reason: collision with root package name */
        public final ImmutableMap f14035e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f14036f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f14037g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f14038h;

        /* renamed from: i, reason: collision with root package name */
        public final ImmutableList f14039i;

        /* renamed from: j, reason: collision with root package name */
        public final ImmutableList f14040j;

        /* renamed from: k, reason: collision with root package name */
        private final byte[] f14041k;

        /* loaded from: classes.dex */
        public static final class a {
            private UUID a;

            /* renamed from: b, reason: collision with root package name */
            private Uri f14042b;

            /* renamed from: c, reason: collision with root package name */
            private ImmutableMap f14043c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f14044d;

            /* renamed from: e, reason: collision with root package name */
            private boolean f14045e;

            /* renamed from: f, reason: collision with root package name */
            private boolean f14046f;

            /* renamed from: g, reason: collision with root package name */
            private ImmutableList f14047g;

            /* renamed from: h, reason: collision with root package name */
            private byte[] f14048h;

            private a() {
                this.f14043c = ImmutableMap.of();
                this.f14045e = true;
                this.f14047g = ImmutableList.of();
            }

            private a(f fVar) {
                this.a = fVar.a;
                this.f14042b = fVar.f14033c;
                this.f14043c = fVar.f14035e;
                this.f14044d = fVar.f14036f;
                this.f14045e = fVar.f14037g;
                this.f14046f = fVar.f14038h;
                this.f14047g = fVar.f14040j;
                this.f14048h = fVar.f14041k;
            }

            public f i() {
                return new f(this);
            }
        }

        private f(a aVar) {
            y0.a.g((aVar.f14046f && aVar.f14042b == null) ? false : true);
            UUID uuid = (UUID) y0.a.e(aVar.a);
            this.a = uuid;
            this.f14032b = uuid;
            this.f14033c = aVar.f14042b;
            this.f14034d = aVar.f14043c;
            this.f14035e = aVar.f14043c;
            this.f14036f = aVar.f14044d;
            this.f14038h = aVar.f14046f;
            this.f14037g = aVar.f14045e;
            this.f14039i = aVar.f14047g;
            this.f14040j = aVar.f14047g;
            this.f14041k = aVar.f14048h != null ? Arrays.copyOf(aVar.f14048h, aVar.f14048h.length) : null;
        }

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f14041k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.a.equals(fVar.a) && n0.c(this.f14033c, fVar.f14033c) && n0.c(this.f14035e, fVar.f14035e) && this.f14036f == fVar.f14036f && this.f14038h == fVar.f14038h && this.f14037g == fVar.f14037g && this.f14040j.equals(fVar.f14040j) && Arrays.equals(this.f14041k, fVar.f14041k);
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            Uri uri = this.f14033c;
            return ((((((((((((hashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f14035e.hashCode()) * 31) + (this.f14036f ? 1 : 0)) * 31) + (this.f14038h ? 1 : 0)) * 31) + (this.f14037g ? 1 : 0)) * 31) + this.f14040j.hashCode()) * 31) + Arrays.hashCode(this.f14041k);
        }
    }

    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: f, reason: collision with root package name */
        public static final g f14049f = new a().f();

        /* renamed from: g, reason: collision with root package name */
        private static final String f14050g = n0.t0(0);

        /* renamed from: h, reason: collision with root package name */
        private static final String f14051h = n0.t0(1);

        /* renamed from: i, reason: collision with root package name */
        private static final String f14052i = n0.t0(2);

        /* renamed from: j, reason: collision with root package name */
        private static final String f14053j = n0.t0(3);

        /* renamed from: k, reason: collision with root package name */
        private static final String f14054k = n0.t0(4);
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f14055b;

        /* renamed from: c, reason: collision with root package name */
        public final long f14056c;

        /* renamed from: d, reason: collision with root package name */
        public final float f14057d;

        /* renamed from: e, reason: collision with root package name */
        public final float f14058e;

        /* loaded from: classes.dex */
        public static final class a {
            private long a;

            /* renamed from: b, reason: collision with root package name */
            private long f14059b;

            /* renamed from: c, reason: collision with root package name */
            private long f14060c;

            /* renamed from: d, reason: collision with root package name */
            private float f14061d;

            /* renamed from: e, reason: collision with root package name */
            private float f14062e;

            public a() {
                this.a = -9223372036854775807L;
                this.f14059b = -9223372036854775807L;
                this.f14060c = -9223372036854775807L;
                this.f14061d = -3.4028235E38f;
                this.f14062e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.a = gVar.a;
                this.f14059b = gVar.f14055b;
                this.f14060c = gVar.f14056c;
                this.f14061d = gVar.f14057d;
                this.f14062e = gVar.f14058e;
            }

            public g f() {
                return new g(this);
            }

            public a g(long j2) {
                this.f14060c = j2;
                return this;
            }

            public a h(float f4) {
                this.f14062e = f4;
                return this;
            }

            public a i(long j2) {
                this.f14059b = j2;
                return this;
            }

            public a j(float f4) {
                this.f14061d = f4;
                return this;
            }

            public a k(long j2) {
                this.a = j2;
                return this;
            }
        }

        public g(long j2, long j4, long j5, float f4, float f5) {
            this.a = j2;
            this.f14055b = j4;
            this.f14056c = j5;
            this.f14057d = f4;
            this.f14058e = f5;
        }

        private g(a aVar) {
            this(aVar.a, aVar.f14059b, aVar.f14060c, aVar.f14061d, aVar.f14062e);
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.f14055b == gVar.f14055b && this.f14056c == gVar.f14056c && this.f14057d == gVar.f14057d && this.f14058e == gVar.f14058e;
        }

        public int hashCode() {
            long j2 = this.a;
            long j4 = this.f14055b;
            int i4 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f14056c;
            int i5 = (i4 + ((int) ((j5 >>> 32) ^ j5))) * 31;
            float f4 = this.f14057d;
            int floatToIntBits = (i5 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
            float f5 = this.f14058e;
            return floatToIntBits + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0);
        }
    }

    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: j, reason: collision with root package name */
        private static final String f14063j = n0.t0(0);

        /* renamed from: k, reason: collision with root package name */
        private static final String f14064k = n0.t0(1);

        /* renamed from: l, reason: collision with root package name */
        private static final String f14065l = n0.t0(2);

        /* renamed from: m, reason: collision with root package name */
        private static final String f14066m = n0.t0(3);

        /* renamed from: n, reason: collision with root package name */
        private static final String f14067n = n0.t0(4);

        /* renamed from: o, reason: collision with root package name */
        private static final String f14068o = n0.t0(5);

        /* renamed from: p, reason: collision with root package name */
        private static final String f14069p = n0.t0(6);

        /* renamed from: q, reason: collision with root package name */
        private static final String f14070q = n0.t0(7);
        public final Uri a;

        /* renamed from: b, reason: collision with root package name */
        public final String f14071b;

        /* renamed from: c, reason: collision with root package name */
        public final f f14072c;

        /* renamed from: d, reason: collision with root package name */
        public final List f14073d;

        /* renamed from: e, reason: collision with root package name */
        public final String f14074e;

        /* renamed from: f, reason: collision with root package name */
        public final ImmutableList f14075f;

        /* renamed from: g, reason: collision with root package name */
        public final List f14076g;

        /* renamed from: h, reason: collision with root package name */
        public final Object f14077h;

        /* renamed from: i, reason: collision with root package name */
        public final long f14078i;

        private h(Uri uri, String str, f fVar, b bVar, List list, String str2, ImmutableList immutableList, Object obj, long j2) {
            this.a = uri;
            this.f14071b = u.r(str);
            this.f14072c = fVar;
            this.f14073d = list;
            this.f14074e = str2;
            this.f14075f = immutableList;
            ImmutableList.Builder builder = ImmutableList.builder();
            for (int i4 = 0; i4 < immutableList.size(); i4++) {
                builder.add(((k) immutableList.get(i4)).a().i());
            }
            this.f14076g = builder.build();
            this.f14077h = obj;
            this.f14078i = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.a.equals(hVar.a) && n0.c(this.f14071b, hVar.f14071b) && n0.c(this.f14072c, hVar.f14072c) && n0.c((Object) null, (Object) null) && this.f14073d.equals(hVar.f14073d) && n0.c(this.f14074e, hVar.f14074e) && this.f14075f.equals(hVar.f14075f) && n0.c(this.f14077h, hVar.f14077h) && n0.c(Long.valueOf(this.f14078i), Long.valueOf(hVar.f14078i));
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            String str = this.f14071b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f14072c;
            int hashCode3 = (((hashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f14073d.hashCode()) * 31;
            String str2 = this.f14074e;
            int hashCode4 = (((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f14075f.hashCode()) * 31;
            return (int) (((hashCode4 + (this.f14077h != null ? r1.hashCode() : 0)) * 31) + this.f14078i);
        }
    }

    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: d, reason: collision with root package name */
        public static final i f14079d = new a().d();

        /* renamed from: e, reason: collision with root package name */
        private static final String f14080e = n0.t0(0);

        /* renamed from: f, reason: collision with root package name */
        private static final String f14081f = n0.t0(1);

        /* renamed from: g, reason: collision with root package name */
        private static final String f14082g = n0.t0(2);
        public final Uri a;

        /* renamed from: b, reason: collision with root package name */
        public final String f14083b;

        /* renamed from: c, reason: collision with root package name */
        public final Bundle f14084c;

        /* loaded from: classes.dex */
        public static final class a {
            private Uri a;

            /* renamed from: b, reason: collision with root package name */
            private String f14085b;

            /* renamed from: c, reason: collision with root package name */
            private Bundle f14086c;

            public i d() {
                return new i(this);
            }
        }

        private i(a aVar) {
            this.a = aVar.a;
            this.f14083b = aVar.f14085b;
            this.f14084c = aVar.f14086c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (n0.c(this.a, iVar.a) && n0.c(this.f14083b, iVar.f14083b)) {
                if ((this.f14084c == null) == (iVar.f14084c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.a;
            int hashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f14083b;
            return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f14084c != null ? 1 : 0);
        }
    }

    /* loaded from: classes.dex */
    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    /* loaded from: classes.dex */
    public static class k {

        /* renamed from: h, reason: collision with root package name */
        private static final String f14087h = n0.t0(0);

        /* renamed from: i, reason: collision with root package name */
        private static final String f14088i = n0.t0(1);

        /* renamed from: j, reason: collision with root package name */
        private static final String f14089j = n0.t0(2);

        /* renamed from: k, reason: collision with root package name */
        private static final String f14090k = n0.t0(3);

        /* renamed from: l, reason: collision with root package name */
        private static final String f14091l = n0.t0(4);

        /* renamed from: m, reason: collision with root package name */
        private static final String f14092m = n0.t0(5);

        /* renamed from: n, reason: collision with root package name */
        private static final String f14093n = n0.t0(6);
        public final Uri a;

        /* renamed from: b, reason: collision with root package name */
        public final String f14094b;

        /* renamed from: c, reason: collision with root package name */
        public final String f14095c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14096d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14097e;

        /* renamed from: f, reason: collision with root package name */
        public final String f14098f;

        /* renamed from: g, reason: collision with root package name */
        public final String f14099g;

        /* loaded from: classes.dex */
        public static final class a {
            private Uri a;

            /* renamed from: b, reason: collision with root package name */
            private String f14100b;

            /* renamed from: c, reason: collision with root package name */
            private String f14101c;

            /* renamed from: d, reason: collision with root package name */
            private int f14102d;

            /* renamed from: e, reason: collision with root package name */
            private int f14103e;

            /* renamed from: f, reason: collision with root package name */
            private String f14104f;

            /* renamed from: g, reason: collision with root package name */
            private String f14105g;

            private a(k kVar) {
                this.a = kVar.a;
                this.f14100b = kVar.f14094b;
                this.f14101c = kVar.f14095c;
                this.f14102d = kVar.f14096d;
                this.f14103e = kVar.f14097e;
                this.f14104f = kVar.f14098f;
                this.f14105g = kVar.f14099g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public j i() {
                return new j(this);
            }
        }

        private k(a aVar) {
            this.a = aVar.a;
            this.f14094b = aVar.f14100b;
            this.f14095c = aVar.f14101c;
            this.f14096d = aVar.f14102d;
            this.f14097e = aVar.f14103e;
            this.f14098f = aVar.f14104f;
            this.f14099g = aVar.f14105g;
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.a.equals(kVar.a) && n0.c(this.f14094b, kVar.f14094b) && n0.c(this.f14095c, kVar.f14095c) && this.f14096d == kVar.f14096d && this.f14097e == kVar.f14097e && n0.c(this.f14098f, kVar.f14098f) && n0.c(this.f14099g, kVar.f14099g);
        }

        public int hashCode() {
            int hashCode = this.a.hashCode() * 31;
            String str = this.f14094b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f14095c;
            int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f14096d) * 31) + this.f14097e) * 31;
            String str3 = this.f14098f;
            int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f14099g;
            return hashCode4 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    private r(String str, e eVar, h hVar, g gVar, androidx.media3.common.b bVar, i iVar) {
        this.a = str;
        this.f13986b = hVar;
        this.f13987c = hVar;
        this.f13988d = gVar;
        this.f13989e = bVar;
        this.f13990f = eVar;
        this.f13991g = eVar;
        this.f13992h = iVar;
    }

    public static r b(String str) {
        return new c().g(str).a();
    }

    public c a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return n0.c(this.a, rVar.a) && this.f13990f.equals(rVar.f13990f) && n0.c(this.f13986b, rVar.f13986b) && n0.c(this.f13988d, rVar.f13988d) && n0.c(this.f13989e, rVar.f13989e) && n0.c(this.f13992h, rVar.f13992h);
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        h hVar = this.f13986b;
        return ((((((((hashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f13988d.hashCode()) * 31) + this.f13990f.hashCode()) * 31) + this.f13989e.hashCode()) * 31) + this.f13992h.hashCode();
    }
}
