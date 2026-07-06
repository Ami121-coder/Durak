package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.q1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0567q1 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f11850b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11851c;

    public RunnableC0567q1(C0666u1 c0666u1, String str, List list) {
        this.f11851c = c0666u1;
        this.a = str;
        this.f11850b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11851c).reportEvent(this.a, CollectionUtils.getMapFromList(this.f11850b));
    }
}
