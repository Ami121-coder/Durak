package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Collection;
import org.json.JSONArray;

/* renamed from: io.appmetrica.analytics.impl.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0664u implements InterfaceC0714w {
    public final String a = Application.s("﵌");

    public final String a() {
        try {
            return new JSONArray((Collection) a7.r.r0(a7.r.e(this.a), C0215c4.l().m().f10884d)).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
