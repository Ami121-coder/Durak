package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.common.InternalModuleEvent;

/* renamed from: io.appmetrica.analytics.screenshot.impl.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0836x implements U {
    public final ClientContext a;

    public C0836x(ClientContext clientContext) {
        this.a = clientContext;
    }

    public final void a(String str) {
        this.a.getInternalClientModuleFacade().reportEvent(InternalModuleEvent.Companion.newBuilder(4).withName(Application.s("ﾼ")).withAttributes(kotlin.collections.c.g(z6.g.a(Application.s("ﾽ"), str))).withCategory(InternalModuleEvent.Category.SYSTEM).build());
    }
}
