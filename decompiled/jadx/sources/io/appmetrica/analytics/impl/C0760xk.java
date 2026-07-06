package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.common.TableDescription;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.xk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0760xk {
    public final C0192b7 a;

    /* renamed from: b, reason: collision with root package name */
    public Z6 f12175b;

    /* renamed from: c, reason: collision with root package name */
    public T2 f12176c;

    /* renamed from: d, reason: collision with root package name */
    public U2 f12177d;

    /* renamed from: e, reason: collision with root package name */
    public C0651tb f12178e;

    /* renamed from: f, reason: collision with root package name */
    public C0676ub f12179f;

    /* renamed from: g, reason: collision with root package name */
    public C0613rn f12180g;

    /* renamed from: h, reason: collision with root package name */
    public C0638sn f12181h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f12182i = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f12183j = new LinkedHashMap();

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f12184k = new LinkedHashMap();

    public C0760xk(File file) {
        this.a = new C0192b7(file);
    }

    public final IBinaryDataHelper a(Context context) {
        T2 t22 = this.f12176c;
        if (t22 != null) {
            return t22;
        }
        T2 t23 = new T2(new C0562pl(f(context)), Application.s("\ufdd2"));
        this.f12176c = t23;
        return t23;
    }

    public final synchronized IBinaryDataHelper a(Context context, R4 r4) {
        Object obj;
        try {
            String str = new I4(r4).a;
            LinkedHashMap linkedHashMap = this.f12184k;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new T2(new C0562pl(c(context, r4)), Application.s("\ufdd2"));
                linkedHashMap.put(str, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (IBinaryDataHelper) obj;
    }

    public final synchronized IBinaryDataHelper b(Context context) {
        U2 u2;
        u2 = this.f12177d;
        if (u2 == null) {
            u2 = new U2(a(context));
            this.f12177d = u2;
        }
        return u2;
    }

    public final synchronized Ia b(Context context, R4 r4) {
        Object obj;
        try {
            String str = new I4(r4).a;
            LinkedHashMap linkedHashMap = this.f12183j;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new C0651tb(new C0562pl(c(context, r4)));
                linkedHashMap.put(str, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Ia) obj;
    }

    public final synchronized IBinaryDataHelper c(Context context) {
        return a(context);
    }

    public final synchronized Z6 c(Context context, R4 r4) {
        Object obj;
        try {
            String str = new I4(r4).a;
            LinkedHashMap linkedHashMap = this.f12182i;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                C0192b7 c0192b7 = this.a;
                String a = new C0166a7(c0192b7.a, c0192b7.f10974b, false).a(context, new I4(r4));
                N6 n6 = AbstractC0745x5.f12156c;
                n6.getClass();
                String s4 = Application.s("\ufdd3");
                String str2 = r4.f10529b;
                if (str2 == null) {
                    str2 = Application.s("\ufdd4");
                }
                String format = String.format(s4, str2);
                C0337gn c0337gn = n6.f10394c;
                X6 x6 = n6.a;
                P6 p6 = x6.a;
                Q6 q6 = x6.f10782b;
                C0576qa c0576qa = new C0576qa(false);
                c0576qa.a(112, new L4());
                C0414jn c0414jn = new C0414jn(format, n6.f10393b.a);
                c0337gn.getClass();
                obj = new Z6(context, a, new C0363hn(p6, q6, c0576qa, c0414jn), PublicLogger.getAnonymousInstance());
                linkedHashMap.put(str, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Z6) obj;
    }

    public final synchronized Ia d(Context context) {
        C0676ub c0676ub;
        try {
            c0676ub = this.f12179f;
            if (c0676ub == null) {
                C0651tb c0651tb = this.f12178e;
                if (c0651tb == null) {
                    c0651tb = new C0651tb(new C0562pl(f(context)));
                    this.f12178e = c0651tb;
                }
                c0676ub = new C0676ub(c0651tb);
                this.f12179f = c0676ub;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0676ub;
    }

    public final synchronized Ia e(Context context) {
        C0651tb c0651tb;
        c0651tb = this.f12178e;
        if (c0651tb == null) {
            c0651tb = new C0651tb(new C0562pl(f(context)));
            this.f12178e = c0651tb;
        }
        return c0651tb;
    }

    public final synchronized Z6 f(Context context) {
        Z6 z6;
        try {
            z6 = this.f12175b;
            if (z6 == null) {
                C0192b7 c0192b7 = this.a;
                String a = new C0166a7(c0192b7.a, c0192b7.f10974b, true).a(context, new C0282ek());
                N6 n6 = AbstractC0745x5.f12156c;
                n6.getClass();
                HashMap hashMap = new HashMap();
                hashMap.put(Application.s("\ufdd5"), InterfaceC0670u5.a);
                hashMap.put(Application.s("\ufdd2"), AbstractC0620s5.a);
                hashMap.put(Application.s("\ufdd6"), AbstractC0688un.a);
                Iterator<ModuleServicesDatabase> it = C0526oa.I.p().b().iterator();
                while (it.hasNext()) {
                    for (TableDescription tableDescription : it.next().getTables()) {
                        hashMap.put(tableDescription.getTableName(), tableDescription.getColumnNames());
                    }
                }
                C0337gn c0337gn = n6.f10394c;
                X6 x6 = n6.a;
                V6 v6 = x6.f10785e;
                W6 w6 = x6.f10786f;
                C0576qa c0576qa = new C0576qa(false);
                c0576qa.a(114, new C0308fk());
                Iterator<ModuleServicesDatabase> it2 = C0526oa.I.p().b().iterator();
                while (it2.hasNext()) {
                    Iterator<TableDescription> it3 = it2.next().getTables().iterator();
                    while (it3.hasNext()) {
                        for (Map.Entry<Integer, DatabaseScript> entry : it3.next().getDatabaseProviderUpgradeScript().entrySet()) {
                            c0576qa.a(entry.getKey(), entry.getValue());
                        }
                    }
                }
                C0414jn c0414jn = new C0414jn(Application.s("\ufdd7"), hashMap);
                c0337gn.getClass();
                z6 = new Z6(context, a, new C0363hn(v6, w6, c0576qa, c0414jn), PublicLogger.getAnonymousInstance());
                this.f12175b = z6;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z6;
    }
}
