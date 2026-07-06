package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.appsetid.internal.AppSetIdRetriever;
import io.appmetrica.analytics.appsetid.internal.IAppSetIdRetriever;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* renamed from: io.appmetrica.analytics.impl.c2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0213c2 {
    public static final IAppSetIdRetriever a() {
        return ReflectionUtils.detectClassExists(Application.s("ﬀ")) ? new AppSetIdRetriever() : new V7();
    }
}
