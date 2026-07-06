package v0;

import android.media.AudioAttributes;
import y0.n0;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: g, reason: collision with root package name */
    public static final b f13787g = new e().a();

    /* renamed from: h, reason: collision with root package name */
    private static final String f13788h = n0.t0(0);

    /* renamed from: i, reason: collision with root package name */
    private static final String f13789i = n0.t0(1);

    /* renamed from: j, reason: collision with root package name */
    private static final String f13790j = n0.t0(2);

    /* renamed from: k, reason: collision with root package name */
    private static final String f13791k = n0.t0(3);

    /* renamed from: l, reason: collision with root package name */
    private static final String f13792l = n0.t0(4);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13793b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13794c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13795d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13796e;

    /* renamed from: f, reason: collision with root package name */
    private d f13797f;

    /* renamed from: v0.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0135b {
        public static void a(AudioAttributes.Builder builder, int i4) {
            v0.c.a(builder, i4);
        }
    }

    /* loaded from: classes.dex */
    private static final class c {
        public static void a(AudioAttributes.Builder builder, int i4) {
            v0.d.a(builder, i4);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public final AudioAttributes a;

        private d(b bVar) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(bVar.a).setFlags(bVar.f13793b).setUsage(bVar.f13794c);
            int i4 = n0.a;
            if (i4 >= 29) {
                C0135b.a(usage, bVar.f13795d);
            }
            if (i4 >= 32) {
                c.a(usage, bVar.f13796e);
            }
            this.a = usage.build();
        }
    }

    /* loaded from: classes.dex */
    public static final class e {
        private int a = 0;

        /* renamed from: b, reason: collision with root package name */
        private int f13798b = 0;

        /* renamed from: c, reason: collision with root package name */
        private int f13799c = 1;

        /* renamed from: d, reason: collision with root package name */
        private int f13800d = 1;

        /* renamed from: e, reason: collision with root package name */
        private int f13801e = 0;

        public b a() {
            return new b(this.a, this.f13798b, this.f13799c, this.f13800d, this.f13801e);
        }
    }

    private b(int i4, int i5, int i6, int i7, int i8) {
        this.a = i4;
        this.f13793b = i5;
        this.f13794c = i6;
        this.f13795d = i7;
        this.f13796e = i8;
    }

    public d a() {
        if (this.f13797f == null) {
            this.f13797f = new d();
        }
        return this.f13797f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.f13793b == bVar.f13793b && this.f13794c == bVar.f13794c && this.f13795d == bVar.f13795d && this.f13796e == bVar.f13796e;
    }

    public int hashCode() {
        return ((((((((527 + this.a) * 31) + this.f13793b) * 31) + this.f13794c) * 31) + this.f13795d) * 31) + this.f13796e;
    }
}
