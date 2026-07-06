package io.appmetrica.analytics.impl;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import com.google.android.play.core.common.Application;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.cb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC0222cb {
    f11044c(-1, Application.s("ﬃ")),
    f11045d(0, Application.s("ﬅ")),
    f11046e(1, Application.s("\ufb07")),
    f11047f(3, Application.s("\ufb09")),
    f11048g(7, Application.s("\ufb0b")),
    f11049h(42, Application.s("\ufb0d")),
    f11050i(40961, Application.s("\ufb0f")),
    f11051j(40962, Application.s("\ufb11")),
    f11052k(40976, Application.s("ﬓ")),
    f11053l(40977, Application.s("ﬕ")),
    f11054m(41000, Application.s("ﬗ")),
    f11055n(256, Application.s("\ufb19")),
    /* JADX INFO: Fake field, exist only in values array */
    EF5(1536, Application.s("\ufb1b")),
    f11056o(GL31.GL_TEXTURE_HEIGHT, Application.s("יִ")),
    /* JADX INFO: Fake field, exist only in values array */
    EF3(4098, Application.s("ײַ")),
    f11057p(5376, Application.s("ﬡ")),
    f11058q(5632, Application.s("ﬣ")),
    f11059r(5889, Application.s("ﬥ")),
    f11060s(GL20.GL_TEXTURE, Application.s("ﬧ")),
    f11061t(5891, Application.s("﬩")),
    f11062u(5892, Application.s("שׂ")),
    f11063v(5896, Application.s("שּׂ")),
    f11064w(5897, Application.s("אָ")),
    f11065x(5898, Application.s("בּ")),
    f11066y(5968, Application.s("דּ")),
    f11067z(GL30.GL_COLOR, Application.s("וּ")),
    A(GL30.GL_DEPTH, Application.s("\ufb37")),
    B(6400, Application.s("יּ")),
    C(GL31.GL_SHADER_STORAGE_BARRIER_BIT, Application.s("כּ")),
    D(8193, Application.s("\ufb3d")),
    E(8208, Application.s("\ufb3f")),
    F(8224, Application.s("סּ")),
    G(12288, Application.s("ףּ")),
    H(12289, Application.s("\ufb45")),
    /* JADX INFO: Fake field, exist only in values array */
    EF4(GL20.GL_COLOR_BUFFER_BIT, Application.s("קּ")),
    I(12290, Application.s("שּ")),
    J(12320, Application.s("וֹ"));

    public static final HashMap K = new HashMap();
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11068b;

    static {
        for (EnumC0222cb enumC0222cb : values()) {
            K.put(Integer.valueOf(enumC0222cb.a), enumC0222cb);
        }
    }

    EnumC0222cb(int i4, String str) {
        this.a = i4;
        this.f11068b = str;
    }

    public static EnumC0222cb a(int i4) {
        EnumC0222cb enumC0222cb = (EnumC0222cb) K.get(Integer.valueOf(i4));
        return enumC0222cb == null ? f11044c : enumC0222cb;
    }

    public final int a() {
        return this.a;
    }
}
