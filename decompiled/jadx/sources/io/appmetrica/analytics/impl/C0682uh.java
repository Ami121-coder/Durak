package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.uh, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0682uh {
    public final Q5 a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12034b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12035c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f12036d;

    /* renamed from: e, reason: collision with root package name */
    public final Eh f12037e;

    public C0682uh(Q5 q5, boolean z4, int i4, HashMap hashMap, Eh eh) {
        this.a = q5;
        this.f12034b = z4;
        this.f12035c = i4;
        this.f12036d = hashMap;
        this.f12037e = eh;
    }

    public final String toString() {
        return Application.s("ﵗ") + this.a + Application.s("ﵘ") + this.f12035c + Application.s("ﵙ") + this.f12037e + Application.s("ﵚ") + this.f12034b + Application.s("ﵛ") + this.f12036d + ')';
    }
}
