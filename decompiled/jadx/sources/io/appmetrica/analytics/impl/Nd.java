package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes4.dex */
public final /* synthetic */ class Nd extends FunctionReferenceImpl implements l7.l {
    public Nd(Object obj) {
        super(1, obj, Od.class, Application.s("\uf8b6"), Application.s("\uf8b5"), 0);
    }

    public final Object invoke(Object obj) {
        Od od = (Od) ((CallableReference) this).receiver;
        od.a.markCrashCompleted((String) obj);
        od.a.deleteCompletedCrashes();
        return z6.q.a;
    }
}
