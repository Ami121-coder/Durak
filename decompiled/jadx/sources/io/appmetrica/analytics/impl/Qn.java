package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.List;

/* loaded from: classes4.dex */
public final class Qn implements ProtobufConverter {
    public final En a;

    /* renamed from: b, reason: collision with root package name */
    public final W f10523b;

    /* renamed from: c, reason: collision with root package name */
    public final C0372i6 f10524c;

    /* renamed from: d, reason: collision with root package name */
    public final Al f10525d;

    /* renamed from: e, reason: collision with root package name */
    public final He f10526e;

    /* renamed from: f, reason: collision with root package name */
    public final Ie f10527f;

    public Qn() {
        this(new En(), new W(new C0738wn()), new C0372i6(), new Al(), new He(), new Ie());
    }

    public Qn(En en, W w2, C0372i6 c0372i6, Al al, He he, Ie ie) {
        this.f10523b = w2;
        this.a = en;
        this.f10524c = c0372i6;
        this.f10525d = al;
        this.f10526e = he;
        this.f10527f = ie;
    }

    public final Pn a(W5 w5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W5 fromModel(Pn pn) {
        W5 w5 = new W5();
        Fn fn = pn.a;
        if (fn != null) {
            w5.a = this.a.fromModel(fn);
        }
        V v4 = pn.f10475b;
        if (v4 != null) {
            w5.f10755b = this.f10523b.fromModel(v4);
        }
        List<Cl> list = pn.f10476c;
        if (list != null) {
            w5.f10758e = this.f10525d.fromModel(list);
        }
        String str = pn.f10480g;
        if (str != null) {
            w5.f10756c = str;
        }
        w5.f10757d = this.f10524c.a(pn.f10481h);
        if (!TextUtils.isEmpty(pn.f10477d)) {
            w5.f10761h = this.f10526e.fromModel(pn.f10477d);
        }
        if (!TextUtils.isEmpty(pn.f10478e)) {
            w5.f10762i = pn.f10478e.getBytes();
        }
        if (!ko.a(pn.f10479f)) {
            w5.f10763j = this.f10527f.fromModel(pn.f10479f);
        }
        return w5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
