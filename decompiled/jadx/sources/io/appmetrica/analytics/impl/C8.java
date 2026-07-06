package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.StateSerializer;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import java.io.IOException;

/* loaded from: classes4.dex */
public class C8 implements StateSerializer {
    public final StateSerializer a;

    /* renamed from: b, reason: collision with root package name */
    public final AESEncrypter f10033b;

    public C8(StateSerializer<Object> stateSerializer, AESEncrypter aESEncrypter) {
        this.a = stateSerializer;
        this.f10033b = aESEncrypter;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final Object defaultValue() {
        return this.a.defaultValue();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final byte[] toByteArray(Object obj) {
        try {
            return this.f10033b.encrypt(this.a.toByteArray(obj));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.StateSerializer
    public final Object toState(byte[] bArr) {
        try {
            return this.a.toState(this.f10033b.decrypt(bArr));
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }
}
