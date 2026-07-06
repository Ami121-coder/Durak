package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.appmetrica.analytics.impl.gm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0336gm implements InterfaceC0413jm {
    public volatile C0284em a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f11337b = new CopyOnWriteArrayList();

    public final void a(Context context) {
        String optStringOrNull;
        ProtobufStateStorage<Object> create = ((Qm) Om.a(C0387im.class)).create(context);
        vo a = C0526oa.k().D().a();
        synchronized (a) {
            optStringOrNull = JsonUtils.optStringOrNull(a.a.a(), Application.s("﮶"));
        }
        a(new C0284em(optStringOrNull, a.a(), (C0387im) create.read()));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0413jm
    public final void a(C0284em c0284em) {
        this.a = c0284em;
        Iterator it = this.f11337b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0413jm) it.next()).a(c0284em);
        }
    }

    public final void a(InterfaceC0413jm interfaceC0413jm) {
        this.f11337b.add(interfaceC0413jm);
        if (this.a != null) {
            C0284em c0284em = this.a;
            if (c0284em == null) {
                kotlin.jvm.internal.p.w(Application.s("﮷"));
                c0284em = null;
            }
            interfaceC0413jm.a(c0284em);
        }
    }

    public final C0284em b() {
        C0284em c0284em = this.a;
        if (c0284em != null) {
            return c0284em;
        }
        kotlin.jvm.internal.p.w(Application.s("﮷"));
        return null;
    }

    public final void b(InterfaceC0413jm interfaceC0413jm) {
        this.f11337b.remove(interfaceC0413jm);
    }
}
