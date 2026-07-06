package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ve extends AbstractC0778yd implements Ao {

    /* renamed from: d, reason: collision with root package name */
    public static final long f10697d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final int f10698e = -1;

    /* renamed from: r, reason: collision with root package name */
    public static final String f10711r = Application.s("淋");

    /* renamed from: f, reason: collision with root package name */
    public static final String f10699f = "";

    /* renamed from: g, reason: collision with root package name */
    public static final String f10700g = "";

    /* renamed from: h, reason: collision with root package name */
    public static final Xe f10701h = new Xe(Application.s("臨"), null);

    /* renamed from: i, reason: collision with root package name */
    public static final Xe f10702i = new Xe(Application.s("立"), null);

    /* renamed from: j, reason: collision with root package name */
    public static final Xe f10703j = new Xe(Application.s("笠"), null);

    /* renamed from: k, reason: collision with root package name */
    public static final Xe f10704k = new Xe(Application.s("粒"), null);

    /* renamed from: l, reason: collision with root package name */
    public static final Xe f10705l = new Xe(Application.s("狀"), null);

    /* renamed from: m, reason: collision with root package name */
    public static final Xe f10706m = new Xe(Application.s("炙"), null);

    /* renamed from: n, reason: collision with root package name */
    public static final Xe f10707n = new Xe(Application.s("識"), null);

    /* renamed from: o, reason: collision with root package name */
    public static final Xe f10708o = new Xe(Application.s("什"), null);

    /* renamed from: p, reason: collision with root package name */
    public static final Xe f10709p = new Xe(Application.s("茶"), null);

    /* renamed from: q, reason: collision with root package name */
    public static final Xe f10710q = new Xe(Application.s("刺"), null);

    /* renamed from: s, reason: collision with root package name */
    public static final Xe f10712s = new Xe(Application.s("切"), null);

    public Ve(Ia ia) {
        super(ia);
    }

    public final Ve a(int i4) {
        return (Ve) b(f10705l.f10788b, i4);
    }

    public final Ve a(long j2) {
        return (Ve) b(f10701h.f10788b, j2);
    }

    public final Ve a(C0366i0 c0366i0) {
        synchronized (this) {
            b(f10703j.f10788b, c0366i0.a);
            b(f10704k.f10788b, c0366i0.f11405b);
        }
        return this;
    }

    public final Ve a(List<String> list) {
        return (Ve) a(f10707n.f10788b, list);
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final String a() {
        return this.a.getString(f10708o.f10788b, null);
    }

    @Override // io.appmetrica.analytics.impl.Ao
    public final void a(String str) {
        b(f10708o.f10788b, str);
    }

    public final void a(Map<String, Long> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        b(f10710q.f10788b, jSONObject.toString());
    }

    public final boolean a(boolean z4) {
        return this.a.getBoolean(f10712s.f10788b, z4);
    }

    public final void b(Map<Integer, String> map) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey().toString(), entry.getValue());
            } catch (Throwable unused) {
            }
        }
        b(f10709p.f10788b, jSONObject.toString());
    }

    public final void b(boolean z4) {
        b(f10712s.f10788b, z4);
    }

    @Override // io.appmetrica.analytics.impl.We
    public final Set<String> c() {
        return this.a.a();
    }

    public final C0366i0 d() {
        C0366i0 c0366i0;
        synchronized (this) {
            c0366i0 = new C0366i0(this.a.getString(f10703j.f10788b, Application.s("度")), this.a.getLong(f10704k.f10788b, 0L));
        }
        return c0366i0;
    }

    public final Ve e(String str, String str2) {
        return (Ve) b(new Xe(Application.s("淋"), str).f10788b, str2);
    }

    public final String e() {
        return this.a.getString(f10706m.f10788b, "");
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0778yd
    public final String f(String str) {
        return new Xe(str, null).f10788b;
    }

    public final Map<String, Long> f() {
        HashMap hashMap = new HashMap();
        try {
            String string = this.a.getString(f10710q.f10788b, null);
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, Long.valueOf(jSONObject.getLong(next)));
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    public final List<String> g() {
        String str = f10707n.f10788b;
        List emptyList = Collections.emptyList();
        String[] strArr = emptyList == null ? null : (String[]) emptyList.toArray(new String[emptyList.size()]);
        String string = this.a.getString(str, null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                strArr = new String[jSONArray.length()];
                for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                    strArr[i4] = jSONArray.optString(i4);
                }
            } catch (Throwable unused) {
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    public final int h() {
        return this.a.getInt(f10705l.f10788b, -1);
    }

    public final String h(String str) {
        return this.a.getString(new Xe(Application.s("淋"), str).f10788b, "");
    }

    public final long i() {
        return this.a.getLong(f10701h.f10788b, 0L);
    }

    public final Ve i(String str) {
        return (Ve) b(f10706m.f10788b, str);
    }

    public final Ve j(String str) {
        return (Ve) b(f10702i.f10788b, str);
    }

    public final String j() {
        return this.a.getString(f10702i.f10788b, null);
    }

    public final Map<Integer, String> k() {
        HashMap hashMap = new HashMap();
        try {
            String string = this.a.getString(f10709p.f10788b, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(Integer.valueOf(Integer.parseInt(next)), jSONObject.getString(next));
                }
            }
        } catch (Throwable unused) {
        }
        return hashMap;
    }
}
