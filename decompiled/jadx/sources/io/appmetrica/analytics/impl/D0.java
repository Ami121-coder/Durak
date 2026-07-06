package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* loaded from: classes4.dex */
public abstract class D0 {
    public static Af a(Context context, C6 c6) {
        return new Af(context, c6);
    }

    public static C6 a(Handler handler, C0 c02) {
        return new C6(handler, c02);
    }

    public static Nl a(Context context, C0708vi c0708vi, Ue ue, Handler handler) {
        return new Nl(c0708vi, new Vl(context, ue), handler);
    }

    public static C0224cd a(Context context) {
        return new C0224cd(C0215c4.l().f11002c.a(), C0215c4.l().b(context), Application.s("\uf731"), new SystemTimeProvider());
    }

    public static C0381ig a(C0708vi c0708vi, Ue ue, Handler handler) {
        return new C0381ig(c0708vi, ue, handler, ue.s());
    }

    public static C0383ii a(Context context, Af af, C0708vi c0708vi, Handler handler, Nl nl) {
        return new C0383ii(context, af, c0708vi, handler, nl);
    }

    public static C0708vi a(Af af, Context context, ICommonExecutor iCommonExecutor) {
        C0541p0 c0541p0 = new C0541p0(context, iCommonExecutor);
        return new C0708vi(c0541p0, new Rn(new C0477mb()), new G4(af), new Xj(context, c0541p0));
    }
}
