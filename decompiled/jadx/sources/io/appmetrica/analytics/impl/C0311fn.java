package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* renamed from: io.appmetrica.analytics.impl.fn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0311fn {
    public final C0790z0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Go f11311b;

    /* renamed from: c, reason: collision with root package name */
    public final C0515o f11312c;

    /* renamed from: d, reason: collision with root package name */
    public final Vk f11313d;

    /* renamed from: e, reason: collision with root package name */
    public final F5 f11314e;

    /* renamed from: f, reason: collision with root package name */
    public final C0247da f11315f;

    public C0311fn(C0790z0 c0790z0, Go go) {
        this(c0790z0, go, C0215c4.l().a(), C0215c4.l().o(), C0215c4.l().h(), C0215c4.l().k());
    }

    public C0311fn(C0790z0 c0790z0, Go go, C0515o c0515o, Vk vk, F5 f5, C0247da c0247da) {
        this.a = c0790z0;
        this.f11311b = go;
        this.f11312c = c0515o;
        this.f11313d = vk;
        this.f11314e = f5;
        this.f11315f = c0247da;
    }

    public static Intent a(Activity activity) {
        return (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, Application.s("ﮏ"), Application.s("ﮐ"), new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.hq
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C0311fn.b((Activity) obj);
            }
        });
    }

    public static final Intent b(Activity activity) {
        return activity.getIntent();
    }
}
