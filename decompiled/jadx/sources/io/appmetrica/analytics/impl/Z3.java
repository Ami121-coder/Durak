package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.AdRevenueCollector;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class Z3 {

    /* renamed from: c, reason: collision with root package name */
    public I5 f10883c;
    public final Y3 a = new Y3();

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f10882b = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f10884d = new CopyOnWriteArrayList();

    public static void a(String str, String str2, Throwable th) {
        Pj pj = AbstractC0510nj.a;
        Map g4 = kotlin.collections.c.g(z6.g.a(str, kotlin.collections.c.g(z6.g.a(str2, z6.c.b(th)))));
        pj.getClass();
        pj.a(new Oj(Application.s("諭"), g4));
    }

    public final List<String> a() {
        return this.f10884d;
    }

    public final void a(Bundle bundle, SdkIdentifiers sdkIdentifiers) {
        if (bundle == null) {
            return;
        }
        Iterator it = this.f10882b.iterator();
        while (it.hasNext()) {
            ModuleClientEntryPoint moduleClientEntryPoint = (ModuleClientEntryPoint) it.next();
            try {
                ServiceConfigExtensionConfiguration serviceConfigExtensionConfiguration = moduleClientEntryPoint.getServiceConfigExtensionConfiguration();
                if (serviceConfigExtensionConfiguration != null) {
                    ServiceConfigUpdateListener serviceConfigUpdateListener = serviceConfigExtensionConfiguration.getServiceConfigUpdateListener();
                    Y3 y32 = this.a;
                    String identifier = moduleClientEntryPoint.getIdentifier();
                    y32.getClass();
                    Bundle bundle2 = bundle.getBundle(identifier);
                    X3 x32 = bundle2 != null ? new X3(sdkIdentifiers, serviceConfigExtensionConfiguration.getBundleConverter().fromBundle(bundle2)) : null;
                    if (x32 != null) {
                        serviceConfigUpdateListener.onServiceConfigUpdated(x32);
                    }
                }
            } catch (Throwable th) {
                a(moduleClientEntryPoint.getIdentifier(), Application.s("謹"), th);
            }
        }
    }

    public final void a(I5 i5) {
        this.f10883c = i5;
        HashSet hashSet = new HashSet();
        Iterator it = this.f10882b.iterator();
        while (it.hasNext()) {
            ModuleClientEntryPoint moduleClientEntryPoint = (ModuleClientEntryPoint) it.next();
            try {
                moduleClientEntryPoint.initClientSide(i5);
            } catch (Throwable th) {
                a(moduleClientEntryPoint.getIdentifier(), Application.s("變"), th);
                hashSet.add(moduleClientEntryPoint);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        this.f10882b.removeAll(hashSet);
    }

    public final void a(ModuleClientEntryPoint<Object> moduleClientEntryPoint) {
        this.f10882b.add(moduleClientEntryPoint);
    }

    public final ModuleAdRevenueProcessor b() {
        L5 l5;
        I5 i5 = this.f10883c;
        if (i5 == null || (l5 = ((L3) i5).f10301b) == null) {
            return null;
        }
        return l5.a;
    }

    public final void c() {
        Iterator it = this.f10882b.iterator();
        while (it.hasNext()) {
            ModuleClientEntryPoint moduleClientEntryPoint = (ModuleClientEntryPoint) it.next();
            try {
                moduleClientEntryPoint.onActivated();
            } catch (Throwable th) {
                a(moduleClientEntryPoint.getIdentifier(), Application.s("贈"), th);
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10884d;
        CopyOnWriteArrayList copyOnWriteArrayList2 = this.f10882b;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = copyOnWriteArrayList2.iterator();
        while (it2.hasNext()) {
            AdRevenueCollector adRevenueCollector = ((ModuleClientEntryPoint) it2.next()).getAdRevenueCollector();
            if (adRevenueCollector != null) {
                arrayList.add(adRevenueCollector);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            if (((AdRevenueCollector) next).getEnabled()) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(a7.r.u(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((AdRevenueCollector) it4.next()).getSourceIdentifier());
        }
        copyOnWriteArrayList.addAll(a7.r.R(arrayList3));
    }
}
