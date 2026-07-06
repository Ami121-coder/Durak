package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.ui, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0683ui extends C0439kn {

    /* renamed from: d, reason: collision with root package name */
    public final RunnableC0658ti f12038d;

    /* renamed from: e, reason: collision with root package name */
    public final ICommonExecutor f12039e;

    public C0683ui(Y4 y4, Jl jl, ICommonExecutor iCommonExecutor) {
        super(y4, jl);
        this.f12038d = new RunnableC0658ti(this);
        this.f12039e = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.impl.C0439kn
    public final void a() {
        this.f12039e.remove(this.f12038d);
    }

    @Override // io.appmetrica.analytics.impl.C0439kn
    public final void f() {
        this.f11581b.a();
        C0408jh c0408jh = (C0408jh) ((Y4) this.a).f10820k.a();
        if (c0408jh.f11509k.a(c0408jh.f11508j)) {
            String str = c0408jh.f11511m;
            if (TextUtils.isEmpty(str) || Application.s("ﵜ").equals(str)) {
                return;
            }
            try {
                a(Vd.a((Y4) this.a));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.C0439kn
    public final void g() {
        this.f12039e.executeDelayed(this.f12038d, TimeUnit.SECONDS.toMillis(1L));
    }

    public final void h() {
        if (this.f11582c.get()) {
            return;
        }
        this.f12039e.remove(this.f12038d);
        if (((C0408jh) ((Y4) this.a).f10820k.a()).f11505g > 0) {
            this.f12039e.executeDelayed(this.f12038d, TimeUnit.SECONDS.toMillis(((C0408jh) ((Y4) this.a).f10820k.a()).f11505g));
        }
    }
}
