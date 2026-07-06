package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.UUID;

/* renamed from: io.appmetrica.analytics.impl.h0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0340h0 implements ro {
    @Override // io.appmetrica.analytics.impl.ro
    public final po a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new po(this, false, Application.s("﮸"));
        }
        try {
            UUID.fromString(str);
            return new po(this, true, "");
        } catch (Throwable unused) {
            return new po(this, false, Application.s("﮹") + str + Application.s("﮺"));
        }
    }
}
