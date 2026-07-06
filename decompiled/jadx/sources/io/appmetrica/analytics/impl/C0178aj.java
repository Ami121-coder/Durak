package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.lang.ref.WeakReference;

/* renamed from: io.appmetrica.analytics.impl.aj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0178aj implements InterfaceC0440l {
    public Ue a;

    /* renamed from: b, reason: collision with root package name */
    public ScreenInfo f10934b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10935c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10936d;

    /* renamed from: e, reason: collision with root package name */
    public final Zi f10937e = new Zi();

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f10938f = new WeakReference(null);

    public final Ue a(Context context) {
        if (this.a == null) {
            this.a = new Ue(C0215c4.l().c(context).a(context));
        }
        Ue ue = this.a;
        kotlin.jvm.internal.p.f(ue);
        return ue;
    }

    public final synchronized void a(Activity activity) {
        this.f10938f = new WeakReference(activity);
        if (!this.f10936d) {
            this.f10934b = a((Context) activity).p();
            this.f10935c = a((Context) activity).t();
            this.f10936d = true;
        }
        if (this.f10934b == null) {
            c(activity);
        }
    }

    public final void a(Ue ue) {
        this.a = ue;
    }

    public final synchronized ScreenInfo b(Context context) {
        try {
            if (!this.f10936d) {
                this.f10934b = a(context).p();
                this.f10935c = a(context).t();
                this.f10936d = true;
            }
            c((Context) this.f10938f.get());
            if (this.f10934b == null) {
                if (!AndroidUtils.isApiAchieved(30)) {
                    c(context);
                } else if (!this.f10935c) {
                    c(context);
                    this.f10935c = true;
                    a(context).v();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f10934b;
    }

    public final void c(Context context) {
        if (context != null) {
            this.f10937e.getClass();
            ScreenInfo a = Zi.a(context);
            if (a == null || kotlin.jvm.internal.p.e(a, this.f10934b)) {
                return;
            }
            this.f10934b = a;
            a(context).a(this.f10934b);
        }
    }
}
