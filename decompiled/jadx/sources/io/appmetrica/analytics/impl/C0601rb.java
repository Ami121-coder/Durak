package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.rb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0601rb implements ro {
    @Override // io.appmetrica.analytics.impl.ro
    public final po a(String str) {
        return str == null ? new po(this, false, Application.s("ﳷ")) : str.startsWith(Application.s("ﳸ")) ? new po(this, false, Application.s("ﳹ")) : str.length() > 200 ? new po(this, false, Application.s("ﳺ")) : new po(this, true, "");
    }
}
