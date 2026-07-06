package h1;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import h1.k;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.common.a f9355b;

    /* renamed from: c, reason: collision with root package name */
    public final ImmutableList f9356c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9357d;

    /* renamed from: e, reason: collision with root package name */
    public final List f9358e;

    /* renamed from: f, reason: collision with root package name */
    public final List f9359f;

    /* renamed from: g, reason: collision with root package name */
    public final List f9360g;

    /* renamed from: h, reason: collision with root package name */
    private final i f9361h;

    /* loaded from: classes.dex */
    public static class b extends j implements g1.e {

        /* renamed from: i, reason: collision with root package name */
        final k.a f9362i;

        public b(long j2, androidx.media3.common.a aVar, List list, k.a aVar2, List list2, List list3, List list4) {
            super(j2, aVar, list, aVar2, list2, list3, list4);
            this.f9362i = aVar2;
        }

        @Override // g1.e
        public long a(long j2) {
            return this.f9362i.j(j2);
        }

        @Override // g1.e
        public long b(long j2, long j4) {
            return this.f9362i.h(j2, j4);
        }

        @Override // g1.e
        public long c(long j2, long j4) {
            return this.f9362i.d(j2, j4);
        }

        @Override // g1.e
        public long d(long j2, long j4) {
            return this.f9362i.f(j2, j4);
        }

        @Override // g1.e
        public i e(long j2) {
            return this.f9362i.k(this, j2);
        }

        @Override // g1.e
        public long f(long j2, long j4) {
            return this.f9362i.i(j2, j4);
        }

        @Override // g1.e
        public long g(long j2) {
            return this.f9362i.g(j2);
        }

        @Override // g1.e
        public boolean h() {
            return this.f9362i.l();
        }

        @Override // g1.e
        public long i() {
            return this.f9362i.e();
        }

        @Override // g1.e
        public long j(long j2, long j4) {
            return this.f9362i.c(j2, j4);
        }

        @Override // h1.j
        public String k() {
            return null;
        }

        @Override // h1.j
        public g1.e l() {
            return this;
        }

        @Override // h1.j
        public i m() {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends j {

        /* renamed from: i, reason: collision with root package name */
        public final Uri f9363i;

        /* renamed from: j, reason: collision with root package name */
        public final long f9364j;

        /* renamed from: k, reason: collision with root package name */
        private final String f9365k;

        /* renamed from: l, reason: collision with root package name */
        private final i f9366l;

        /* renamed from: m, reason: collision with root package name */
        private final m f9367m;

        public c(long j2, androidx.media3.common.a aVar, List list, k.e eVar, List list2, List list3, List list4, String str, long j4) {
            super(j2, aVar, list, eVar, list2, list3, list4);
            this.f9363i = Uri.parse(((h1.b) list.get(0)).a);
            i c2 = eVar.c();
            this.f9366l = c2;
            this.f9365k = str;
            this.f9364j = j4;
            this.f9367m = c2 != null ? null : new m(new i(null, 0L, j4));
        }

        @Override // h1.j
        public String k() {
            return this.f9365k;
        }

        @Override // h1.j
        public g1.e l() {
            return this.f9367m;
        }

        @Override // h1.j
        public i m() {
            return this.f9366l;
        }
    }

    private j(long j2, androidx.media3.common.a aVar, List list, k kVar, List list2, List list3, List list4) {
        y0.a.a(!list.isEmpty());
        this.a = j2;
        this.f9355b = aVar;
        this.f9356c = ImmutableList.copyOf(list);
        this.f9358e = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.f9359f = list3;
        this.f9360g = list4;
        this.f9361h = kVar.a(this);
        this.f9357d = kVar.b();
    }

    public static j o(long j2, androidx.media3.common.a aVar, List list, k kVar, List list2, List list3, List list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j2, aVar, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j2, aVar, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String k();

    public abstract g1.e l();

    public abstract i m();

    public i n() {
        return this.f9361h;
    }
}
