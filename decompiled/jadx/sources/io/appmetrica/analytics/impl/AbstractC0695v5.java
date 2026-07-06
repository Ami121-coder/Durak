package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
import java.util.Locale;

/* renamed from: io.appmetrica.analytics.impl.v5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0695v5 {
    public static final List a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f12052b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f12053c;

    static {
        String s4 = Application.s("ﵨ");
        String s5 = Application.s("ﵩ");
        String s6 = Application.s("ﵪ");
        String s7 = Application.s("ﵫ");
        a = CollectionUtils.createSortedListWithoutRepetitions(s6, s7, s4, s5);
        Locale locale = Locale.US;
        String s8 = Application.s("ﵬ");
        String s9 = Application.s("ﵭ");
        String s10 = Application.s("ﵮ");
        f12052b = String.format(locale, Application.s("ﵰ"), s4, s8, s6, s7, s9, s10, Application.s("ﵯ"));
        f12053c = String.format(locale, Application.s("ﵱ"), s9, s6, s9, s9, s10, s8, s6, s6);
    }
}
