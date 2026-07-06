package io.appmetrica.analytics.impl;

import com.badlogic.gdx.graphics.GL31;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.fg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0304fg implements Converter {
    public final Xi a;

    /* renamed from: b, reason: collision with root package name */
    public final C0650ta f11295b;

    /* renamed from: c, reason: collision with root package name */
    public final C0650ta f11296c;

    public C0304fg() {
        this(new Xi(), new C0650ta(100), new C0650ta(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT));
    }

    public C0304fg(Xi xi, C0650ta c0650ta, C0650ta c0650ta2) {
        this.a = xi;
        this.f11295b = c0650ta;
        this.f11296c = c0650ta2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(C0731wg c0731wg) {
        Ci ci;
        C0574q8 c0574q8 = new C0574q8();
        Ln a = this.f11295b.a(c0731wg.a);
        c0574q8.a = StringUtils.getUTF8Bytes((String) a.a);
        Ln a3 = this.f11296c.a(c0731wg.f12140b);
        c0574q8.f11862b = StringUtils.getUTF8Bytes((String) a3.a);
        C0204bj c0204bj = c0731wg.f12141c;
        if (c0204bj != null) {
            ci = this.a.fromModel(c0204bj);
            c0574q8.f11863c = (C0598r8) ci.a;
        } else {
            ci = null;
        }
        return new Ci(c0574q8, new C0188b3(C0188b3.b(a, a3, ci)));
    }

    public final C0731wg a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
