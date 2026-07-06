package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Mk {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final Hk f10376b;

    /* renamed from: c, reason: collision with root package name */
    public final Lk f10377c;

    /* renamed from: d, reason: collision with root package name */
    public final IBinaryDataHelper f10378d;

    public Mk(Context context, R4 r4) {
        r4.a();
        this.a = Application.s("\uf87f");
        this.f10376b = new Hk();
        this.f10377c = new Lk();
        this.f10378d = C0526oa.k().B().a(context, r4);
    }

    public final Map a() {
        try {
            byte[] bArr = this.f10378d.get(this.a);
            if (bArr != null) {
                if (!(bArr.length == 0)) {
                    return this.f10376b.toModel(this.f10377c.toState(bArr));
                }
            }
        } catch (Throwable unused) {
        }
        Hk hk = this.f10376b;
        this.f10377c.getClass();
        return hk.toModel(new Jk());
    }
}
