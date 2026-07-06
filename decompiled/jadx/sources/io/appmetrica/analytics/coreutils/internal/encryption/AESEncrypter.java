package io.appmetrica.analytics.coreutils.internal.encryption;

import android.annotation.SuppressLint;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.crypto.Encrypter;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public class AESEncrypter implements Encrypter {
    public static final int DEFAULT_KEY_LENGTH = 16;
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f9768b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f9769c;
    public static final String DEFAULT_ALGORITHM = Application.s("\uf5d0");
    public static final String TAG = Application.s("\uf5d1");

    public AESEncrypter(String str, byte[] bArr, byte[] bArr2) {
        this.a = str;
        this.f9768b = bArr;
        this.f9769c = bArr2;
    }

    @SuppressLint({"TrulyRandom"})
    public byte[] decrypt(byte[] bArr) {
        return decrypt(bArr, 0, bArr.length);
    }

    public byte[] decrypt(byte[] bArr, int i4, int i5) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f9768b, Application.s("\uf5cf"));
            Cipher cipher = Cipher.getInstance(this.a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(this.f9769c));
            return cipher.doFinal(bArr, i4, i5);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.crypto.Encrypter
    @SuppressLint({"TrulyRandom"})
    public byte[] encrypt(byte[] bArr) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(this.f9768b, Application.s("\uf5cf"));
            Cipher cipher = Cipher.getInstance(this.a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(this.f9769c));
            return cipher.doFinal(bArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getAlgorithm() {
        return this.a;
    }

    public byte[] getIV() {
        return this.f9769c;
    }

    public byte[] getPassword() {
        return this.f9768b;
    }
}
