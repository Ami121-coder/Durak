package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ModulesFacade;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class F0 {
    public final Cb a = new Cb(C0215c4.l().d());

    /* renamed from: b, reason: collision with root package name */
    public final Db f10107b = new Db();

    /* renamed from: c, reason: collision with root package name */
    public final Fb f10108c = new Fb();

    public static final void a(F0 f02, String str, String str2, String str3) {
        List list;
        Context a;
        Fb fb = f02.f10108c;
        fb.getClass();
        String s4 = Application.s("\uf744");
        if (str == null) {
            str = Application.s("\uf745");
        }
        Pair a3 = z6.g.a(s4, str);
        String s5 = Application.s("\uf746");
        if (str2 == null) {
            str2 = Application.s("\uf745");
        }
        Pair a5 = z6.g.a(s5, str2);
        String s6 = Application.s("\uf747");
        if (str3 == null) {
            str3 = Application.s("\uf745");
        }
        Map<String, Object> o2 = kotlin.collections.c.o(new Pair[]{a3, a5, z6.g.a(s6, str3)});
        ModuleEvent.Builder withName = ModuleEvent.newBuilder(4).withName(Application.s("\uf748"));
        synchronized (fb) {
            try {
                if (fb.a == null && (a = C0215c4.l().f11006g.a()) != null) {
                    fb.a = a7.r.m(new InterfaceC0639t[]{new Pd(), new C0285en(a), new Io()});
                }
                list = fb.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0639t) it.next()).a(o2);
            }
        }
        ModulesFacade.reportEvent(withName.withAttributes(o2).build());
    }

    public final void a(final String str, final String str2, final String str3) {
        Cb cb = this.a;
        if (cb.f10035c.a((Void) null).a && cb.f10036d.a(str).a && cb.f10037e.a(str2).a && cb.f10038f.a(str3).a) {
            this.f10107b.getClass();
            ((A9) C0215c4.l().f11002c.a()).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.cp
                @Override // java.lang.Runnable
                public final void run() {
                    F0.a(F0.this, str, str2, str3);
                }
            });
            return;
        }
        String str4 = Application.s("\uf749") + str + Application.s("\uf74a") + str2 + Application.s("\uf74b") + str3;
        PublicLogger.Companion.getAnonymousInstance().warning(Application.s("\uf74c") + str4, new Object[0]);
    }
}
