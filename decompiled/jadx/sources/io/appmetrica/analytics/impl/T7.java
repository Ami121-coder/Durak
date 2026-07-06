package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public final class T7 {

    /* renamed from: b, reason: collision with root package name */
    public static final T7 f10592b;

    /* renamed from: c, reason: collision with root package name */
    public static final T7 f10593c;

    /* renamed from: d, reason: collision with root package name */
    public static final T7 f10594d;

    /* renamed from: e, reason: collision with root package name */
    public static final T7 f10595e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ T7[] f10596f;
    public final String a;

    static {
        String s4 = Application.s("捻");
        T7 t7 = new T7(0, s4, s4);
        f10592b = t7;
        String s5 = Application.s("殮");
        T7 t72 = new T7(1, s5, s5);
        f10593c = t72;
        String s6 = Application.s("簾");
        T7 t73 = new T7(2, s6, s6);
        f10594d = t73;
        String s7 = Application.s("獵");
        T7 t74 = new T7(3, s7, s7);
        f10595e = t74;
        f10596f = new T7[]{t7, t72, t73, t74};
    }

    public T7(int i4, String str, String str2) {
        this.a = str2;
    }

    public static T7 valueOf(String str) {
        return (T7) Enum.valueOf(T7.class, str);
    }

    public static T7[] values() {
        return (T7[]) f10596f.clone();
    }
}
