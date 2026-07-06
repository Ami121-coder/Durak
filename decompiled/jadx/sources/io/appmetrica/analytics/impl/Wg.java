package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* loaded from: classes4.dex */
public final class Wg extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final N8 f10770b;

    public Wg(Y4 y4) {
        this(y4, y4.j());
    }

    public Wg(Y4 y4, N8 n8) {
        super(y4);
        this.f10770b = n8;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        EnumC0272ea enumC0272ea;
        if (!TextUtils.isEmpty(q5.getName())) {
            N8 n8 = this.f10770b;
            String name = q5.getName();
            if (n8.f10397c == null) {
                n8.a();
            }
            int hashCode = name.hashCode();
            if (n8.f10397c.f10469b.contains(Integer.valueOf(hashCode))) {
                enumC0272ea = EnumC0272ea.f11189d;
            } else {
                P8 p8 = n8.f10397c;
                EnumC0272ea enumC0272ea2 = p8.a ? EnumC0272ea.f11188c : EnumC0272ea.f11187b;
                if (p8.f10471d < 1000) {
                    p8.f10469b.add(Integer.valueOf(hashCode));
                    p8.f10471d++;
                } else {
                    p8.a = false;
                }
                S8 s8 = n8.f10396b;
                P8 p82 = n8.f10397c;
                IBinaryDataHelper iBinaryDataHelper = s8.f10553c;
                R8 r82 = s8.f10552b;
                s8.a.getClass();
                iBinaryDataHelper.insert(Application.s("祥"), r82.toByteArray((R8) Q8.a(p82)));
                enumC0272ea = enumC0272ea2;
            }
            q5.f10498k = enumC0272ea;
        }
        return false;
    }
}
