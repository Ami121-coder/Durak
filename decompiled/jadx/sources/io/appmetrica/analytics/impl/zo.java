package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public final class zo {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f12245b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final vo f12246c;

    /* renamed from: d, reason: collision with root package name */
    public final vo f12247d;

    public zo(Context context) {
        this.a = context;
        C0221ca c0221ca = new C0221ca(context, Application.s("︎"));
        this.f12246c = new vo(C0526oa.k().y(), c0221ca);
        this.f12247d = new vo(new Ye(C0526oa.k().B().e(context)), c0221ca);
    }

    public final vo a() {
        return this.f12246c;
    }

    public final vo b() {
        return this.f12247d;
    }
}
