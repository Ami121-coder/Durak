package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.SystemClock;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.pb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0552pb {
    public final Handler a;

    /* renamed from: b, reason: collision with root package name */
    public final J2 f11830b;

    /* renamed from: c, reason: collision with root package name */
    public final RunnableC0577qb f11831c;

    public C0552pb(Handler handler, J2 j2) {
        this.a = handler;
        this.f11830b = j2;
        this.f11831c = new RunnableC0577qb(handler, j2);
    }

    public static void a(Handler handler, J2 j2, Runnable runnable) {
        handler.removeCallbacks(runnable, j2.f10213b.f10186b.getApiKey());
        handler.postAtTime(runnable, j2.f10213b.f10186b.getApiKey(), SystemClock.uptimeMillis() + (((Integer) WrapUtils.getOrDefault(j2.f10213b.f10186b.getSessionTimeout(), 10)).intValue() * HttpStatus.SC_INTERNAL_SERVER_ERROR));
    }
}
