package io.appmetrica.analytics.impl;

import java.io.File;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.b7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0192b7 {
    public final J6 a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10974b;

    public C0192b7(File file) {
        ArrayList arrayList = new ArrayList();
        this.f10974b = arrayList;
        if (file != null) {
            this.a = new C0580qe(file, new O6());
            arrayList.add(new C0580qe(file, new C0405je()));
        } else {
            this.a = new K6(new O6());
        }
        arrayList.add(new K6(new C0405je()));
    }
}
