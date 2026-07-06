package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.io.GZIPCompressor;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class W2 {
    public final V2 a;

    /* renamed from: b, reason: collision with root package name */
    public final GZIPCompressor f10749b;

    public W2() {
        this(new V2(), new GZIPCompressor());
    }

    public W2(V2 v22, GZIPCompressor gZIPCompressor) {
        this.a = v22;
        this.f10749b = gZIPCompressor;
    }

    public final byte[] a(byte[] bArr) {
        String s4 = Application.s("塚");
        try {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            V2 v22 = this.a;
            byte[] bytes = s4.getBytes();
            v22.getClass();
            AESEncrypter aESEncrypter = new AESEncrypter(Application.s("﨑"), bytes, copyOfRange);
            if (bArr != null && bArr.length != 0) {
                return this.f10749b.uncompress(aESEncrypter.decrypt(bArr, 16, bArr.length - 16));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
