package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* renamed from: io.appmetrica.analytics.impl.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0184b implements H8 {
    public final AESEncrypter a;

    public C0184b() {
        this(new C0158a(C0526oa.k().g()));
    }

    public C0184b(AESEncrypter aESEncrypter) {
        this.a = aESEncrypter;
    }

    public C0184b(C0158a c0158a) {
        this(new AESEncrypter(Application.s("\ufae8"), c0158a.b(), c0158a.a()));
    }

    @Override // io.appmetrica.analytics.impl.H8
    public final A8 a(Q5 q5) {
        byte[] encrypt;
        String encodeToString;
        String value = q5.getValue();
        if (!TextUtils.isEmpty(value)) {
            try {
                encrypt = this.a.encrypt(value.getBytes(Application.s("\ufae9")));
            } catch (Throwable unused) {
            }
            if (encrypt != null) {
                encodeToString = Base64.encodeToString(encrypt, 0);
                q5.setValue(encodeToString);
                return new A8(q5, J8.f10253d);
            }
        }
        encodeToString = null;
        q5.setValue(encodeToString);
        return new A8(q5, J8.f10253d);
    }

    public final J8 a() {
        return J8.f10253d;
    }

    @Override // io.appmetrica.analytics.impl.H8
    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        try {
            return this.a.decrypt(Base64.decode(bArr, 0));
        } catch (Throwable unused) {
            return bArr2;
        }
    }
}
