package io.appmetrica.analytics.coreapi.internal.data;

/* loaded from: classes4.dex */
public interface StateSerializer<T> {
    T defaultValue();

    byte[] toByteArray(T t4);

    T toState(byte[] bArr);
}
