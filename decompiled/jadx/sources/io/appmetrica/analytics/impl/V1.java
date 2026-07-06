package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class V1 implements ProtobufConverter {
    public final C0717w2 a;

    public V1() {
        this(new C0717w2());
    }

    public V1(C0717w2 c0717w2) {
        this.a = c0717w2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final U1 toModel(Y1 y1) {
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            X1[] x1Arr = y1.a;
            if (i5 >= x1Arr.length) {
                break;
            }
            X1 x12 = x1Arr[i5];
            arrayList.add(new PermissionState(x12.a, x12.f10779b));
            i5++;
        }
        W1 w1 = y1.f10809b;
        C0767y2 model = w1 != null ? this.a.toModel(w1) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = y1.f10810c;
            if (i4 >= strArr.length) {
                return new U1(arrayList, model, arrayList2);
            }
            arrayList2.add(strArr[i4]);
            i4++;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y1 fromModel(U1 u12) {
        Y1 y1 = new Y1();
        y1.a = new X1[u12.a.size()];
        int i4 = 0;
        int i5 = 0;
        for (PermissionState permissionState : u12.a) {
            X1[] x1Arr = y1.a;
            X1 x12 = new X1();
            x12.a = permissionState.name;
            x12.f10779b = permissionState.granted;
            x1Arr[i5] = x12;
            i5++;
        }
        C0767y2 c0767y2 = u12.f10632b;
        if (c0767y2 != null) {
            y1.f10809b = this.a.fromModel(c0767y2);
        }
        y1.f10810c = new String[u12.f10633c.size()];
        Iterator it = u12.f10633c.iterator();
        while (it.hasNext()) {
            y1.f10810c[i4] = (String) it.next();
            i4++;
        }
        return y1;
    }
}
