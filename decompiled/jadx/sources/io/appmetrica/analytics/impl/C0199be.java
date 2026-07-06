package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.be, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0199be implements ro {
    public final String a;

    public C0199be(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(Object obj) {
        if (obj != null) {
            return new po(this, true, "");
        }
        return new po(this, false, this.a + Application.s("\ufaee"));
    }

    public final String a() {
        return this.a;
    }
}
