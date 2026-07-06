package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.pg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0557pg implements InterfaceC0407jg {
    public final HashSet a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11839b;

    /* renamed from: c, reason: collision with root package name */
    public C0482mg f11840c;

    public C0557pg() {
        this(C0526oa.k().u());
    }

    public C0557pg(C0432kg c0432kg) {
        this.a = new HashSet();
        c0432kg.a(new C0736wl(this));
        c0432kg.a();
    }

    public final synchronized void a(InterfaceC0278eg interfaceC0278eg) {
        this.a.add(interfaceC0278eg);
        if (this.f11839b) {
            interfaceC0278eg.a(this.f11840c);
            this.a.remove(interfaceC0278eg);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0407jg
    public final synchronized void a(C0482mg c0482mg) {
        if (c0482mg != null) {
            try {
                LoggerStorage.getMainPublicOrAnonymousLogger().info(Application.s("ﳝ"), c0482mg.f11675d.a, c0482mg.a);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f11840c = c0482mg;
        this.f11839b = true;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0278eg) it.next()).a(this.f11840c);
        }
        this.a.clear();
    }
}
