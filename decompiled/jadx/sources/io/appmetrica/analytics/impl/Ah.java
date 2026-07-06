package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ICrashTransformer;

/* loaded from: classes4.dex */
public final class Ah extends AbstractC0422k6 {

    /* renamed from: d, reason: collision with root package name */
    public final Vn f9940d;

    public Ah(Context context, Vn vn, InterfaceC0397j6 interfaceC0397j6, ICrashTransformer iCrashTransformer) {
        this(vn, interfaceC0397j6, iCrashTransformer, new N9(context));
    }

    public Ah(Vn vn, InterfaceC0397j6 interfaceC0397j6, ICrashTransformer iCrashTransformer, N9 n9) {
        super(interfaceC0397j6, iCrashTransformer, n9);
        this.f9940d = vn;
    }
}
