package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ue extends AbstractC0778yd {

    /* renamed from: d, reason: collision with root package name */
    public static final Xe f10645d = new Xe(Application.s("暈"), null);

    /* renamed from: e, reason: collision with root package name */
    public static final Xe f10646e = new Xe(Application.s("阮"), null);

    /* renamed from: f, reason: collision with root package name */
    public static final Xe f10647f = new Xe(Application.s("劉"), null);

    /* renamed from: g, reason: collision with root package name */
    public static final Xe f10648g = new Xe(Application.s("杻"), null);

    /* renamed from: h, reason: collision with root package name */
    public static final Xe f10649h = new Xe(Application.s("柳"), null);

    /* renamed from: i, reason: collision with root package name */
    public static final Xe f10650i = new Xe(Application.s("流"), null);

    /* renamed from: j, reason: collision with root package name */
    public static final Xe f10651j = new Xe(Application.s("溜"), null);

    /* renamed from: k, reason: collision with root package name */
    public static final Xe f10652k = new Xe(Application.s("琉"), null);

    /* renamed from: l, reason: collision with root package name */
    public static final Xe f10653l = new Xe(Application.s("留"), null);

    /* renamed from: m, reason: collision with root package name */
    public static final Xe f10654m = new Xe(Application.s("硫"), null);

    /* renamed from: n, reason: collision with root package name */
    public static final Xe f10655n = new Xe(Application.s("紐"), null);

    /* renamed from: o, reason: collision with root package name */
    public static final Xe f10656o = new Xe(Application.s("類"), null);

    /* renamed from: p, reason: collision with root package name */
    public static final Xe f10657p = new Xe(Application.s("六"), null);

    /* renamed from: q, reason: collision with root package name */
    public static final Xe f10658q = new Xe(Application.s("戮"), null);

    /* renamed from: r, reason: collision with root package name */
    public static final Xe f10659r = new Xe(Application.s("陸"), null);

    /* renamed from: s, reason: collision with root package name */
    public static final Xe f10660s = new Xe(Application.s("倫"), null);

    /* renamed from: t, reason: collision with root package name */
    public static final Xe f10661t = new Xe(Application.s("崙"), null);

    /* renamed from: u, reason: collision with root package name */
    public static final Xe f10662u = new Xe(Application.s("淪"), null);

    /* renamed from: v, reason: collision with root package name */
    public static final Xe f10663v = new Xe(Application.s("輪"), null);

    /* renamed from: w, reason: collision with root package name */
    public static final Xe f10664w = new Xe(Application.s("律"), null);

    /* renamed from: x, reason: collision with root package name */
    public static final Xe f10665x = new Xe(Application.s("慄"), null);

    public Ue(Ia ia) {
        super(ia);
    }

    public final long a(long j2) {
        return this.a.getLong(f10656o.f10788b, j2);
    }

    public final Ue a(W9 w9) {
        String str = f10664w.f10788b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(Application.s("栗"), w9.a).put(Application.s("率"), w9.f10764b.getValue()).putOpt(Application.s("隆"), w9.f10765c);
        } catch (Throwable unused) {
        }
        return (Ue) b(str, jSONObject.toString());
    }

    public final Ue a(IdentifiersResult identifiersResult) {
        return a(f10648g.f10788b, identifiersResult);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.impl.Ue a(java.lang.String r5, io.appmetrica.analytics.internal.IdentifiersResult r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L33
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L33
            r0.<init>()     // Catch: java.lang.Throwable -> L33
            java.lang.String r1 = "利"
            java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r6.id     // Catch: java.lang.Throwable -> L2e
            org.json.JSONObject r1 = r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = "率"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)     // Catch: java.lang.Throwable -> L2e
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = r6.status     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = r3.getValue()     // Catch: java.lang.Throwable -> L2e
            org.json.JSONObject r1 = r1.put(r2, r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = "隆"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r6 = r6.errorExplanation     // Catch: java.lang.Throwable -> L2e
            r1.put(r2, r6)     // Catch: java.lang.Throwable -> L2e
        L2e:
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L33
            goto L34
        L33:
            r6 = 0
        L34:
            if (r6 == 0) goto L39
            r4.b(r5, r6)
        L39:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Ue.a(java.lang.String, io.appmetrica.analytics.internal.IdentifiersResult):io.appmetrica.analytics.impl.Ue");
    }

    public final Ue a(List<String> list) {
        return (Ue) b(f10650i.f10788b, ko.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        b(f10665x.f10788b, appMetricaConfig.toJson());
    }

    public final void a(ScreenInfo screenInfo) {
        b(f10662u.f10788b, AbstractC0351hb.a(screenInfo));
    }

    public final boolean a(boolean z4) {
        return this.a.getBoolean(f10661t.f10788b, z4);
    }

    public final long b(long j2) {
        return this.a.getLong(f10651j.a, j2);
    }

    public final Ue b(IdentifiersResult identifiersResult) {
        return a(f10649h.f10788b, identifiersResult);
    }

    public final Ue b(boolean z4) {
        return (Ue) b(f10661t.f10788b, z4);
    }

    public final Ue c(long j2) {
        return (Ue) b(f10656o.f10788b, j2);
    }

    public final Ue c(IdentifiersResult identifiersResult) {
        return a(f10653l.f10788b, identifiersResult);
    }

    public final Ue d(long j2) {
        return (Ue) b(f10657p.f10788b, j2);
    }

    public final Ue d(IdentifiersResult identifiersResult) {
        return a(f10647f.f10788b, identifiersResult);
    }

    public final IdentifiersResult d() {
        return h(f10648g.f10788b);
    }

    public final Ue e(long j2) {
        return (Ue) b(f10651j.f10788b, j2);
    }

    public final Ue e(IdentifiersResult identifiersResult) {
        return a(f10646e.f10788b, identifiersResult);
    }

    public final IdentifiersResult e() {
        return h(f10649h.f10788b);
    }

    public final AppMetricaConfig.Builder f() {
        String string = this.a.getString(f10665x.f10788b, null);
        if (string == null) {
            return null;
        }
        return new H3().a(string);
    }

    public final Ue f(IdentifiersResult identifiersResult) {
        return a(f10658q.f10788b, identifiersResult);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0778yd
    public final String f(String str) {
        return new Xe(str, null).f10788b;
    }

    public final Ue g(IdentifiersResult identifiersResult) {
        return a(f10659r.f10788b, identifiersResult);
    }

    public final List<String> g() {
        String string = this.a.getString(f10650i.f10788b, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return AbstractC0351hb.b(string);
    }

    public final Ue h(IdentifiersResult identifiersResult) {
        return a(f10652k.f10788b, identifiersResult);
    }

    public final IdentifiersResult h() {
        return h(f10653l.f10788b);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.internal.IdentifiersResult h(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            io.appmetrica.analytics.impl.Ia r1 = r5.a     // Catch: java.lang.Throwable -> L36
            java.lang.String r6 = r1.getString(r6, r0)     // Catch: java.lang.Throwable -> L36
            if (r6 == 0) goto L36
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L36
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L36
            io.appmetrica.analytics.internal.IdentifiersResult r6 = new io.appmetrica.analytics.internal.IdentifiersResult     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = "利"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)     // Catch: java.lang.Throwable -> L36
            java.lang.String r2 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r1, r2)     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = "率"
            java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)     // Catch: java.lang.Throwable -> L36
            java.lang.String r3 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r1, r3)     // Catch: java.lang.Throwable -> L36
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r3 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.from(r3)     // Catch: java.lang.Throwable -> L36
            java.lang.String r4 = "隆"
            java.lang.String r4 = com.google.android.play.core.common.Application.s(r4)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils.optStringOrNull(r1, r4)     // Catch: java.lang.Throwable -> L36
            r6.<init>(r2, r3, r1)     // Catch: java.lang.Throwable -> L36
            goto L37
        L36:
            r6 = r0
        L37:
            if (r6 != 0) goto L46
            io.appmetrica.analytics.internal.IdentifiersResult r6 = new io.appmetrica.analytics.internal.IdentifiersResult
            io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus r1 = io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus.UNKNOWN
            java.lang.String r2 = "吏"
            java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
            r6.<init>(r0, r1, r2)
        L46:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Ue.h(java.lang.String):io.appmetrica.analytics.internal.IdentifiersResult");
    }

    public final Ue i(IdentifiersResult identifiersResult) {
        return a(f10645d.f10788b, identifiersResult);
    }

    public final IdentifiersResult i() {
        return h(f10647f.f10788b);
    }

    public final String i(String str) {
        return this.a.getString(f10654m.f10788b, str);
    }

    public final Ue j(IdentifiersResult identifiersResult) {
        return a(f10660s.f10788b, identifiersResult);
    }

    public final Ue j(String str) {
        return (Ue) b(f10654m.f10788b, str);
    }

    public final IdentifiersResult j() {
        return h(f10646e.f10788b);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0778yd
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final Ue g(String str) {
        return (Ue) d(new Xe(str, null).f10788b);
    }

    public final W9 k() {
        String string = this.a.getString(f10664w.f10788b, null);
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                return new W9(JsonUtils.optBooleanOrNull(jSONObject, Application.s("栗")), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, Application.s("率"))), JsonUtils.optStringOrNull(jSONObject, Application.s("隆")));
            }
        } catch (Throwable unused) {
        }
        return new W9(null, IdentifierStatus.UNKNOWN, null);
    }

    public final IdentifiersResult l() {
        return h(f10658q.f10788b);
    }

    public final IdentifiersResult m() {
        return h(f10659r.f10788b);
    }

    public final long n() {
        return this.a.getLong(f10657p.f10788b, 0L);
    }

    public final IdentifiersResult o() {
        return h(f10652k.f10788b);
    }

    public final ScreenInfo p() {
        return AbstractC0351hb.e(this.a.getString(f10662u.f10788b, null));
    }

    public final IdentifiersResult q() {
        return h(f10645d.f10788b);
    }

    public final IdentifiersResult r() {
        return h(f10660s.f10788b);
    }

    public final boolean s() {
        return this.a.getBoolean(f10655n.f10788b, false);
    }

    public final boolean t() {
        return this.a.getBoolean(f10663v.f10788b, false);
    }

    public final Ue u() {
        return (Ue) b(f10655n.f10788b, true);
    }

    public final void v() {
        b(f10663v.f10788b, true);
    }
}
