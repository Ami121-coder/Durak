package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.fm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0310fm implements ProtobufConverter {
    public final C0779ye a = new C0779ye();

    /* renamed from: b, reason: collision with root package name */
    public final C0324ga f11303b = new C0324ga();

    /* renamed from: c, reason: collision with root package name */
    public final Gm f11304c = new Gm();

    /* renamed from: d, reason: collision with root package name */
    public final C0317g3 f11305d = new C0317g3();

    /* renamed from: e, reason: collision with root package name */
    public final C0518o2 f11306e = new C0518o2();

    /* renamed from: f, reason: collision with root package name */
    public final C0746x6 f11307f = new C0746x6();

    /* renamed from: g, reason: collision with root package name */
    public final Cm f11308g = new Cm();

    /* renamed from: h, reason: collision with root package name */
    public final C0554pd f11309h = new C0554pd();

    /* renamed from: i, reason: collision with root package name */
    public final D9 f11310i = new D9();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0387im toModel(C0712vm c0712vm) {
        C0362hm c0362hm = new C0362hm(this.f11303b.toModel(c0712vm.f12096i));
        c0362hm.a = c0712vm.a;
        c0362hm.f11384j = c0712vm.f12097j;
        c0362hm.f11377c = c0712vm.f12091d;
        c0362hm.f11376b = Arrays.asList(c0712vm.f12090c);
        c0362hm.f11381g = Arrays.asList(c0712vm.f12094g);
        c0362hm.f11380f = Arrays.asList(c0712vm.f12093f);
        c0362hm.f11378d = c0712vm.f12092e;
        c0362hm.f11379e = c0712vm.f12105r;
        c0362hm.f11382h = Arrays.asList(c0712vm.f12102o);
        c0362hm.f11385k = c0712vm.f12098k;
        c0362hm.f11386l = c0712vm.f12099l;
        c0362hm.f11391q = c0712vm.f12100m;
        c0362hm.f11389o = c0712vm.f12089b;
        c0362hm.f11390p = c0712vm.f12104q;
        c0362hm.f11394t = c0712vm.f12106s;
        c0362hm.f11395u = c0712vm.f12107t;
        c0362hm.f11392r = c0712vm.f12101n;
        c0362hm.f11396v = c0712vm.f12108u;
        c0362hm.f11397w = new RetryPolicyConfig(c0712vm.f12110w, c0712vm.f12111x);
        c0362hm.f11383i = this.f11307f.toModel(c0712vm.f12095h);
        C0637sm c0637sm = c0712vm.f12109v;
        if (c0637sm != null) {
            this.a.getClass();
            c0362hm.f11388n = new C0754xe(c0637sm.a, c0637sm.f11953b);
        }
        C0687um c0687um = c0712vm.f12103p;
        if (c0687um != null) {
            this.f11304c.getClass();
            c0362hm.f11393s = new Fm(c0687um.a);
        }
        C0513nm c0513nm = c0712vm.f12112y;
        if (c0513nm != null) {
            this.f11305d.getClass();
            c0362hm.f11398x = new C0265e3(c0513nm.a);
        }
        C0488mm c0488mm = c0712vm.f12113z;
        if (c0488mm != null) {
            c0362hm.f11399y = this.f11306e.toModel(c0488mm);
        }
        C0662tm c0662tm = c0712vm.A;
        if (c0662tm != null) {
            this.f11308g.getClass();
            c0362hm.f11400z = new Bm(c0662tm.a);
        }
        c0362hm.A = this.f11309h.toModel(c0712vm.B);
        C0563pm c0563pm = c0712vm.C;
        if (c0563pm != null) {
            this.f11310i.getClass();
            c0362hm.B = new C9(c0563pm.a);
        }
        return new C0387im(c0362hm);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0712vm fromModel(C0387im c0387im) {
        C0712vm c0712vm = new C0712vm();
        c0712vm.f12106s = c0387im.f11472u;
        c0712vm.f12107t = c0387im.f11473v;
        String str = c0387im.a;
        if (str != null) {
            c0712vm.a = str;
        }
        List list = c0387im.f11457f;
        if (list != null) {
            c0712vm.f12093f = (String[]) list.toArray(new String[list.size()]);
        }
        List list2 = c0387im.f11458g;
        if (list2 != null) {
            c0712vm.f12094g = (String[]) list2.toArray(new String[list2.size()]);
        }
        List list3 = c0387im.f11453b;
        if (list3 != null) {
            c0712vm.f12090c = (String[]) list3.toArray(new String[list3.size()]);
        }
        List list4 = c0387im.f11459h;
        if (list4 != null) {
            c0712vm.f12102o = (String[]) list4.toArray(new String[list4.size()]);
        }
        Map<String, ? extends List<String>> map = c0387im.f11460i;
        if (map != null) {
            c0712vm.f12095h = this.f11307f.fromModel(map);
        }
        C0754xe c0754xe = c0387im.f11470s;
        if (c0754xe != null) {
            c0712vm.f12109v = this.a.fromModel(c0754xe);
        }
        String str2 = c0387im.f11461j;
        if (str2 != null) {
            c0712vm.f12097j = str2;
        }
        String str3 = c0387im.f11454c;
        if (str3 != null) {
            c0712vm.f12091d = str3;
        }
        String str4 = c0387im.f11455d;
        if (str4 != null) {
            c0712vm.f12092e = str4;
        }
        String str5 = c0387im.f11456e;
        if (str5 != null) {
            c0712vm.f12105r = str5;
        }
        c0712vm.f12096i = this.f11303b.fromModel(c0387im.f11464m);
        String str6 = c0387im.f11462k;
        if (str6 != null) {
            c0712vm.f12098k = str6;
        }
        String str7 = c0387im.f11463l;
        if (str7 != null) {
            c0712vm.f12099l = str7;
        }
        c0712vm.f12100m = c0387im.f11467p;
        c0712vm.f12089b = c0387im.f11465n;
        c0712vm.f12104q = c0387im.f11466o;
        RetryPolicyConfig retryPolicyConfig = c0387im.f11471t;
        c0712vm.f12110w = retryPolicyConfig.maxIntervalSeconds;
        c0712vm.f12111x = retryPolicyConfig.exponentialMultiplier;
        String str8 = c0387im.f11468q;
        if (str8 != null) {
            c0712vm.f12101n = str8;
        }
        Fm fm = c0387im.f11469r;
        if (fm != null) {
            this.f11304c.getClass();
            C0687um c0687um = new C0687um();
            c0687um.a = fm.a;
            c0712vm.f12103p = c0687um;
        }
        c0712vm.f12108u = c0387im.f11474w;
        C0265e3 c0265e3 = c0387im.f11475x;
        if (c0265e3 != null) {
            this.f11305d.getClass();
            C0513nm c0513nm = new C0513nm();
            c0513nm.a = c0265e3.a;
            c0712vm.f12112y = c0513nm;
        }
        C0493n2 c0493n2 = c0387im.f11476y;
        if (c0493n2 != null) {
            c0712vm.f12113z = this.f11306e.fromModel(c0493n2);
        }
        c0712vm.A = this.f11308g.fromModel(c0387im.f11477z);
        c0712vm.B = this.f11309h.fromModel(c0387im.A);
        c0712vm.C = this.f11310i.fromModel(c0387im.B);
        return c0712vm;
    }
}
