package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.KotlinVersion;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class Xg implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        TimePassedChecker timePassedChecker = new TimePassedChecker();
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        Ye y4 = C0526oa.I.y();
        if (timePassedChecker.didTimePassMillis(y4.f(), TimeUnit.DAYS.toMillis(1L), Application.s("禍"))) {
            KotlinVersion kotlinVersion = KotlinVersion.CURRENT;
            Pair a = z6.g.a(Application.s("禎"), Integer.valueOf(kotlinVersion.getMajor()));
            Pair a3 = z6.g.a(Application.s("穀"), Integer.valueOf(kotlinVersion.getMinor()));
            Pair a5 = z6.g.a(Application.s("突"), Integer.valueOf(kotlinVersion.getPatch()));
            StringBuilder sb = new StringBuilder();
            sb.append(kotlinVersion.getMajor());
            sb.append('.');
            sb.append(kotlinVersion.getMinor());
            sb.append('.');
            sb.append(kotlinVersion.getPatch());
            Map m4 = kotlin.collections.c.m(new Pair[]{a, a3, a5, z6.g.a(Application.s("節"), sb.toString())});
            Pj pj = AbstractC0510nj.a;
            pj.getClass();
            pj.a(new Oj(Application.s("練"), m4));
            y4.c(systemTimeProvider.currentTimeMillis()).b();
        }
    }
}
