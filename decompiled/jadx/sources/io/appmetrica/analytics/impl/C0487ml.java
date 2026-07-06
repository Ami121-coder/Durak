package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.ml, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0487ml implements InterfaceC0589qn {

    /* renamed from: d, reason: collision with root package name */
    public static final long f11676d = TimeUnit.SECONDS.toMillis(20);
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final PermissionExtractor f11677b;

    /* renamed from: c, reason: collision with root package name */
    public final CachedDataProvider.CachedData f11678c;

    public C0487ml(Context context) {
        long j2 = f11676d;
        this.f11678c = new CachedDataProvider.CachedData(j2, j2, Application.s("ﲈ"));
        this.a = context;
        this.f11677b = C0526oa.k().j();
    }

    public final C0361hl b() {
        Context context = this.a;
        C0386il c0386il = new C0386il();
        String s4 = Application.s("ﲉ");
        String s5 = Application.s("ﲊ");
        String s6 = Application.s("ﲋ");
        Integer num = (Integer) SystemServiceUtils.accessSystemServiceByNameSafely(context, s4, s5, s6, c0386il);
        Integer num2 = (Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, s4, Application.s("ﲌ"), s6, new C0412jl());
        Context context2 = this.a;
        Boolean bool = Boolean.FALSE;
        C0462ll c0462ll = new C0462ll(this);
        return new C0361hl(num, num2, ((Boolean) SystemServiceUtils.accessSystemServiceByNameSafelyOrDefault(context2, Application.s("ﲉ"), Application.s("ﲍ"), Application.s("ﲋ"), bool, c0462ll)).booleanValue(), (String) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, s4, Application.s("ﲎ"), s6, new C0437kl()));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0589qn
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized List<C0361hl> a() {
        List<C0361hl> list;
        try {
            List<C0361hl> list2 = (List) this.f11678c.getData();
            if (list2 != null) {
                boolean isEmpty = list2.isEmpty();
                list = list2;
                if (isEmpty) {
                    list = list2;
                    if (this.f11678c.shouldUpdateData()) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (C0526oa.I.f11780u.b().f11223n.f11643d) {
                if (AndroidUtils.isApiAchieved(23)) {
                    if (this.f11677b.hasPermission(this.a, Application.s("ﲏ"))) {
                        arrayList.addAll(C0512nl.a(this.a));
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add(b());
                    }
                } else {
                    arrayList.add(b());
                }
            }
            this.f11678c.setData(arrayList);
            list = arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return list;
    }
}
