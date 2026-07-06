package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class V {
    public final C0713vn a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10678b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10679c;

    public V(C0713vn c0713vn, ArrayList arrayList, String str) {
        this.a = c0713vn;
        this.f10678b = arrayList == null ? Collections.emptyList() : CollectionUtils.unmodifiableListCopy(arrayList);
        this.f10679c = str;
    }
}
