package io.appmetrica.analytics.screenshot.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.modulesapi.internal.client.BundleToServiceConfigConverter;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener;
import io.appmetrica.analytics.screenshot.impl.C0821h;
import io.appmetrica.analytics.screenshot.impl.C0825l;
import io.appmetrica.analytics.screenshot.impl.C0826m;
import io.appmetrica.analytics.screenshot.impl.C0835w;
import io.appmetrica.analytics.screenshot.impl.C0836x;
import io.appmetrica.analytics.screenshot.impl.D;
import io.appmetrica.analytics.screenshot.impl.F;
import io.appmetrica.analytics.screenshot.impl.I;
import io.appmetrica.analytics.screenshot.impl.T;
import io.appmetrica.analytics.screenshot.impl.V;
import java.util.Iterator;
import kotlin.jvm.internal.p;
import z6.q;

/* loaded from: classes4.dex */
public final class ScreenshotClientModuleEntryPoint extends ModuleClientEntryPoint<D> {
    private C0825l a;

    /* renamed from: d, reason: collision with root package name */
    private V f12492d;

    /* renamed from: b, reason: collision with root package name */
    private final C0821h f12490b = new C0821h();

    /* renamed from: c, reason: collision with root package name */
    private final ScreenshotClientModuleEntryPoint$configUpdateListener$1 f12491c = new ServiceConfigUpdateListener<D>() { // from class: io.appmetrica.analytics.screenshot.internal.ScreenshotClientModuleEntryPoint$configUpdateListener$1
        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener
        public void onServiceConfigUpdated(ModuleServiceConfig<D> moduleServiceConfig) {
            C0825l c0825l;
            V v4;
            V v5;
            C0825l c0825l2;
            ScreenshotClientModuleEntryPoint screenshotClientModuleEntryPoint = ScreenshotClientModuleEntryPoint.this;
            synchronized (screenshotClientModuleEntryPoint) {
                try {
                    D featuresConfig = moduleServiceConfig.getFeaturesConfig();
                    V v6 = null;
                    if (featuresConfig != null) {
                        boolean b2 = featuresConfig.b();
                        F a = featuresConfig.a();
                        c0825l = new C0825l(b2, a != null ? new C0826m(a) : null);
                    } else {
                        c0825l = null;
                    }
                    screenshotClientModuleEntryPoint.a = c0825l;
                    v4 = screenshotClientModuleEntryPoint.f12492d;
                    if (v4 != null) {
                        v5 = screenshotClientModuleEntryPoint.f12492d;
                        if (v5 == null) {
                            p.w(Application.s("\uffbf"));
                        } else {
                            v6 = v5;
                        }
                        c0825l2 = screenshotClientModuleEntryPoint.a;
                        v6.a(c0825l2);
                    }
                    q qVar = q.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private final String f12493e = Application.s("\uffc0");

    /* renamed from: f, reason: collision with root package name */
    private final ScreenshotClientModuleEntryPoint$serviceConfigExtensionConfiguration$1 f12494f = new ServiceConfigExtensionConfiguration<D>() { // from class: io.appmetrica.analytics.screenshot.internal.ScreenshotClientModuleEntryPoint$serviceConfigExtensionConfiguration$1
        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration
        public BundleToServiceConfigConverter<D> getBundleConverter() {
            C0821h c0821h;
            c0821h = ScreenshotClientModuleEntryPoint.this.f12490b;
            return c0821h;
        }

        @Override // io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration
        public ServiceConfigUpdateListener<D> getServiceConfigUpdateListener() {
            ScreenshotClientModuleEntryPoint$configUpdateListener$1 screenshotClientModuleEntryPoint$configUpdateListener$1;
            screenshotClientModuleEntryPoint$configUpdateListener$1 = ScreenshotClientModuleEntryPoint.this.f12491c;
            return screenshotClientModuleEntryPoint$configUpdateListener$1;
        }
    };

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint
    public String getIdentifier() {
        return this.f12493e;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint
    public ServiceConfigExtensionConfiguration<D> getServiceConfigExtensionConfiguration() {
        return this.f12494f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint
    public void initClientSide(ClientContext clientContext) {
        synchronized (this) {
            try {
                C0836x c0836x = new C0836x(clientContext);
                this.f12492d = new V(AndroidUtils.isApiAchieved(34) ? new C0835w(clientContext, c0836x) : new I(clientContext, c0836x));
                q qVar = q.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint
    public void onActivated() {
        synchronized (this) {
            try {
                V v4 = this.f12492d;
                if (v4 != null) {
                    C0825l c0825l = this.a;
                    Iterator it = v4.a.iterator();
                    while (it.hasNext()) {
                        ((T) it.next()).a();
                    }
                    v4.a(c0825l);
                }
                q qVar = q.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
