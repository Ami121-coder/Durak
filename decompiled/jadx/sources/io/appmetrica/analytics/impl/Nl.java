package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public final class Nl implements Ol {

    /* renamed from: k, reason: collision with root package name */
    public static final Map f10413k = Collections.unmodifiableMap(new Kl());
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final C0708vi f10414b;

    /* renamed from: c, reason: collision with root package name */
    public final Vl f10415c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f10416d;

    /* renamed from: e, reason: collision with root package name */
    public PublicLogger f10417e;

    /* renamed from: f, reason: collision with root package name */
    public final Ll f10418f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f10419g;

    /* renamed from: h, reason: collision with root package name */
    public final WeakHashMap f10420h;

    /* renamed from: i, reason: collision with root package name */
    public HashMap f10421i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10422j;

    public Nl(Context context, C0708vi c0708vi, Ue ue, Handler handler) {
        this(c0708vi, new Vl(context, ue), handler);
    }

    public Nl(C0708vi c0708vi, Vl vl, Handler handler) {
        this.a = Arrays.asList(Application.s("\uf8c6"), Application.s("\uf8c7"), Application.s("\uf8c8"), Application.s("\uf8c9"), Application.s("\uf8c4"), Application.s("\uf8c5"));
        this.f10419g = new Object();
        this.f10420h = new WeakHashMap();
        this.f10422j = false;
        this.f10414b = c0708vi;
        this.f10415c = vl;
        this.f10416d = handler;
        this.f10418f = new Ll(this);
    }

    public final AdvIdentifiersResult a() {
        Vl vl = this.f10415c;
        P p4 = vl.f10731j;
        IdentifiersResult identifiersResult = (IdentifiersResult) vl.f10723b.get(Application.s("\uf8ca"));
        IdentifiersResult identifiersResult2 = (IdentifiersResult) vl.f10723b.get(Application.s("\uf8cb"));
        IdentifiersResult identifiersResult3 = (IdentifiersResult) vl.f10723b.get(Application.s("\uf8cc"));
        p4.getClass();
        return new AdvIdentifiersResult(P.a(identifiersResult), P.a(identifiersResult2), P.a(identifiersResult3));
    }

    public final StartupParamsCallback.Result a(List list) {
        HashMap hashMap = new HashMap();
        Vl vl = this.f10415c;
        synchronized (vl) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    IdentifiersResult identifiersResult = (IdentifiersResult) vl.f10723b.get(str);
                    if (identifiersResult != null) {
                        hashMap.put(str, vl.f10724c.a(identifiersResult));
                    }
                }
                vl.f10733l.a(list, hashMap);
                vl.f10734m.a(list, hashMap);
            } catch (Throwable th) {
                throw th;
            }
        }
        return new StartupParamsCallback.Result(hashMap);
    }

    public final void a(Bundle bundle) {
        b(bundle, null);
    }

    public final void a(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        Il il;
        if (this.f10420h.containsKey(startupParamsCallback)) {
            List list = (List) this.f10420h.get(startupParamsCallback);
            if (this.f10415c.a((Collection) list)) {
                startupParamsCallback.onReceive(a(list));
            } else {
                StartupParamsCallback.Reason reason = null;
                if (bundle.containsKey(Application.s("\uf8cd"))) {
                    int i4 = bundle.getInt(Application.s("\uf8cd"));
                    il = Il.f10199b;
                    if (i4 == 1) {
                        il = Il.f10200c;
                    } else if (i4 == 2) {
                        il = Il.f10201d;
                    }
                } else {
                    il = null;
                }
                if (il == null) {
                    if (this.f10415c.a()) {
                        il = Il.f10199b;
                    } else {
                        PublicLogger publicLogger = this.f10417e;
                        if (publicLogger != null) {
                            publicLogger.warning(Application.s("\uf8ce"), this.f10421i);
                        }
                        reason = new StartupParamsCallback.Reason(Application.s("\uf8cf"));
                    }
                }
                if (reason == null) {
                    reason = (StartupParamsCallback.Reason) CollectionUtils.getOrDefault(f10413k, il, StartupParamsCallback.Reason.UNKNOWN);
                }
                startupParamsCallback.onRequestError(reason, a(list));
            }
            this.f10420h.remove(startupParamsCallback);
            if (this.f10420h.isEmpty()) {
                C0541p0 c0541p0 = this.f10414b.f12086d;
                synchronized (c0541p0.f11803f) {
                    c0541p0.f11800c = false;
                    c0541p0.c();
                }
            }
        }
    }

    public final void a(StartupParamsCallback startupParamsCallback, List list) {
        if (this.f10420h.isEmpty()) {
            C0541p0 c0541p0 = this.f10414b.f12086d;
            synchronized (c0541p0.f11803f) {
                c0541p0.f11800c = true;
                c0541p0.b();
            }
        }
        this.f10420h.put(startupParamsCallback, list);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list, Map<String, String> map) {
        synchronized (this.f10419g) {
            try {
                Vl vl = this.f10415c;
                vl.getClass();
                if (!ko.a((Map) map) && !ko.a(map, vl.f10726e)) {
                    vl.f10726e = new HashMap(map);
                    vl.f10728g = true;
                    vl.c();
                }
                a(startupParamsCallback, list);
                if (this.f10415c.a((List) list)) {
                    a(list, new Ml(this, startupParamsCallback), map, true);
                } else {
                    a(new Bundle(), startupParamsCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(PublicLogger publicLogger) {
        this.f10417e = publicLogger;
    }

    public final void a(String str) {
        synchronized (this.f10419g) {
            this.f10414b.a(str);
        }
    }

    public final void a(List list, B6 b6, Map map, boolean z4) {
        C6 c6 = new C6(this.f10416d, b6);
        C0708vi c0708vi = this.f10414b;
        c0708vi.getClass();
        Bundle bundle = new Bundle();
        bundle.putParcelable(Application.s("\uf8d0"), new Ya(c6, list, map, z4));
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        PublicLogger anonymousInstance = PublicLogger.getAnonymousInstance();
        Set set = AbstractC0749x9.a;
        N3 n32 = new N3("", "", 1536, 0, anonymousInstance);
        n32.f10500m = bundle;
        G4 g4 = c0708vi.a;
        c0708vi.a(C0708vi.a(n32, g4), g4, 1, (Map) null);
    }

    public final void a(Map<String, String> map) {
        if (ko.a((Map) map)) {
            return;
        }
        synchronized (this.f10419g) {
            try {
                HashMap b2 = Em.b(map);
                this.f10421i = b2;
                this.f10414b.a(b2);
                Vl vl = this.f10415c;
                vl.getClass();
                if (!ko.a((Map) b2) && !ko.a(b2, vl.f10726e)) {
                    vl.f10726e = new HashMap(b2);
                    vl.f10728g = true;
                    vl.c();
                }
            } finally {
            }
        }
    }

    public final Map<String, String> b() {
        IdentifiersResult identifiersResult = (IdentifiersResult) this.f10415c.f10723b.get(Application.s("\uf8c5"));
        String str = identifiersResult == null ? null : identifiersResult.id;
        return !TextUtils.isEmpty(str) ? AbstractC0351hb.a(str) : this.f10421i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0104 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:4:0x009b, B:6:0x00ad, B:9:0x00c1, B:11:0x0104, B:12:0x010f, B:14:0x0115, B:15:0x0120, B:17:0x0135, B:19:0x0140, B:20:0x0150, B:26:0x013a, B:27:0x00be), top: B:3:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0115 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:4:0x009b, B:6:0x00ad, B:9:0x00c1, B:11:0x0104, B:12:0x010f, B:14:0x0115, B:15:0x0120, B:17:0x0135, B:19:0x0140, B:20:0x0150, B:26:0x013a, B:27:0x00be), top: B:3:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0135 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:4:0x009b, B:6:0x00ad, B:9:0x00c1, B:11:0x0104, B:12:0x010f, B:14:0x0115, B:15:0x0120, B:17:0x0135, B:19:0x0140, B:20:0x0150, B:26:0x013a, B:27:0x00be), top: B:3:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0140 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:4:0x009b, B:6:0x00ad, B:9:0x00c1, B:11:0x0104, B:12:0x010f, B:14:0x0115, B:15:0x0120, B:17:0x0135, B:19:0x0140, B:20:0x0150, B:26:0x013a, B:27:0x00be), top: B:3:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013a A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:4:0x009b, B:6:0x00ad, B:9:0x00c1, B:11:0x0104, B:12:0x010f, B:14:0x0115, B:15:0x0120, B:17:0x0135, B:19:0x0140, B:20:0x0150, B:26:0x013a, B:27:0x00be), top: B:3:0x009b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.Nl.b(android.os.Bundle):void");
    }

    public final void b(Bundle bundle, StartupParamsCallback startupParamsCallback) {
        synchronized (this.f10419g) {
            try {
                b(bundle);
                h();
                if (startupParamsCallback != null) {
                    a(bundle, startupParamsCallback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str) {
        synchronized (this.f10419g) {
            this.f10414b.b(str);
        }
    }

    public final void b(List<String> list) {
        synchronized (this.f10419g) {
            try {
                List list2 = this.f10415c.f10725d;
                if (ko.a((Collection) list)) {
                    if (!ko.a((Collection) list2)) {
                        Vl vl = this.f10415c;
                        vl.f10725d = null;
                        vl.f10730i.a((List<String>) null);
                        this.f10414b.a((List) null);
                    }
                } else if (ko.a(list, list2)) {
                    this.f10414b.a(list2);
                } else {
                    Vl vl2 = this.f10415c;
                    vl2.f10725d = list;
                    vl2.f10730i.a(list);
                    this.f10414b.a(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final B6 c() {
        return this.f10418f;
    }

    public final String d() {
        Vl vl = this.f10415c;
        IdentifiersResult identifiersResult = (IdentifiersResult) vl.f10723b.get(Application.s("\uf8c7"));
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final Y9 e() {
        W9 w9;
        Vl vl = this.f10415c;
        T9 t9 = vl.f10735n;
        U9 u9 = vl.f10734m;
        synchronized (u9) {
            w9 = u9.f10644b;
        }
        t9.getClass();
        Boolean bool = w9.a;
        return new Y9();
    }

    public final long f() {
        return this.f10415c.f10727f;
    }

    public final String g() {
        Vl vl = this.f10415c;
        IdentifiersResult identifiersResult = (IdentifiersResult) vl.f10723b.get(Application.s("\uf8c6"));
        if (identifiersResult == null) {
            return null;
        }
        return identifiersResult.id;
    }

    public final void h() {
        WeakHashMap weakHashMap = new WeakHashMap();
        for (Map.Entry entry : this.f10420h.entrySet()) {
            List list = (List) entry.getValue();
            if (this.f10415c.a((Collection) list)) {
                weakHashMap.put((StartupParamsCallback) entry.getKey(), list);
            }
        }
        Iterator it = weakHashMap.entrySet().iterator();
        while (it.hasNext()) {
            StartupParamsCallback startupParamsCallback = (StartupParamsCallback) ((Map.Entry) it.next()).getKey();
            if (startupParamsCallback != null) {
                a(new Bundle(), startupParamsCallback);
            }
        }
        weakHashMap.clear();
    }

    public final void i() {
        synchronized (this.f10419g) {
            try {
                if (this.f10422j) {
                    if (this.f10415c.b()) {
                    }
                }
                this.f10422j = true;
                a(this.a, this.f10418f, this.f10421i, false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
