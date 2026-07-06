package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.z7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0797z7 {
    public final Ja a;

    /* renamed from: b, reason: collision with root package name */
    public String f12232b = "";

    public C0797z7(Ja ja) {
        this.a = ja;
    }

    public final void a(String str, boolean z4) {
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null || kotlin.jvm.internal.p.e(this.f12232b, str)) {
                return;
            }
            this.f12232b = str;
            this.a.a(str, z4);
        }
    }
}
