package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.qe, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0580qe implements J6 {
    public final File a;

    /* renamed from: b, reason: collision with root package name */
    public final Ig f11869b;

    public C0580qe(File file, Ig ig) {
        this.a = file;
        this.f11869b = ig;
    }

    @Override // io.appmetrica.analytics.impl.J6
    public final File a(Context context, String str) {
        return new File(this.a, this.f11869b.a(str));
    }
}
