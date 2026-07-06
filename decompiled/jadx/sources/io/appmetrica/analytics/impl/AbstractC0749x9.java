package io.appmetrica.analytics.impl;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.x9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0749x9 {
    public static final Set a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumSet f12158b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumSet f12159c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumSet f12160d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumSet f12161e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumSet f12162f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumSet f12163g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumSet f12164h;

    /* renamed from: i, reason: collision with root package name */
    public static final List f12165i;

    /* renamed from: j, reason: collision with root package name */
    public static final List f12166j;

    static {
        EnumC0222cb enumC0222cb = EnumC0222cb.f11059r;
        EnumC0222cb enumC0222cb2 = EnumC0222cb.f11060s;
        a = CollectionUtils.unmodifiableSetOf(5892, 5896, 5891, 5889, Integer.valueOf(GL20.GL_TEXTURE), 5968);
        EnumC0222cb enumC0222cb3 = EnumC0222cb.f11044c;
        EnumC0222cb enumC0222cb4 = EnumC0222cb.f11055n;
        EnumC0222cb enumC0222cb5 = EnumC0222cb.f11056o;
        EnumC0222cb enumC0222cb6 = EnumC0222cb.f11057p;
        EnumC0222cb enumC0222cb7 = EnumC0222cb.f11058q;
        EnumC0222cb enumC0222cb8 = EnumC0222cb.f11065x;
        EnumC0222cb enumC0222cb9 = EnumC0222cb.D;
        f12158b = EnumSet.of(enumC0222cb3, enumC0222cb4, enumC0222cb5, enumC0222cb6, enumC0222cb7, EnumC0222cb.f11067z, enumC0222cb8, enumC0222cb2, enumC0222cb9);
        EnumC0222cb enumC0222cb10 = EnumC0222cb.f11047f;
        EnumC0222cb enumC0222cb11 = EnumC0222cb.f11064w;
        f12159c = EnumSet.of(enumC0222cb10, enumC0222cb, enumC0222cb2, enumC0222cb8, enumC0222cb11);
        EnumC0222cb enumC0222cb12 = EnumC0222cb.f11046e;
        f12160d = EnumSet.of(enumC0222cb, enumC0222cb2, EnumC0222cb.f11061t, EnumC0222cb.f11062u, EnumC0222cb.f11063v, enumC0222cb11, enumC0222cb8, enumC0222cb12, EnumC0222cb.f11049h, EnumC0222cb.f11054m, EnumC0222cb.f11052k, EnumC0222cb.f11053l, enumC0222cb4, EnumC0222cb.f11045d, EnumC0222cb.f11050i, EnumC0222cb.f11051j, enumC0222cb5, enumC0222cb6, enumC0222cb7, EnumC0222cb.A, EnumC0222cb.B, EnumC0222cb.E, EnumC0222cb.F, EnumC0222cb.f11066y);
        f12161e = EnumSet.of(enumC0222cb12);
        f12162f = EnumSet.of(enumC0222cb12);
        f12163g = EnumSet.of(enumC0222cb8);
        f12164h = EnumSet.of(EnumC0222cb.f11048g, enumC0222cb4, enumC0222cb9, enumC0222cb2, enumC0222cb8);
        f12165i = Arrays.asList(0, Integer.valueOf(GL30.GL_DEPTH), Integer.valueOf(GL31.GL_TEXTURE_HEIGHT), 8224);
        f12166j = Arrays.asList(12290);
    }
}
