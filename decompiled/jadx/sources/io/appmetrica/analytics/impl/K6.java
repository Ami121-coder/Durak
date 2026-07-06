package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import java.io.File;

@DoNotInline
/* loaded from: classes4.dex */
public final class K6 implements J6 {
    private final Ig a;

    public K6(Ig ig) {
        this.a = ig;
    }

    @Override // io.appmetrica.analytics.impl.J6
    public File a(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), this.a.a(str));
    }
}
