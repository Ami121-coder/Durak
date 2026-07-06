package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceConfig;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class C1 implements B1, InterfaceC0615s0 {
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f10019b;

    /* renamed from: c, reason: collision with root package name */
    public final A1 f10020c;

    /* renamed from: d, reason: collision with root package name */
    public final C0189b4 f10021d;

    /* renamed from: e, reason: collision with root package name */
    public final K1 f10022e;

    /* renamed from: f, reason: collision with root package name */
    public Rg f10023f;

    /* renamed from: g, reason: collision with root package name */
    public final C0298fa f10024g;

    /* renamed from: h, reason: collision with root package name */
    public final C0342h2 f10025h;

    /* renamed from: i, reason: collision with root package name */
    public final D1 f10026i;

    /* renamed from: j, reason: collision with root package name */
    public final C0228ch f10027j;

    public C1(Context context, A1 a12) {
        this(context, a12, new C0267e5(context));
    }

    public C1(Context context, A1 a12, C0189b4 c0189b4, K1 k12, C0298fa c0298fa, C0342h2 c0342h2, D1 d12) {
        this.a = false;
        this.f10019b = context;
        this.f10020c = a12;
        this.f10021d = c0189b4;
        this.f10022e = k12;
        this.f10024g = c0298fa;
        this.f10025h = c0342h2;
        this.f10026i = d12;
        this.f10027j = new C0228ch();
    }

    public C1(Context context, A1 a12, C0267e5 c0267e5) {
        this(context, a12, new C0189b4(context, c0267e5), new K1(), C0298fa.f11288d, C0526oa.k().e(), new D1());
    }

    public final void a() {
        this.f10022e.c(new J1() { // from class: io.appmetrica.analytics.impl.ap
            @Override // io.appmetrica.analytics.impl.J1
            public final void a(Intent intent) {
                C1.this.d(intent);
            }
        });
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent) {
        K1 k12 = this.f10022e;
        if (intent == null) {
            k12.getClass();
            return;
        }
        k12.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            k12.a.a(action, Integer.valueOf(K1.a(intent)));
        }
        for (Map.Entry entry : k12.f10266b.entrySet()) {
            J1 j12 = (J1) entry.getKey();
            if (((I1) entry.getValue()).a(intent)) {
                j12.a(intent);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent, int i4) {
        ((C0665u0) this.f10020c).a.stopSelf(i4);
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent, int i4, int i5) {
        ((C0665u0) this.f10020c).a.stopSelf(i5);
    }

    public final void a(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        Q5.b(bundle);
        Rg rg = this.f10023f;
        if (rg != null) {
            rg.a(Q5.b(bundle), bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void b(Intent intent) {
        this.f10022e.d(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if (!Application.s("\uf703").equals(action) || encodedAuthority == null || data == null || !Objects.equals(data.getPath(), Application.s("\uf704"))) {
                return;
            }
            int parseInt = Integer.parseInt(data.getQueryParameter(Application.s("\uf705")));
            this.f10021d.a(encodedAuthority, Integer.valueOf(parseInt), data.getQueryParameter(Application.s("\uf706")));
            this.f10025h.a(parseInt);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void c(Intent intent) {
        K1 k12 = this.f10022e;
        if (intent == null) {
            k12.getClass();
            return;
        }
        k12.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            k12.a.a(action, Integer.valueOf(K1.a(intent)));
        }
        for (Map.Entry entry : k12.f10266b.entrySet()) {
            J1 j12 = (J1) entry.getKey();
            if (((I1) entry.getValue()).a(intent)) {
                j12.a(intent);
            }
        }
    }

    public final void d(Intent intent) {
        C0526oa.I.v().a(AbstractC0351hb.e(intent.getStringExtra(Application.s("\uf707"))));
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onConfigurationChanged(Configuration configuration) {
        C0526oa.I.v().a(configuration);
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onCreate() {
        if (this.a) {
            C0526oa.I.v().a(this.f10019b.getResources().getConfiguration());
        } else {
            this.f10024g.b(this.f10019b);
            C0526oa c0526oa = C0526oa.I;
            synchronized (c0526oa) {
                c0526oa.B.initAsync();
                c0526oa.f11780u.a(c0526oa.a);
                c0526oa.f11780u.a(new C0389io(c0526oa.B));
                NetworkServiceLocator.init(new C0319g5(new C0534oi(c0526oa.h()), new C0571q5(c0526oa.a)));
                c0526oa.l().a(c0526oa.f11776q);
                c0526oa.E();
            }
            Vj.a.e();
            C0336gm c0336gm = C0526oa.I.f11780u;
            c0336gm.b();
            C0284em b2 = c0336gm.b();
            C0735wk p4 = C0526oa.I.p();
            p4.a(new C0205bk(new C0172ad(this.f10022e)), b2);
            c0336gm.a(p4);
            ((C0811zl) C0526oa.I.z()).getClass();
            a();
            C0526oa.I.m().init();
            C0526oa.I.c().init();
            D1 d12 = this.f10026i;
            Context context = this.f10019b;
            C0189b4 c0189b4 = this.f10021d;
            d12.getClass();
            this.f10023f = new Rg(context, c0189b4);
            Context context2 = this.f10019b;
            AbstractC0691v1.a.b(context2);
            AppMetrica.getReporter(context2, Application.s("\uf708"));
            Context context3 = this.f10019b;
            Rg rg = this.f10023f;
            Od r4 = C0526oa.k().r();
            IHandlerExecutor d3 = C0526oa.k().w().d();
            C0346h6 c0346h6 = new C0346h6(context3, rg, EnumC0222cb.f11060s, new X(), new BlockingExecutor(), Application.s("\uf709"));
            C0346h6 c0346h62 = new C0346h6(context3, rg, EnumC0222cb.f11059r, new C0502nb(), d3, Application.s("\uf70a"));
            File crashesDirectory = FileUtils.getCrashesDirectory(context3);
            if (crashesDirectory != null) {
                FileObserverC0294f6 fileObserverC0294f6 = new FileObserverC0294f6(crashesDirectory, c0346h62, new C0195ba());
                d3.execute(new Tf(crashesDirectory, c0346h6));
                if (!crashesDirectory.exists()) {
                    crashesDirectory.mkdir();
                } else if (!crashesDirectory.isDirectory() && crashesDirectory.delete()) {
                    crashesDirectory.mkdir();
                }
                fileObserverC0294f6.startWatching();
                C0526oa.I.E.storeReference(fileObserverC0294f6);
            }
            r4.getClass();
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context3);
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                r4.a.init(context3, new NativeCrashServiceConfig(absolutePath));
                List<NativeCrash> allCrashes = r4.a.getAllCrashes();
                if (!allCrashes.isEmpty()) {
                    Jd b5 = r4.f10448b.b(context3, rg);
                    Iterator<T> it = allCrashes.iterator();
                    while (it.hasNext()) {
                        b5.newCrash((NativeCrash) it.next());
                    }
                }
                r4.a.setDefaultCrashHandler(r4.f10448b.a(context3, rg));
            }
            new J5(a7.r.e(new Xg())).run();
            this.a = true;
        }
        C0526oa.I.l().a();
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onDestroy() {
        Gb l4 = C0526oa.I.l();
        synchronized (l4) {
            Iterator it = l4.f10150c.iterator();
            while (it.hasNext()) {
                ((InterfaceC0436kk) it.next()).onDestroy();
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void pauseUserSession(Bundle bundle) {
        Af af;
        bundle.setClassLoader(Af.class.getClassLoader());
        String str = Af.f9934c;
        try {
            af = (Af) bundle.getParcelable(Application.s("\uf70b"));
        } catch (Throwable unused) {
            af = null;
        }
        Integer asInteger = af != null ? af.a.getAsInteger(Application.s("\uf70c")) : null;
        if (asInteger != null) {
            this.f10025h.b(asInteger.intValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void reportData(int i4, Bundle bundle) {
        this.f10027j.getClass();
        List list = (List) C0526oa.I.f11781v.a.get(Integer.valueOf(i4));
        if (list == null) {
            list = a7.r.j();
        }
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC0231ck) it.next()).reportData(i4, bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void resumeUserSession(Bundle bundle) {
        Af af;
        bundle.setClassLoader(Af.class.getClassLoader());
        String str = Af.f9934c;
        try {
            af = (Af) bundle.getParcelable(Application.s("\uf70b"));
        } catch (Throwable unused) {
            af = null;
        }
        Integer asInteger = af != null ? af.a.getAsInteger(Application.s("\uf70c")) : null;
        if (asInteger != null) {
            this.f10025h.c(asInteger.intValue());
        }
    }
}
