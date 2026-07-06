package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.m1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0467m1 implements Runnable {
    public final /* synthetic */ List a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11640b;

    public RunnableC0467m1(C0666u1 c0666u1, List list) {
        this.f11640b = c0666u1;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11640b).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}
