package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.vn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0713vn {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12114b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12115c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12116d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f12117e;

    /* renamed from: f, reason: collision with root package name */
    public final List f12118f;

    public C0713vn(String str, int i4, long j2, String str2, Integer num, List list) {
        this.a = str;
        this.f12114b = i4;
        this.f12115c = j2;
        this.f12116d = str2;
        this.f12117e = num;
        this.f12118f = list == null ? Collections.emptyList() : CollectionUtils.unmodifiableListCopy(list);
    }
}
