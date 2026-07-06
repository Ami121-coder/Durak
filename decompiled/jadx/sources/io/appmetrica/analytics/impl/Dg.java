package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;

/* loaded from: classes4.dex */
public final class Dg implements ProtobufConverter {
    public final En a;

    /* renamed from: b, reason: collision with root package name */
    public final W f10070b;

    /* renamed from: c, reason: collision with root package name */
    public final C0372i6 f10071c;

    /* renamed from: d, reason: collision with root package name */
    public final Al f10072d;

    /* renamed from: e, reason: collision with root package name */
    public final He f10073e;

    /* renamed from: f, reason: collision with root package name */
    public final Ie f10074f;

    public Dg() {
        this(new En(), new W(new C0738wn()), new C0372i6(), new Al(), new He(), new Ie());
    }

    public Dg(En en, W w2, C0372i6 c0372i6, Al al, He he, Ie ie) {
        this.a = en;
        this.f10070b = w2;
        this.f10071c = c0372i6;
        this.f10072d = al;
        this.f10073e = he;
        this.f10074f = ie;
    }

    public final Cg a(Y5 y5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y5 fromModel(Cg cg) {
        Y5 y5 = new Y5();
        y5.f10841f = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(cg.a, y5.f10841f));
        Pn pn = cg.f10043b;
        if (pn != null) {
            Fn fn = pn.a;
            if (fn != null) {
                y5.a = this.a.fromModel(fn);
            }
            V v4 = pn.f10475b;
            if (v4 != null) {
                y5.f10837b = this.f10070b.fromModel(v4);
            }
            List<Cl> list = pn.f10476c;
            if (list != null) {
                y5.f10840e = this.f10072d.fromModel(list);
            }
            y5.f10838c = (String) WrapUtils.getOrDefault(pn.f10480g, y5.f10838c);
            y5.f10839d = this.f10071c.a(pn.f10481h);
            if (!TextUtils.isEmpty(pn.f10477d)) {
                y5.f10844i = this.f10073e.fromModel(pn.f10477d);
            }
            if (!TextUtils.isEmpty(pn.f10478e)) {
                y5.f10845j = pn.f10478e.getBytes();
            }
            if (!ko.a(pn.f10479f)) {
                y5.f10846k = this.f10074f.fromModel(pn.f10479f);
            }
        }
        return y5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
