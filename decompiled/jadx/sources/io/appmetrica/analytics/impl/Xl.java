package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Xl {
    public final C0775ya a;

    /* renamed from: b, reason: collision with root package name */
    public final X9 f10795b;

    /* renamed from: c, reason: collision with root package name */
    public final Ei f10796c;

    /* renamed from: d, reason: collision with root package name */
    public final C0804ze f10797d;

    /* renamed from: e, reason: collision with root package name */
    public final Gm f10798e;

    /* renamed from: f, reason: collision with root package name */
    public final C0343h3 f10799f;

    /* renamed from: g, reason: collision with root package name */
    public final C0543p2 f10800g;

    /* renamed from: h, reason: collision with root package name */
    public final C0377ib f10801h;

    /* renamed from: i, reason: collision with root package name */
    public final Dm f10802i;

    /* renamed from: j, reason: collision with root package name */
    public final C0603rd f10803j;

    /* renamed from: k, reason: collision with root package name */
    public final E9 f10804k;

    public Xl() {
        this(new C0377ib(), new C0775ya(), new X9(), new Ei(), new C0804ze(), new Gm(), new C0343h3(), new C0543p2(), new Dm(), new C0603rd(), new E9());
    }

    public Xl(C0377ib c0377ib, C0775ya c0775ya, X9 x9, Ei ei, C0804ze c0804ze, Gm gm, C0343h3 c0343h3, C0543p2 c0543p2, Dm dm, C0603rd c0603rd, E9 e9) {
        this.a = c0775ya;
        this.f10795b = x9;
        this.f10796c = ei;
        this.f10797d = c0804ze;
        this.f10798e = gm;
        this.f10799f = c0343h3;
        this.f10800g = c0543p2;
        this.f10801h = c0377ib;
        this.f10802i = dm;
        this.f10803j = c0603rd;
        this.f10804k = e9;
    }

    public final void a(C0233cm c0233cm, C0325gb c0325gb) {
        long j2;
        long j4;
        String str;
        ArrayList a;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        String s4 = Application.s("者");
        String s5 = Application.s("臭");
        JSONObject optJSONObject4 = c0325gb.optJSONObject(Application.s("艹"));
        String s6 = Application.s("艹");
        if (optJSONObject4 != null && (optJSONObject2 = optJSONObject4.optJSONObject(s6)) != null && (optJSONObject3 = optJSONObject2.optJSONObject(Application.s("著"))) != null) {
            c0233cm.f11080g = optJSONObject3.optString(Application.s("褐"), null);
        }
        String s7 = Application.s("視");
        Object jSONObject = new JSONObject();
        try {
            jSONObject = c0325gb.get(s7);
        } catch (Throwable unused) {
        }
        JSONObject optJSONObject5 = ((JSONObject) jSONObject).optJSONObject(Application.s("謁"));
        String s8 = Application.s("謹");
        if (optJSONObject5 != null) {
            HashMap hashMap = new HashMap();
            Iterator<String> keys = optJSONObject5.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject6 = optJSONObject5.optJSONObject(next);
                if (optJSONObject6 != null && optJSONObject6.has(s8)) {
                    hashMap.put(next, optJSONObject6.getString(s8));
                }
            }
            c0233cm.f11083j = Em.a((Map) hashMap);
        }
        JSONObject optJSONObject7 = c0325gb.optJSONObject(Application.s("賓"));
        String str2 = "";
        c0233cm.f11086m = (optJSONObject7 == null || (optJSONObject = optJSONObject7.optJSONObject(Application.s("贈"))) == null || !optJSONObject.optBoolean(Application.s("辶"), false)) ? "" : optJSONObject.optString(s8, "");
        JSONObject optJSONObject8 = c0325gb.optJSONObject(Application.s("逸"));
        if (optJSONObject8 != null) {
            try {
                c0233cm.f11085l = Long.valueOf(optJSONObject8.getLong(Application.s("難")));
            } catch (Throwable unused2) {
            }
        }
        C0687um c0687um = new C0687um();
        JSONObject optJSONObject9 = c0325gb.optJSONObject(Application.s("響"));
        if (optJSONObject9 != null) {
            c0687um.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject9, Application.s("頻"), c0687um.a);
        }
        this.f10798e.getClass();
        c0233cm.f11089p = new Fm(c0687um.a);
        this.f10795b.getClass();
        C0588qm c0588qm = new C0588qm();
        try {
            String s9 = Application.s("恵");
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = c0325gb.get(s9);
            } catch (Throwable unused3) {
            }
            JSONObject optJSONObject10 = ((JSONObject) jSONObject2).optJSONObject(s6);
            if (optJSONObject10 != null) {
                C0420k4 c0420k4 = new C0420k4();
                c0420k4.a = X9.a(optJSONObject10, s5, c0588qm.a);
                c0420k4.f11540b = X9.a(optJSONObject10, Application.s("𤋮"), c0588qm.f11893b);
                c0420k4.f11541c = X9.a(optJSONObject10, Application.s("舘"), c0588qm.f11894c);
                c0420k4.f11542d = X9.a(optJSONObject10, Application.s("\ufa6e"), c0588qm.f11895d);
                c0420k4.f11543e = X9.a(optJSONObject10, Application.s("\ufa6f"), c0588qm.f11896e);
                String s10 = Application.s("並");
                c0420k4.f11544f = optJSONObject10.has(s10) ? Boolean.valueOf(optJSONObject10.getJSONObject(s10).getBoolean(Application.s("况"))) : null;
                c0233cm.f11075b = new C0470m4(c0420k4);
            }
        } catch (Throwable unused4) {
        }
        this.a.getClass();
        try {
            String s11 = Application.s("全");
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = c0325gb.get(s11);
            } catch (Throwable unused5) {
            }
            JSONObject optJSONObject11 = ((JSONObject) jSONObject3).optJSONObject(s6);
            if (optJSONObject11 != null) {
                try {
                    str = optJSONObject11.getJSONObject(Application.s("侀")).getJSONArray(s4).getString(0);
                } catch (Throwable unused6) {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    c0233cm.f11077d = str;
                }
                ArrayList a3 = C0775ya.a(optJSONObject11, Application.s("充"));
                if (!ko.a((Collection) a3)) {
                    c0233cm.f11078e = a3;
                }
                try {
                    str2 = optJSONObject11.getJSONObject(Application.s("冀")).getJSONArray(s4).getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(str2)) {
                    c0233cm.f11079f = str2;
                }
                ArrayList a5 = C0775ya.a(optJSONObject11, Application.s("勇"));
                if (!ko.a((Collection) a5)) {
                    c0233cm.f11076c = a5;
                }
                ArrayList a6 = C0775ya.a(optJSONObject11, Application.s("勺"));
                if (!ko.a((Collection) a6)) {
                    c0233cm.f11087n = a6;
                }
                HashMap hashMap2 = new HashMap();
                Iterator<String> keys2 = optJSONObject11.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    if (!C0775ya.a.contains(next2) && (a = C0775ya.a(optJSONObject11, next2)) != null) {
                        hashMap2.put(next2, a);
                    }
                }
                c0233cm.f11088o = hashMap2;
            }
        } catch (Throwable unused8) {
        }
        this.f10796c.getClass();
        C0712vm c0712vm = new C0712vm();
        JSONObject optJSONObject12 = c0325gb.optJSONObject(Application.s("喝"));
        int i4 = c0712vm.f12110w;
        int i5 = c0712vm.f12111x;
        if (optJSONObject12 != null) {
            i4 = optJSONObject12.optInt(Application.s("啕"), i4);
            i5 = optJSONObject12.optInt(Application.s("喙"), c0712vm.f12111x);
        }
        c0233cm.f11090q = new RetryPolicyConfig(i4, i5);
        this.f10797d.getClass();
        if (c0233cm.f11075b.a) {
            JSONObject optJSONObject13 = c0325gb.optJSONObject(s5);
            C0637sm c0637sm = new C0637sm();
            if (optJSONObject13 != null) {
                j2 = optJSONObject13.optLong(Application.s("嗢"), c0637sm.a);
                j4 = optJSONObject13.optLong(Application.s("塚"), c0637sm.f11953b);
            } else {
                j2 = c0637sm.a;
                j4 = c0637sm.f11953b;
            }
            c0233cm.f11084k = new C0754xe(j2, j4);
        }
        C0343h3 c0343h3 = this.f10799f;
        c0343h3.getClass();
        C0513nm c0513nm = new C0513nm();
        JSONObject optJSONObject14 = c0325gb.optJSONObject(Application.s("墳"));
        if (optJSONObject14 != null) {
            c0513nm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject14, Application.s("奄"), c0513nm.a);
        }
        c0343h3.a.getClass();
        c0233cm.f11091r = new C0265e3(c0513nm.a);
        this.f10800g.getClass();
        C0543p2.a(c0233cm, c0325gb);
        Dm dm = this.f10802i;
        dm.getClass();
        JSONObject optJSONObject15 = c0325gb.optJSONObject(Application.s("奔"));
        C0662tm c0662tm = new C0662tm();
        Integer a7 = AbstractC0351hb.a(optJSONObject15, Application.s("婢"), null);
        if (a7 != null) {
            c0662tm.a = a7.intValue();
        }
        dm.a.getClass();
        c0233cm.f11093t = new Bm(c0662tm.a);
        Map<String, Yc> c2 = this.f10803j.a.c();
        C0579qd c0579qd = new C0579qd(c0325gb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Yc> entry : c2.entrySet()) {
            Object invoke = c0579qd.invoke(entry);
            if (invoke != null) {
                linkedHashMap.put(entry.getKey(), invoke);
            }
        }
        c0233cm.f11094u = linkedHashMap;
        D9 d9 = this.f10804k.a;
        C0563pm c0563pm = new C0563pm();
        JSONObject optJSONObject16 = c0325gb.optJSONObject(Application.s("嬨"));
        if (optJSONObject16 != null) {
            c0563pm.a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(optJSONObject16, Application.s("廒"), c0563pm.a);
        }
        d9.getClass();
        c0233cm.f11095v = new C9(c0563pm.a);
    }
}
