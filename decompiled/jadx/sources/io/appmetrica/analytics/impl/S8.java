package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* loaded from: classes4.dex */
public final class S8 {
    public final Q8 a;

    /* renamed from: b, reason: collision with root package name */
    public final R8 f10552b;

    /* renamed from: c, reason: collision with root package name */
    public final IBinaryDataHelper f10553c;

    public S8(Context context, R4 r4) {
        this(new R8(), new Q8(), C0526oa.k().B().a(context, r4));
    }

    public S8(R8 r82, Q8 q8, IBinaryDataHelper iBinaryDataHelper) {
        this.f10552b = r82;
        this.a = q8;
        this.f10553c = iBinaryDataHelper;
    }
}
