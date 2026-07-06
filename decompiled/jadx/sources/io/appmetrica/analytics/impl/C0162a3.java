package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* renamed from: io.appmetrica.analytics.impl.a3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0162a3 extends N2 {
    public C0162a3(int i4, String str, PublicLogger publicLogger) {
        super(i4, str, publicLogger);
    }

    public final String a() {
        return this.f10385b;
    }

    @Override // io.appmetrica.analytics.impl.Kn
    public final byte[] a(byte[] bArr) {
        if (bArr == null) {
            return bArr;
        }
        int length = bArr.length;
        int i4 = this.a;
        if (length <= i4) {
            return bArr;
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, 0, bArr2, 0, i4);
        this.f10386c.warning(Application.s("𢡄"), this.f10385b, bArr, Integer.valueOf(this.a));
        return bArr2;
    }

    public final int b() {
        return this.a;
    }
}
