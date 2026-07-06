package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.ki, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0434ki implements ro {
    public final Map a;

    public C0434ki(Map<String, ?> map) {
        this.a = map;
    }

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(String str) {
        return this.a.containsKey(str) ? new po(this, false, String.format(Application.s("ﱌ"), str)) : new po(this, true, "");
    }
}
