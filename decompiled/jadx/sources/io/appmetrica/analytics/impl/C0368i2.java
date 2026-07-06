package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import java.util.HashSet;

/* renamed from: io.appmetrica.analytics.impl.i2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0368i2 extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final wo f11406b;

    /* renamed from: c, reason: collision with root package name */
    public final Wj f11407c;

    public C0368i2(Y4 y4) {
        this(y4, y4.u(), Wj.c());
    }

    public C0368i2(Y4 y4, wo woVar, Wj wj) {
        super(y4);
        this.f11406b = woVar;
        this.f11407c = wj;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Y4 y4 = this.a;
        if (!this.f11406b.c() && !this.f11406b.d()) {
            if (((C0408jh) y4.f10820k.a()).f11503e) {
                this.f11407c.b();
            }
            N8 n8 = this.a.f10821l;
            if (n8.f10397c == null) {
                n8.a();
            }
            P8 p8 = n8.f10397c;
            p8.getClass();
            p8.f10469b = new HashSet();
            p8.f10471d = 0;
            P8 p82 = n8.f10397c;
            p82.a = true;
            S8 s8 = n8.f10396b;
            IBinaryDataHelper iBinaryDataHelper = s8.f10553c;
            R8 r82 = s8.f10552b;
            s8.a.getClass();
            iBinaryDataHelper.insert(Application.s("﯁"), r82.toByteArray((R8) Q8.a(p82)));
        }
        return false;
    }
}
