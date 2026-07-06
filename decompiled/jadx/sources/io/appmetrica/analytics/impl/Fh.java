package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* loaded from: classes4.dex */
public final class Fh implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f10124b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10125c;

    public Fh(C0306fi c0306fi, String str, List list) {
        this.f10125c = c0306fi;
        this.a = str;
        this.f10124b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10125c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportEvent(this.a, CollectionUtils.getMapFromList(this.f10124b));
    }
}
