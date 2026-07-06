package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.l5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0446l5 implements InterfaceC0599r9 {
    public final InterfaceC0724w9 a;

    /* renamed from: b, reason: collision with root package name */
    public final List f11598b;

    /* renamed from: c, reason: collision with root package name */
    public final List f11599c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f11600d;

    public C0446l5(InterfaceC0724w9 interfaceC0724w9, List<? extends G8> list, List<? extends G8> list2, R4 r4) {
        this.a = interfaceC0724w9;
        this.f11598b = list;
        this.f11599c = list2;
        Objects.toString(r4);
        this.f11600d = new AtomicBoolean(true);
    }

    public final boolean a() {
        List list = this.f11599c;
        if (!list.isEmpty() && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((G8) it.next()).b()) {
                    break;
                }
            }
        }
        List list2 = this.f11598b;
        if (!list2.isEmpty() && !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((G8) it2.next()).b()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b() {
        this.f11600d.set(false);
    }

    public final void c() {
        this.f11600d.set(true);
    }

    public final void d() {
        if (this.f11600d.get()) {
            List list = this.f11599c;
            if (!list.isEmpty() && !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!((G8) it.next()).b()) {
                        return;
                    }
                }
            }
            ((C0439kn) this.a).c();
        }
    }

    public final void e() {
        if (this.f11600d.get() && a()) {
            ((C0439kn) this.a).c();
        }
    }

    public final void f() {
        if (this.f11600d.get() && a()) {
            ((C0439kn) this.a).b();
        }
    }
}
