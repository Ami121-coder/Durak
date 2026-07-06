package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.b4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0189b4 {
    public final Object a;

    /* renamed from: b, reason: collision with root package name */
    public final C0267e5 f10963b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f10964c;

    /* renamed from: d, reason: collision with root package name */
    public final C0576qa f10965d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f10966e;

    /* renamed from: f, reason: collision with root package name */
    public final C0395j4 f10967f;

    public C0189b4(Context context, C0267e5 c0267e5) {
        this(context, c0267e5, new C0395j4());
    }

    public C0189b4(Context context, C0267e5 c0267e5, C0395j4 c0395j4) {
        this.a = new Object();
        this.f10964c = new HashMap();
        this.f10965d = new C0576qa();
        this.f10966e = context.getApplicationContext();
        this.f10963b = c0267e5;
        this.f10967f = c0395j4;
    }

    public final InterfaceC0318g4 a(Q3 q32, C0570q4 c0570q4) {
        InterfaceC0318g4 interfaceC0318g4;
        synchronized (this.a) {
            try {
                interfaceC0318g4 = (InterfaceC0318g4) this.f10964c.get(q32);
                if (interfaceC0318g4 == null) {
                    this.f10967f.getClass();
                    interfaceC0318g4 = C0395j4.a(q32).a(this.f10966e, this.f10963b, q32, c0570q4);
                    this.f10964c.put(q32, interfaceC0318g4);
                    this.f10965d.a(new C0163a4(q32.f10485b, q32.f10486c, q32.f10487d), q32);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0318g4;
    }

    public final void a(String str, Integer num, String str2) {
        synchronized (this.a) {
            try {
                C0576qa c0576qa = this.f10965d;
                Collection collection = (Collection) c0576qa.a.remove(new C0163a4(str, num, str2));
                if (!ko.a(collection)) {
                    collection.size();
                    ArrayList arrayList = new ArrayList(collection.size());
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add((InterfaceC0318g4) this.f10964c.remove((Q3) it.next()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC0318g4) it2.next()).a();
                    }
                }
            } finally {
            }
        }
    }
}
