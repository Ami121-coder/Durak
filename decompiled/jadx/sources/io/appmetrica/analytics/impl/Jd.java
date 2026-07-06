package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.io.File;

/* loaded from: classes4.dex */
public final class Jd implements NativeCrashHandler {
    public final l7.l a;

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f10256b = C0526oa.k().w().d();

    /* renamed from: c, reason: collision with root package name */
    public final Md f10257c;

    public Jd(Context context, Rg rg, l7.l lVar, Rd rd, EnumC0222cb enumC0222cb, String str) {
        this.a = lVar;
        this.f10257c = new Md(context, rg, rd, enumC0222cb);
    }

    public static final void a(Jd jd, NativeCrash nativeCrash, File file) {
        jd.a.invoke(nativeCrash.getUuid());
    }

    @Override // io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler
    public final void newCrash(final NativeCrash nativeCrash) {
        G0 g02;
        C0169aa c0169aa;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String uuid = nativeCrash.getUuid();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            H0 a = I0.a(nativeCrash.getMetadata());
            kotlin.jvm.internal.p.f(a);
            g02 = new G0(source, handlerVersion, uuid, dumpFile, creationTime, a);
        } catch (Throwable unused) {
            g02 = null;
        }
        if (g02 == null) {
            this.a.invoke(nativeCrash.getUuid());
            return;
        }
        LoggerStorage.getOrCreatePublicLogger(g02.f10145f.a).info(Application.s("\uf81e") + g02.f10142c, new Object[0]);
        IHandlerExecutor iHandlerExecutor = this.f10256b;
        Md md = this.f10257c;
        Consumer consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.gp
            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
            public final void consume(Object obj) {
                Jd.a(Jd.this, nativeCrash, (File) obj);
            }
        };
        md.getClass();
        Fd fd = new Fd(new Hd(g02.a, g02.f10141b), md.f10372f);
        Cd cd = new Cd(md.f10368b, g02.f10145f, new Ld(g02, md.f10370d));
        C0195ba c0195ba = md.f10371e;
        String str = g02.f10143d;
        c0195ba.getClass();
        File file = new File(str);
        Context context = md.a;
        if (C0169aa.f10923c == null) {
            synchronized (kotlin.jvm.internal.s.b(C0169aa.class)) {
                try {
                    if (C0169aa.f10923c == null) {
                        C0169aa.f10923c = new C0169aa(context);
                    }
                    z6.q qVar = z6.q.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0169aa c0169aa2 = C0169aa.f10923c;
        if (c0169aa2 == null) {
            kotlin.jvm.internal.p.w(Application.s("\uf81f"));
            c0169aa = null;
        } else {
            c0169aa = c0169aa2;
        }
        iHandlerExecutor.execute(new Sf(file, fd, consumer, cd, c0169aa, md.f10369c.a(g02)));
    }
}
