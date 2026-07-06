package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Yl extends BaseRequestConfig.BaseRequestArguments {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10875b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, String> f10876c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10877d;

    /* renamed from: e, reason: collision with root package name */
    public final List<String> f10878e;

    public Yl() {
        this(null, null, null, false, null);
    }

    public Yl(I3 i32) {
        this(i32.a().c(), i32.a().d(), i32.a().a(), i32.a().h(), i32.a().b());
    }

    public Yl(String str, String str2, Map<String, String> map, boolean z4, List<String> list) {
        this.a = str;
        this.f10875b = str2;
        this.f10876c = map;
        this.f10877d = z4;
        this.f10878e = list;
    }

    public final boolean a(Yl yl) {
        return false;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Yl mergeFrom(Yl yl) {
        return new Yl((String) WrapUtils.getOrDefaultNullable(this.a, yl.a), (String) WrapUtils.getOrDefaultNullable(this.f10875b, yl.f10875b), (Map) WrapUtils.getOrDefaultNullable(this.f10876c, yl.f10876c), this.f10877d || yl.f10877d, yl.f10877d ? yl.f10878e : this.f10878e);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ArgumentsMerger
    public final boolean compareWithOtherArguments(Object obj) {
        return false;
    }

    public final String toString() {
        return Application.s("調") + this.a + Application.s("諸") + this.f10875b + Application.s("請") + this.f10876c + Application.s("謁") + this.f10877d + Application.s("諾") + this.f10878e + '}';
    }
}
