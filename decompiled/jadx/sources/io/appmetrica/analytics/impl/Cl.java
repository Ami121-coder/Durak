package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Cl {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10059b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f10060c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f10061d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10062e;

    /* renamed from: f, reason: collision with root package name */
    public final Boolean f10063f;

    public Cl(StackTraceElement stackTraceElement) {
        this(stackTraceElement.getClassName(), stackTraceElement.getFileName(), Integer.valueOf(stackTraceElement.getLineNumber()), null, stackTraceElement.getMethodName(), Boolean.valueOf(stackTraceElement.isNativeMethod()));
    }

    public Cl(String str, String str2, Integer num, Integer num2, String str3, Boolean bool) {
        this.a = str;
        this.f10059b = str2;
        this.f10060c = num;
        this.f10061d = num2;
        this.f10062e = str3;
        this.f10063f = bool;
    }
}
