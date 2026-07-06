package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* loaded from: classes4.dex */
public final class Yh implements Runnable {
    public final /* synthetic */ List a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10874b;

    public Yh(C0306fi c0306fi, List list) {
        this.f10874b = c0306fi;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10874b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}
