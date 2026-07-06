package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ra, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0600ra extends D2 {

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0675ua f11909b;

    public C0600ra(int i4) {
        this(i4, null);
    }

    public C0600ra(int i4, InterfaceC0675ua interfaceC0675ua) {
        super(i4);
        this.f11909b = interfaceC0675ua;
    }

    @Override // io.appmetrica.analytics.impl.D2, io.appmetrica.analytics.impl.InterfaceC0675ua
    public final Ln a(List<Object> list) {
        int i4;
        int i5 = 0;
        if (list == null || (list.size() <= this.a && this.f11909b == null)) {
            i4 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            i4 = 0;
            int i6 = 0;
            for (Object obj : list) {
                if (i6 < this.a) {
                    InterfaceC0675ua interfaceC0675ua = this.f11909b;
                    if (interfaceC0675ua != null) {
                        Ln a = interfaceC0675ua.a(obj);
                        Object obj2 = a.a;
                        i4 += a.f10334b.getBytesTruncated();
                        ko.a(obj, a.a);
                        obj = obj2;
                    }
                    arrayList.add(obj);
                } else {
                    i5++;
                    i4 += b(obj);
                }
                i6++;
            }
            list = arrayList;
        }
        return new Ln(list, new C0520o4(i5, i4));
    }

    public int b(Object obj) {
        return 0;
    }

    public final InterfaceC0675ua b() {
        return this.f11909b;
    }
}
