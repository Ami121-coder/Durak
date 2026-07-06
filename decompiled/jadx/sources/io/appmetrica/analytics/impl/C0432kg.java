package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.kg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0432kg {
    public final HashSet a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public C0482mg f11573b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11574c;

    /* renamed from: d, reason: collision with root package name */
    public final vo f11575d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f11576e;

    public C0432kg(Context context, vo voVar) {
        this.f11576e = context;
        this.f11575d = voVar;
        this.f11573b = voVar.b();
        this.f11574c = voVar.c();
    }

    public final void a() {
        if (this.f11574c) {
            return;
        }
        Context context = this.f11576e;
        Pa a = C0681ug.a(context, C0526oa.I.f11763d.a());
        InterfaceC0606rg interfaceC0606rg = (InterfaceC0606rg) new C0253dg(this, new C0681ug(a), new Aa(context), new C0706vg(context)).f11140f.getValue();
        try {
            a.a(interfaceC0606rg);
        } catch (Throwable th) {
            interfaceC0606rg.a(th);
        }
    }

    public final synchronized void a(C0482mg c0482mg) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((C0532og) it.next()).a(c0482mg);
        }
    }

    public final synchronized void a(C0532og c0532og) {
        this.a.add(c0532og);
        if (this.f11574c) {
            c0532og.a(this.f11573b);
        }
    }
}
