package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes4.dex */
public final class U9 {
    public final Sl a = new Sl();

    /* renamed from: b, reason: collision with root package name */
    public W9 f10644b = new W9();

    public final synchronized void a(W9 w9) {
        this.f10644b = w9;
    }

    public final synchronized void a(List list, HashMap hashMap) {
        Boolean bool;
        String s4;
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.p.e((String) it.next(), Application.s("了")) && (bool = this.f10644b.a) != null) {
                    boolean booleanValue = bool.booleanValue();
                    W9 w9 = this.f10644b;
                    IdentifierStatus identifierStatus = w9.f10764b;
                    String str = w9.f10765c;
                    if (booleanValue) {
                        s4 = Application.s("僚");
                    } else {
                        if (booleanValue) {
                            throw new NoWhenBranchMatchedException();
                        }
                        s4 = Application.s("寮");
                    }
                    hashMap.put(Application.s("了"), this.a.a(new IdentifiersResult(s4, identifierStatus, str)));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
