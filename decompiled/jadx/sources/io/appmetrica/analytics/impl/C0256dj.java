package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import com.badlogic.gdx.Input;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.model.AppVersionInfo;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreapi.internal.model.SdkEnvironment;
import io.appmetrica.analytics.coreapi.internal.model.SdkInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.appmetrica.analytics.impl.dj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0256dj implements SdkEnvironmentProvider {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Jb f11143b = new Jb();

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f11144c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public SdkEnvironment f11145d;

    /* renamed from: e, reason: collision with root package name */
    public String f11146e;

    public C0256dj(Context context) {
        this.a = context;
        this.f11145d = new SdkEnvironment(new AppVersionInfo(PackageManagerUtils.getAppVersionName(context), PackageManagerUtils.getAppVersionCodeString(context)), FrameworkDetector.framework(), new ScreenInfo(0, 0, 0, 0.0f), new SdkInfo(Application.s("ﭜ"), Application.s("ﭝ"), AbstractC0281ej.a()), Application.s("ﭞ"), Jb.a(context.getResources().getConfiguration()));
    }

    public final synchronized void a(Configuration configuration) {
        this.f11143b.getClass();
        List a = Jb.a(configuration);
        if (!kotlin.jvm.internal.p.e(getSdkEnvironment().getLocales(), a)) {
            this.f11145d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, null, a, 31, null);
            Iterator it = this.f11144c.iterator();
            while (it.hasNext()) {
                ((AbstractC0546p5) ((InterfaceC0230cj) it.next())).d();
            }
        }
    }

    public final synchronized void a(ScreenInfo screenInfo) {
        float f4;
        if (screenInfo != null) {
            try {
                if (!kotlin.jvm.internal.p.e(screenInfo, getSdkEnvironment().getScreenInfo())) {
                    String str = this.f11146e;
                    if (str == null) {
                        Context context = this.a;
                        Point point = new Point(screenInfo.getWidth(), screenInfo.getHeight());
                        SafePackageManager safePackageManager = O7.a;
                        try {
                            f4 = context.getResources().getDisplayMetrics().density;
                        } catch (Throwable unused) {
                            f4 = 0.0f;
                        }
                        if (!Float.isNaN(f4) && f4 != 0.0f) {
                            int i4 = point.x;
                            int i5 = point.y;
                            if (O7.a(context)) {
                                str = Application.s("ﭟ");
                            } else {
                                float f5 = Input.Keys.NUMPAD_ENTER * f4;
                                float f6 = i4;
                                float f7 = f6 / f5;
                                float f8 = i5;
                                float f9 = f8 / f5;
                                double sqrt = Math.sqrt((f9 * f9) + (f7 * f7));
                                float f10 = r7.i.f(f6 / f4, f8 / f4);
                                if (sqrt < 7 && f10 < 600) {
                                    str = Application.s("ﭞ");
                                }
                                str = Application.s("ﭠ");
                            }
                        }
                        str = Application.s("ﭞ");
                    }
                    this.f11145d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, screenInfo, null, str, null, 43, null);
                    Iterator it = this.f11144c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC0546p5) ((InterfaceC0230cj) it.next())).d();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(InterfaceC0230cj interfaceC0230cj) {
        this.f11144c.add(interfaceC0230cj);
    }

    public final synchronized void a(String str) {
        if (str != null) {
            if (!kotlin.jvm.internal.p.e(str, this.f11146e)) {
                this.f11146e = str;
                if (!kotlin.jvm.internal.p.e(str, getSdkEnvironment().getDeviceType())) {
                    this.f11145d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, str, null, 47, null);
                    Iterator it = this.f11144c.iterator();
                    while (it.hasNext()) {
                        ((AbstractC0546p5) ((InterfaceC0230cj) it.next())).d();
                    }
                }
            }
        }
    }

    public final synchronized void a(String str, String str2) {
        if (str == null) {
            try {
                str = getSdkEnvironment().getAppVersionInfo().getAppVersionName();
            } finally {
            }
        }
        if (str2 == null) {
            str2 = getSdkEnvironment().getAppVersionInfo().getAppBuildNumber();
        }
        AppVersionInfo appVersionInfo = getSdkEnvironment().getAppVersionInfo();
        if (!kotlin.jvm.internal.p.e(appVersionInfo.getAppVersionName(), str) || !kotlin.jvm.internal.p.e(appVersionInfo.getAppBuildNumber(), str2)) {
            this.f11145d = SdkEnvironment.copy$default(getSdkEnvironment(), new AppVersionInfo(str, str2), null, null, null, null, null, 62, null);
            Iterator it = this.f11144c.iterator();
            while (it.hasNext()) {
                ((AbstractC0546p5) ((InterfaceC0230cj) it.next())).d();
            }
        }
    }

    public final void b(InterfaceC0230cj interfaceC0230cj) {
        this.f11144c.remove(interfaceC0230cj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider
    public final SdkEnvironment getSdkEnvironment() {
        SdkEnvironment sdkEnvironment = this.f11145d;
        if (sdkEnvironment != null) {
            return sdkEnvironment;
        }
        kotlin.jvm.internal.p.w(Application.s("ﭡ"));
        return null;
    }
}
