package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ed, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0275ed implements Sj {
    public final InterfaceC0661tl a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11191b;

    /* renamed from: c, reason: collision with root package name */
    public final SystemTimeProvider f11192c;

    /* renamed from: d, reason: collision with root package name */
    public final List f11193d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11194e;

    /* renamed from: f, reason: collision with root package name */
    public final long f11195f;

    public C0275ed(InterfaceC0661tl interfaceC0661tl, String str, SystemTimeProvider systemTimeProvider, List<C0198bd> list) {
        this.a = interfaceC0661tl;
        this.f11191b = str;
        this.f11192c = systemTimeProvider;
        this.f11193d = list;
        this.f11194e = str.toUpperCase(Locale.ROOT) + Application.s("ﭫ");
        this.f11195f = TimeUnit.DAYS.toMillis(1L);
    }

    public /* synthetic */ C0275ed(InterfaceC0661tl interfaceC0661tl, String str, SystemTimeProvider systemTimeProvider, List list, int i4, kotlin.jvm.internal.i iVar) {
        this(interfaceC0661tl, str, (i4 & 4) != 0 ? new SystemTimeProvider() : systemTimeProvider, list);
    }

    public final Rj a() {
        C0653td c0653td;
        C0198bd c0198bd;
        if (this.f11193d.isEmpty()) {
            return null;
        }
        List y02 = a7.r.y0(this.f11193d, new C0250dd());
        String c2 = ((AbstractC0778yd) this.a).c(this.f11194e, (String) null);
        if (c2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(c2);
                JSONArray jSONArray = jSONObject.getJSONArray(Application.s("ﭬ"));
                r7.h p4 = r7.i.p(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(a7.r.u(p4, 10));
                a7.h0 it = p4.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(it.a());
                    try {
                        c0198bd = new C0198bd(jSONObject2.getString(Application.s("ﭭ")), jSONObject2.getBoolean(Application.s("ﭮ")));
                    } catch (Throwable unused) {
                        c0198bd = new C0198bd("", false);
                    }
                    arrayList.add(c0198bd);
                }
                c0653td = new C0653td(arrayList, jSONObject.getLong(Application.s("ﭯ")));
            } catch (Throwable unused2) {
                c0653td = new C0653td(a7.r.j(), 0L);
            }
        } else {
            c0653td = null;
        }
        long currentTimeMillis = this.f11192c.currentTimeMillis();
        if (c0653td != null && currentTimeMillis - c0653td.f11987b <= this.f11195f && kotlin.jvm.internal.p.e(y02, c0653td.a)) {
            return null;
        }
        C0653td c0653td2 = new C0653td(y02, currentTimeMillis);
        InterfaceC0661tl interfaceC0661tl = this.a;
        AbstractC0778yd abstractC0778yd = (AbstractC0778yd) interfaceC0661tl;
        return new Rj(this.f11191b + Application.s("ﭰ"), c0653td2.a());
    }
}
