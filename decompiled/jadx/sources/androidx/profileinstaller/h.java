package androidx.profileinstaller;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class h {
    static final byte[] a = {48, 49, 53, 0};

    /* renamed from: b, reason: collision with root package name */
    static final byte[] f7649b = {48, 49, 48, 0};

    /* renamed from: c, reason: collision with root package name */
    static final byte[] f7650c = {48, 48, 57, 0};

    /* renamed from: d, reason: collision with root package name */
    static final byte[] f7651d = {48, 48, 53, 0};

    /* renamed from: e, reason: collision with root package name */
    static final byte[] f7652e = {48, 48, 49, 0};

    /* renamed from: f, reason: collision with root package name */
    static final byte[] f7653f = {48, 48, 49, 0};

    /* renamed from: g, reason: collision with root package name */
    static final byte[] f7654g = {48, 48, 50, 0};

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(byte[] bArr) {
        return (Arrays.equals(bArr, f7652e) || Arrays.equals(bArr, f7651d)) ? ":" : "!";
    }
}
