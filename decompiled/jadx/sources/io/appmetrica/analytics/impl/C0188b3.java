package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.b3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0188b3 implements InterfaceC0214c3 {
    public final int a;

    public C0188b3(int i4) {
        this.a = i4;
    }

    public static InterfaceC0214c3 a(InterfaceC0214c3... interfaceC0214c3Arr) {
        return new C0188b3(b(interfaceC0214c3Arr));
    }

    public static int b(InterfaceC0214c3... interfaceC0214c3Arr) {
        int i4 = 0;
        for (InterfaceC0214c3 interfaceC0214c3 : interfaceC0214c3Arr) {
            if (interfaceC0214c3 != null) {
                i4 = interfaceC0214c3.getBytesTruncated() + i4;
            }
        }
        return i4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0214c3
    public final int getBytesTruncated() {
        return this.a;
    }

    public String toString() {
        return Application.s("\ufae7") + this.a + '}';
    }
}
